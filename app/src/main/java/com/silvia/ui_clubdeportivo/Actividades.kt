package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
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
        toolbar.title = "Emisión de Carnet"
        setSupportActionBar(toolbar)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        // Bottom Nav
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_actividades

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_registrar -> {
                    startActivity(Intent(this, Registro::class.java))
                    true
                }
                R.id.nav_cobrar -> {
                    startActivity(Intent(this, Cobrar::class.java))
                    true
                }
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }
                else -> false
            }
        }

        // ELEMENTOS UI
        val dniInput = findViewById<EditText>(R.id.dniInput)
        val btnBuscar = findViewById<Button>(R.id.btnBuscar)
        val contenedor = findViewById<LinearLayout>(R.id.contenedorCarnet)


        btnBuscar.setOnClickListener {
            // impiar pantalla antes de buscar
            contenedor.visibility = View.GONE


            val dniIngresado = dniInput.text.toString().trim()

            if (dniIngresado.isEmpty()) {
                Toast.makeText(this, "Ingrese un DNI válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val socio = allSocios.find { it.dni == dniIngresado }

            if (socio == null) {
                Toast.makeText(this, "No se encontró ningún socio con ese DNI", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 1. No socio
            if (socio.tipo == "no_socio") {
                Toast.makeText(this, "No se emite carnet para no socios", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            // 2. Cuota pendiente (usando allCobros)
            val tienePendiente = allCobros.any {
                it.socioId == socio.id && it.estado == "pendiente"
            }

            if (tienePendiente) {
                Toast.makeText(this, "El socio tiene cuotas pendientes. No se puede emitir el carnet", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            // 3. Carnet emitido
            val carnet = carnetEmitidos.find { it.socioId == socio.id }

            if (carnet == null) {
                Toast.makeText(this, "Este socio no tiene carnet emitido", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            // 4. Mostrar carnet
            contenedor.visibility = View.VISIBLE


            findViewById<TextView>(R.id.txtNumeroCarnet).text =
                "N° de Carnet: ${carnet.nrocarnet}"

            findViewById<TextView>(R.id.txtNombre).text = socio.nombre
            findViewById<TextView>(R.id.txtDni).text = "DNI: ${socio.dni}"
            findViewById<TextView>(R.id.txtFechaEmision).text =
                "Fecha de emisión: ${carnet.fechaEmision}"
            findViewById<TextView>(R.id.txtFechaVencimiento).text =
                "Fecha de vencimiento: ${carnet.fechaVencimiento}"
        }
    }

}