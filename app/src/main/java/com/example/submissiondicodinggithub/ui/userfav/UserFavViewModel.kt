package com.example.submissiondicodinggithub.ui.userfav

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.submissiondicodinggithub.data.entity.FavoriteUser
import com.example.submissiondicodinggithub.data.userRepo

class UserFavViewModel (private val repository: userRepo) : ViewModel(){
    private val users = MutableLiveData<List<FavoriteUser>>()
    val _user: LiveData<List<FavoriteUser>> = users

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun getAllFav() {
        _isLoading.value = true
        repository.getAllFav().observeForever { ListUser ->
            users.value = ListUser
            _isLoading.value = false
        }
    }
}