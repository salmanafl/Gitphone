package com.example.submissiondicodinggithub.ui.darkmode

import android.os.Bundle
import android.widget.CompoundButton
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.ViewModelProvider
import com.example.submissiondicodinggithub.R
import com.example.submissiondicodinggithub.ui.SettingPreference
import com.example.submissiondicodinggithub.ui.datastore
import com.google.android.material.switchmaterial.SwitchMaterial

class DarkModeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dark_mode)
        val switchTheme = findViewById<SwitchMaterial>(R.id.SwitchTheme)
        val pref = SettingPreference.getInstance(application.datastore)
        val mainViewModel = ViewModelProvider(this, DarkModelFactory(pref)).get(
            darkModeViewModel::class.java
        )
        mainViewModel.getTheme().observe(this) { isDarkModeActive: Boolean ->
            if (isDarkModeActive) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                switchTheme.isChecked = true
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                switchTheme.isChecked = false
            }
        }
        switchTheme.setOnCheckedChangeListener { _: CompoundButton?, isChecked: Boolean ->
            mainViewModel.saveTheme(isChecked)
        }
    }
}
