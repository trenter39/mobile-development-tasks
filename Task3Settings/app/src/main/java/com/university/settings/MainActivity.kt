package com.university.settings

import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.CheckBox
import android.widget.RadioGroup
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var sNotifications : Switch
    private lateinit var sRecommendations: Switch
    private lateinit var cbPeopleLike : CheckBox
    private lateinit var cbILocate : CheckBox
    private lateinit var radioGroup: RadioGroup
    private lateinit var sharedPrefs : SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        sNotifications = findViewById(R.id.sNotifications)
        sRecommendations = findViewById(R.id.sRecommendations)
        cbPeopleLike = findViewById(R.id.cbPeopleLike)
        cbILocate = findViewById(R.id.cbILocate)
        radioGroup = findViewById(R.id.rgNotifications)

        sharedPrefs = getSharedPreferences("settings_pref", MODE_PRIVATE)
    }
    override fun onPause() {
        super.onPause()
        val editor = sharedPrefs.edit()
        editor.putBoolean("notifications_enabled", sNotifications.isChecked)
        editor.putBoolean("recommendations_enabled", sRecommendations.isChecked)
        editor.putBoolean("peoplelike_enabled", cbPeopleLike.isChecked)
        editor.putBoolean("ilocate_enabled", cbILocate.isEnabled)
        editor.putInt("selected_radio", radioGroup.checkedRadioButtonId)
        editor.apply()
    }
    override fun onResume() {
        super.onResume()
        sNotifications.isChecked = sharedPrefs.getBoolean("notifications_enabled", false)
        sRecommendations.isChecked = sharedPrefs.getBoolean("recommendations_enabled", false)
        cbPeopleLike.isChecked = sharedPrefs.getBoolean("peoplelike_enabled", false)
        cbILocate.isChecked = sharedPrefs.getBoolean("ilocate_enabled", false)
        val savedRadioId = sharedPrefs.getInt("selected_radio", -1)
        if (savedRadioId != -1) radioGroup.check(savedRadioId)

    }
}