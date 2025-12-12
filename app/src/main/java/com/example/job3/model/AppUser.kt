package com.example.job3.model

data class AppUser(
    val userId: String = "",
    val userEmail: String = "",
    var displayName: String? = null,
    var latitude: Double? = null,
    var longitude: Double? = null
)