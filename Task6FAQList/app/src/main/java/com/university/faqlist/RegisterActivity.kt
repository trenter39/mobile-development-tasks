package com.university.faqlist

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        val email = findViewById<EditText>(R.id.etEmail)
        val name = findViewById<EditText>(R.id.etName)
        val password = findViewById<EditText>(R.id.etPassword)
        val repeatPassword = findViewById<EditText>(R.id.etRepeatPassword)
        val registerButton = findViewById<Button>(R.id.btnRegister)
        val loginButton = findViewById<Button>(R.id.btnLogin)
        val result = findViewById<TextView>(R.id.tvResult)
        val acceptConditions = findViewById<CheckBox>(R.id.cbAcceptConditions)

        registerButton.isEnabled = false

        acceptConditions.setOnCheckedChangeListener { _, isChecked ->
            registerButton.isEnabled = isChecked
        }

        registerButton.setOnClickListener {
            val emailText = email.text.toString().trim()
            val nameText = name.text.toString().trim()
            val passText = password.text.toString().trim()
            val repeatPassText = repeatPassword.text.toString().trim()

            when {
                emailText.isEmpty() || nameText.isEmpty() || passText.isEmpty() || repeatPassText.isEmpty() -> {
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
                passText != repeatPassText -> {
                    result.setTextColor(getColor(R.color.colorError))
                    result.text = getString(R.string.error_password_mismatch)
                }
                else -> {
                    val sharedPreferences = getSharedPreferences("DataPrefs", MODE_PRIVATE)
                    val editor = sharedPreferences.edit()
                    editor.putString("username", nameText)
                    editor.apply()
                    val intent = Intent(this, WelcomeActivity::class.java)
                    startActivity(intent)
                    overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
                }
            }
        }

        loginButton.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
    }
}