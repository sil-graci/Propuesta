package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder

import android.widget.Toast
import com.google.android.material.appbar.MaterialToolbar

class Registro : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)
        val botonRegistrar = findViewById<Button>(R.id.btnRegistrar)

        botonRegistrar.setOnClickListener {
            Toast.makeText(this, "Registro guardado", Toast.LENGTH_SHORT).show()
        }

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_header)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Registro de usuario"

        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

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

        botonRegistrar.setOnClickListener {
            MaterialAlertDialogBuilder(this)
                .setTitle("Confirmar registro")
                .setMessage("¿Desea registrar este socio/no socio?")
                .setPositiveButton("Sí") { _, _ ->

                    MaterialAlertDialogBuilder(this)
                        .setTitle("Éxito")
                        .setMessage("El registro se guardó correctamente")
                        .setPositiveButton("OK", null)
                        .show()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}