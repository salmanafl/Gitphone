package com.example.submissiondicodinggithub.ui.darkmode

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.submissiondicodinggithub.ui.SettingPreference
import kotlinx.coroutines.launch

class darkModeViewModel (private val pref: SettingPreference) : ViewModel() {
    fun getTheme(): LiveData<Boolean> {
        return pref.getTheme().asLiveData()
    }
    fun saveTheme(isDarkModeActive: Boolean) {
        viewModelScope.launch {
            pref.saveTheme(isDarkModeActive)
        }
    }
}