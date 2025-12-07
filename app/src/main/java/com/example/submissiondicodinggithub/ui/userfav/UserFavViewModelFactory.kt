package com.example.submissiondicodinggithub.ui.userfav

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.submissiondicodinggithub.data.userRepo

class UserFavViewModelFactory(private val application: Application) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(UserFavViewModel::class.java)) {
            val repository = userRepo(application)
            @Suppress("UNCHECKED_CAST")
            return UserFavViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}