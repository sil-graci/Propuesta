package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        setupBottomNav()
        setupCardListeners()
        cargarCuotasPendientes()
    }

    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        bottomNav.selectedItemId = R.id.nav_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.nav_registrar -> {
                    startActivity(Intent(this, Registro::class.java))
                    true
                }

                R.id.nav_actividades -> {
                    startActivity(Intent(this, Actividades::class.java))
                    true
                }

                R.id.nav_home -> true

                R.id.nav_cobrar -> {
                    startActivity(Intent(this, Cobrar::class.java))
                    true
                }

                else -> false
            }
        }
    }

    private fun cargarCuotasPendientes() {
        val container = findViewById<android.widget.LinearLayout>(R.id.containerCuotas)
        container.removeAllViews()

        sociosConCuotaPendiente.forEach { socio ->
            val view = layoutInflater.inflate(R.layout.item_cuota_list, container, false)

            view.findViewById<TextView>(R.id.tvIniciales).text = socio.iniciales
            view.findViewById<TextView>(R.id.tvNombre).text = socio.nombre
            view.findViewById<TextView>(R.id.tvDni).text = "DNI: ${socio.dni}"
            view.findViewById<TextView>(R.id.tvMonto).text = "Pendiente: $${socio.monto}"

            container.addView(view)
        }
    }

    private fun setupCardListeners() {
        findViewById<android.view.View>(R.id.cardRegistro)?.setOnClickListener {
            startActivity(Intent(this, UsersActivity::class.java))
        }
    }
}