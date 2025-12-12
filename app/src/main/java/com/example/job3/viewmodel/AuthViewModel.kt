package com.example.job3.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.job3.repository.UserRepository

class AuthViewModel : ViewModel() {

    private val repository = UserRepository()

    val loginResult = MutableLiveData<Pair<Boolean, String?>>()
    val registerResult = MutableLiveData<Pair<Boolean, String?>>()

    fun login(email: String, password: String) {
        repository.login(email, password) { success, msg ->
            loginResult.postValue(success to msg)
        }
    }

    fun register(email: String, password: String) {
        repository.register(email, password) { success, msg ->
            registerResult.postValue(success to msg)
        }
    }

    fun getCurrentUser() = repository.getCurrentUser()
}