package com.example.login

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity

class ForgotPasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val btnSendReset = findViewById<Button>(R.id.btnSendReset)
        val etResetEmail = findViewById<EditText>(R.id.etResetEmail)

        // 1. CUSTOM BACK BUTTON LOGIC (Para sa UI Button)
        btnBack.setOnClickListener {
            performBackNavigation()
        }

        // 2. SYSTEM BACK BUTTON LOGIC (Para sa physical/gesture back ng phone)
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                performBackNavigation()
            }
        })

        // 3. SEND RESET LINK LOGIC
        btnSendReset.setOnClickListener {
            val email = etResetEmail.text.toString().trim()
            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter your email address", Toast.LENGTH_SHORT).show()
            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Reset link sent to $email", Toast.LENGTH_LONG).show()
                etResetEmail.text.clear()
            }
        }
    }

    // Isang function lang para sa parehong back actions
    private fun performBackNavigation() {
        finish() // Isasara ang activity
        // Opsyonal: Animation transition (Slide out)
        // overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }
}