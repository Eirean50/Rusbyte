package com.example.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Hanapin ang mga views
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnSignUp = findViewById<TextView>(R.id.btnSignUp)
        // Idinagdag itong Forgot Password link
        val tvForgotPassword = findViewById<TextView>(R.id.tvForgotPassword)

        // 2. Login Button logic
        btnLogin.setOnClickListener {
            Toast.makeText(this, "Login button clicked!", Toast.LENGTH_SHORT).show()
        }

        // 3. Navigation sa RegisterActivity
        btnSignUp.setOnClickListener {
            val intent = Intent(this@MainActivity, RegisterActivity::class.java)
            startActivity(intent)
        }

        // 4. Navigation sa ForgotPasswordActivity (BAGONG DAGDAG)
        tvForgotPassword.setOnClickListener {
            val intent = Intent(this@MainActivity, ForgotPasswordActivity::class.java)
            startActivity(intent)
        }
    }
}