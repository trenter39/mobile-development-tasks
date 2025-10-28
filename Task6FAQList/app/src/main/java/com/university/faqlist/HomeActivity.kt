package com.university.faqlist

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FAQAdapter
    private lateinit var bottomNavigation: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
        bottomNavigation = findViewById(R.id.bottomNavigation)
        recyclerView = findViewById(R.id.faqRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        bottomNavigation.selectedItemId = R.id.menu_home

        val faqList = listOf(
            FAQItem("How to log into the account?", "Enter your email and password, then press 'Sign in'."),
            FAQItem("How can I register a new account?", "On the login screen, tap 'Register' and fill out all the fields."),
            FAQItem("What should I do if I forgot my password?", "Tap 'Forgot password?' and follow the recovery steps."),
            FAQItem("Can I change the app language?", "Yes, go to Settings and select your preferred language."),
            FAQItem("How do I delete my account?", "Please contact support at support@gmail.com to request account deletion."),
            FAQItem("Can I use the app offline?", "Yes, some features work without an internet connection."),
            FAQItem("How can I contact support?", "Email us at support@gmail.com or use the feedback form.")
        )
        adapter = FAQAdapter(faqList)
        recyclerView.adapter = adapter

        bottomNavigation.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.menu_home -> {
                    true
                }
                R.id.menu_profile -> {
                    val intent = Intent(this, WelcomeActivity::class.java)
                    startActivity(intent)
                    overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
                    true
                }
                R.id.menu_settings -> {
                    val intent = Intent(this, SettingsActivity::class.java)
                    startActivity(intent)
                    overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
                    true
                }
                else -> false
            }
        }
    }
}
