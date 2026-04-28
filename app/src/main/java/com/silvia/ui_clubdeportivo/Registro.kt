package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Registro : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)

        // Barra de navegación inferior
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Marcar esta pantalla como seleccionada
        bottomNav.selectedItemId = R.id.nav_registrar

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_registrar -> true // ya estás acá

                R.id.nav_actividades -> {
                    startActivity(Intent(this, Actividades::class.java))
                    true
                }

                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }

                else -> false
            }
        }
    }
}