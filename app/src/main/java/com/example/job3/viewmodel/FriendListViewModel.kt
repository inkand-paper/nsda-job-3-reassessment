package com.example.job3.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.job3.model.AppUser
import com.example.job3.repository.UserRepository

class FriendListViewModel : ViewModel() {

    private val repository = UserRepository()
    val usersLiveData = MutableLiveData<List<AppUser>>()

    fun fetchUsers() {
        repository.fetchAllUsers { users ->
            usersLiveData.postValue(users)
        }
    }
}