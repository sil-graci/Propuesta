package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class Actividades : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_actividades)

        // Barra AppBar para el encabezado
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_header)
        toolbar.title = "Actividades"
        setSupportActionBar(toolbar)

        // Flecha a la izquierda → vuelve atrás
        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
        //Barra de Navegacion inferior
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        // Resaltar el ítem actual
        bottomNav.selectedItemId = R.id.nav_actividades

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_registrar -> {
                    startActivity(Intent(this, Registro::class.java))
                    true
                }
                R.id.nav_cobrar-> {
                    startActivity(Intent(this, Cobrar::class.java))
                    true
                }
                R.id.nav_home-> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}