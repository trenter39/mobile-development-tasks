package com.university.authorization

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val loginButton = findViewById<Button>(R.id.btnLogin)
        val result = findViewById<TextView>(R.id.tvResult)
        loginButton.setOnClickListener {
            val userText = username.text.toString().trim()
            val passText = password.text.toString().trim()
            when {
                userText.isEmpty() || passText.isEmpty() -> {
                    result.setTextColor(getColor(R.color.colorError))
                    result.text = getString(R.string.error_empty_fields)
                }
                passText.length < 6 -> {
                    result.setTextColor(getColor(R.color.colorError))
                    result.text = getString(R.string.error_short_password)
                }
                else -> {
                    result.setTextColor(getColor(R.color.colorSuccess))
                    result.text = getString(R.string.success_login)

                    Snackbar.make(loginButton, getString(R.string.success_login), Snackbar.LENGTH_SHORT).show()
                }
            }
        }
    }
}