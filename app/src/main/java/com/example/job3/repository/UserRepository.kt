package com.example.job3.repository

import com.example.job3.model.AppUser
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class UserRepository {

    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    fun register(email: String, password: String, onComplete: (Boolean, String?) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { userCredential ->
                val user = userCredential.user
                user?.let {
                    val appUser = AppUser(
                        userId = it.uid,
                        userEmail = it.email ?: ""
                    )
                    firestore.collection("AppUsers").document(it.uid).set(appUser)
                        .addOnSuccessListener { onComplete(true, null) }
                        .addOnFailureListener { e -> onComplete(false, e.message) }
                }
            }
            .addOnFailureListener { e -> onComplete(false, e.message) }
    }

    fun login(email: String, password: String, onComplete: (Boolean, String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { onComplete(true, null) }
            .addOnFailureListener { e -> onComplete(false, e.message) }
    }

    fun getCurrentUser() = auth.currentUser

    fun getUser(uid: String, onResult: (AppUser?) -> Unit) {
        firestore.collection("AppUsers").document(uid).get()
            .addOnSuccessListener { doc ->
                onResult(doc.toObject(AppUser::class.java))
            }
            .addOnFailureListener { onResult(null) }
    }

    fun updateDisplayName(uid: String, name: String, onComplete: (Boolean, String?) -> Unit) {
        firestore.collection("AppUsers").document(uid)
            .update("displayName", name)
            .addOnSuccessListener { onComplete(true, null) }
            .addOnFailureListener { e -> onComplete(false, e.message) }
    }

    fun fetchAllUsers(onResult: (List<AppUser>) -> Unit) {
        firestore.collection("AppUsers")
            .addSnapshotListener { snapshot, _ ->
                snapshot?.let { onResult(it.toObjects(AppUser::class.java)) }
            }
    }

    fun updateLocation(uid: String, latitude: Double, longitude: Double) {
        firestore.collection("AppUsers").document(uid)
            .update(mapOf("latitude" to latitude, "longitude" to longitude))
    }
}