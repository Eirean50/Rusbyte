package com.example.login

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val tvLoginLink = findViewById<TextView>(R.id.tvLoginLink)
        val tabPatient = findViewById<TextView>(R.id.tabPatient)
        val tabStaff = findViewById<TextView>(R.id.tabStaff)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)

        // 2. NAVIGATION LOGIC
        // Babalik sa Login Screen pag clinick ang "Sign In" link
        tvLoginLink.setOnClickListener {
            finish()
        }

        // 3. TOGGLE VISIBILITY LOGIC (Visual switch lang para sa Staff vs Patient)
        tabStaff.setOnClickListener {
            tabStaff.setBackgroundResource(R.drawable.bg_toggle_active)
            tabStaff.setTextColor(Color.parseColor("#0F172A"))
            tabPatient.setBackgroundResource(0)
            tabPatient.setTextColor(Color.parseColor("#64748B"))
        }

        tabPatient.setOnClickListener {
            tabPatient.setBackgroundResource(R.drawable.bg_toggle_active)
            tabPatient.setTextColor(Color.parseColor("#0F172A"))
            tabStaff.setBackgroundResource(0)
            tabStaff.setTextColor(Color.parseColor("#64748B"))
        }

        // 4. REGISTER BUTTON LOGIC
        btnRegister.setOnClickListener {
            val pass = etPassword.text.toString()
            val confirmPass = etConfirmPassword.text.toString()

            if (pass.isEmpty()) {
                Toast.makeText(this, "Please enter a password", Toast.LENGTH_SHORT).show()
            } else if (pass != confirmPass) {
                Toast.makeText(this, "Passwords do not match!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Registered Successfully!", Toast.LENGTH_SHORT).show()
                // Dito mo ilalagay ang intent papuntang Dashboard sa susunod
            }
        }
    }
}