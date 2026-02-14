package com.example.applogin

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnAcceder = findViewById<Button>(R.id.btnAcceder)

        // 1. Verificar si ya hay usuario en sesión
        val sharedPref = getSharedPreferences("UserSession", Context.MODE_PRIVATE)
        val savedUsername = sharedPref.getString("username", null)
        if (savedUsername != null) {
            // Si ya hay sesión, ir directo a WelcomeActivity
            val intent = Intent(this, WelcomeActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnAcceder.setOnClickListener {
            val email = edtEmail.text.toString().trim()
            val password = edtPassword.text.toString().trim()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                // Guardar usuario en SharedPreferences
                sharedPref.edit().putString("username", email).apply()

                // Ir a WelcomeActivity
                val intent = Intent(this, WelcomeActivity::class.java)
                startActivity(intent)
                finish() // cerrar MainActivity para no volver al login
            } else {
                Toast.makeText(this, "Por favor, rellena todos los campos.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
