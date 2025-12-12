package com.example.job3.view

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.job3.R
import com.example.job3.databinding.ActivityFriendListBinding
import com.example.job3.model.AppUser
import com.example.job3.view.Adapter.UserAdapter
import com.example.job3.viewmodel.FriendListViewModel
import com.google.firebase.auth.FirebaseAuth

class FriendListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFriendListBinding
    private lateinit var adapter: UserAdapter
    private val viewModel: FriendListViewModel by viewModels()
    private val users = mutableListOf<AppUser>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFriendListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ set toolbar AFTER binding is initialized
        setSupportActionBar(binding.toolbar)

        adapter = UserAdapter(users)
        binding.recyclerViewUsers.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewUsers.adapter = adapter

        viewModel.usersLiveData.observe(this) { list ->
            users.clear()
            users.addAll(list)
            adapter.notifyDataSetChanged()
        }

        viewModel.fetchUsers()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_profile -> {
                startActivity(Intent(this, MyProfileActivity::class.java))
                true
            }
            R.id.menu_show_map -> {
                startActivity(Intent(this, GoogleMapActivity::class.java))
                true
            }
            R.id.menu_logout -> {
                FirebaseAuth.getInstance().signOut()
                startActivity(Intent(this, AuthActivity::class.java))
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}