package com.example.job3.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.job3.model.AppUser
import com.example.job3.repository.UserRepository

class ProfileViewModel : ViewModel() {

    private val repository = UserRepository()
    val userLiveData = MutableLiveData<AppUser?>()
    val updateResult = MutableLiveData<Pair<Boolean, String?>>()

    fun loadUser(uid: String) {
        repository.getUser(uid) { user ->
            userLiveData.postValue(user)
        }
    }

    fun updateName(uid: String, name: String) {
        repository.updateDisplayName(uid, name) { success, msg ->
            updateResult.postValue(success to msg)
        }
    }
}