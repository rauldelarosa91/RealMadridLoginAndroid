package com.example.applogin

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        // Referencias a los TextViews
        val tvWelcomeMessage = findViewById<TextView>(R.id.tvWelcomeMessage)

        // Obtener SharedPreferences
        val sharedPref = getSharedPreferences("UserSession", Context.MODE_PRIVATE)

        // Obtener el username guardado en SharedPreferences
        val username = sharedPref.getString("username", null)

        if (username != null) {
            tvWelcomeMessage.text = username
        } else {
            // Si no hay usuario, redirigir a login
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Referencias a botones
        val btnCerrarSesion = findViewById<Button>(R.id.btnCerrarSesion)
        val btnVerPerfil = findViewById<Button>(R.id.btnVerPerfil)
        val btnAjustes = findViewById<Button>(R.id.btnAjustes)

        // Acción del botón Cerrar Sesión
        btnCerrarSesion.setOnClickListener {
            // Borrar usuario de SharedPreferences
            sharedPref.edit().clear().apply()

            // Volver a MainActivity y cerrar todas las demás
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Botones de ejemplo (puedes implementar luego)
        btnVerPerfil.setOnClickListener {
            // Aquí iría el intent a la actividad de perfil
        }

        btnAjustes.setOnClickListener {
            // Aquí iría el intent a la actividad de ajustes
        }
    }
}
