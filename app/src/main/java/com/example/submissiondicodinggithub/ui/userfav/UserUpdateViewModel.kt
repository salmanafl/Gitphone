package com.example.submissiondicodinggithub.ui.userfav

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.submissiondicodinggithub.data.entity.FavoriteUser
import com.example.submissiondicodinggithub.data.userRepo
import kotlinx.coroutines.launch


class UserUpdateViewModel @JvmOverloads constructor(application: Application) : AndroidViewModel(application) {

    private val UserRepo: userRepo = userRepo(application)

    fun insert(user: FavoriteUser) {
        viewModelScope.launch {
            UserRepo.insert(user)
        }
    }
    fun delete(user: FavoriteUser) {
        viewModelScope.launch {
            UserRepo.delete(user)
        }
    }

    fun getFavoriteUser(username: String): LiveData<FavoriteUser> {
        return UserRepo.getFavoriteUser(username)
    }
}