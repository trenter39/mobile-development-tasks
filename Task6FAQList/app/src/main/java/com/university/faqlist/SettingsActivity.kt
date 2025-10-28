package com.university.faqlist

import android.content.Intent
import android.os.Bundle
import android.widget.AutoCompleteTextView
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class SettingsActivity: AppCompatActivity() {
    private lateinit var dropdownLanguage: AutoCompleteTextView
    private lateinit var switchTheme: Button
    private lateinit var btnSave: Button
    private lateinit var bottomNavigation: BottomNavigationView

    override fun onCreate(savedInstance: Bundle?) {
        super.onCreate(savedInstance)
        setContentView(R.layout.activity_settings)

        dropdownLanguage = findViewById(R.id.dropdownLanguage)
        switchTheme = findViewById(R.id.switchTheme)
        btnSave = findViewById(R.id.btnSave)
        bottomNavigation = findViewById(R.id.bottomNavigation)
        bottomNavigation.selectedItemId = R.id.menu_settings

        bottomNavigation.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.menu_home -> {
                    val intent = Intent(this, HomeActivity::class.java)
                    startActivity(intent)
                    overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
                    true
                }
                R.id.menu_profile -> {
                    val intent = Intent(this, WelcomeActivity::class.java)
                    startActivity(intent)
                    overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
                    true
                }
                R.id.menu_settings -> {
                    true
                }
                else -> false
            }
        }
    }
}