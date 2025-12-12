package com.example.job3.view

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Looper
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.job3.R
import com.example.job3.databinding.ActivityFriendListBinding
import com.example.job3.databinding.ActivityGoogleMapBinding
import com.example.job3.model.AppUser
import com.example.job3.view.Adapter.UserAdapter
import com.example.job3.viewmodel.FriendListViewModel
import com.example.job3.viewmodel.MapViewModel
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.firebase.auth.FirebaseAuth

class GoogleMapActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityGoogleMapBinding
    private lateinit var mMap: GoogleMap
    private val viewModel: MapViewModel by viewModels()
    private val fusedLocationClient by lazy { LocationServices.getFusedLocationProviderClient(this) }
    private val uid by lazy { FirebaseAuth.getInstance().currentUser?.uid ?: "" }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGoogleMapBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        observeUsers()
    }

    private fun observeUsers() {
        viewModel.usersLiveData.observe(this) { users ->
            mMap.clear()
            users.forEach { user ->
                if (user.latitude != null && user.longitude != null) {
                    val position = LatLng(user.latitude!!, user.longitude!!)
                    mMap.addMarker(
                        MarkerOptions()
                            .position(position)
                            .title(user.displayName ?: user.userEmail)
                    )

                    // Move camera to current user's location with zoom 16f
                    if (user.userId == uid) {
                        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(position, 16f))
                    }
                }
            }
        }
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap
        mMap.uiSettings.isZoomControlsEnabled = true
        requestLocationAndUpdate()
        viewModel.fetchUsers()
    }

    @SuppressLint("MissingPermission")
    private fun requestLocationAndUpdate() {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                100
            )
            return
        }

        mMap.isMyLocationEnabled = true

        val locationRequest = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            5000 // 5 seconds
        ).setMinUpdateIntervalMillis(2000).build()

        fusedLocationClient.requestLocationUpdates(
            locationRequest,
            object : LocationCallback() {
                override fun onLocationResult(locationResult: LocationResult) {
                    super.onLocationResult(locationResult)
                    val location = locationResult.lastLocation ?: return
                    if (uid.isNotEmpty()) {
                        viewModel.updateLocation(uid, location.latitude, location.longitude)
                    }
                }
            },
            Looper.getMainLooper()
        )
    }
}