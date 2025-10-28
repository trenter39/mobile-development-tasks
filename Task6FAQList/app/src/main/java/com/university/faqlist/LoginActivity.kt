package com.university.faqlist

import android.content.Intent
import android.util.Patterns
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val loginButton = findViewById<Button>(R.id.btnLogin)
        val registerButton = findViewById<Button>(R.id.btnRegister)
        val result = findViewById<TextView>(R.id.tvResult)
        loginButton.setOnClickListener {
            val emailText = email.text.toString().trim()
            val passText = password.text.toString().trim()
            when {
                emailText.isEmpty() || passText.isEmpty() -> {
                    result.setTextColor(getColor(R.color.colorError))
                    result.text = getString(R.string.error_empty_fields)
                }
                !Patterns.EMAIL_ADDRESS.matcher(emailText).matches() -> {
                    result.text = getString(R.string.incorrect_email_address)
                }
                passText.length < 6 -> {
                    result.setTextColor(getColor(R.color.colorError))
                    result.text = getString(R.string.error_short_password)
                }
                else -> {
                    val intent = Intent(this, RegisterActivity::class.java)
                    startActivity(intent)
                    overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
                }
            }
        }
        registerButton.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
    }
}