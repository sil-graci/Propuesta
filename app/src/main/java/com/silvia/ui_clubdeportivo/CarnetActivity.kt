package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class CarnetActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_carnet)

        // Barra AppBar para el encabezado
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_header)
        toolbar.title = "Emisión de Carnet"
        // Flecha a la izquierda → vuelve atrás

        toolbar.setNavigationOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()   //
        }

        // Bottom Nav
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_carnet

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
                Toast.makeText(this, "Ingresá un DNI", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 4. Mostrar carnet
            contenedor.visibility = View.VISIBLE


            findViewById<TextView>(R.id.txtNumeroCarnet).text =
                "N° de Carnet: 10"

            findViewById<TextView>(R.id.txtNombre).text = "Martín López"
            findViewById<TextView>(R.id.txtDni).text = "DNI: $dniIngresado"
            findViewById<TextView>(R.id.txtFechaEmision).text =
                "Fecha de emisión: 14/10/2025"
            findViewById<TextView>(R.id.txtFechaVencimiento).text =
                "Fecha de vencimiento: 4/10/2026"



        }
        val icon = findViewById<ImageView>(R.id.btnDescargar)
        icon.setOnClickListener {
            Toast.makeText(this, "Archivo descargado exitosamente", Toast.LENGTH_LONG).show()
        }

    }

}