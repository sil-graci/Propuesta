package com.silvia.ui_clubdeportivo

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioGroup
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

        // contenedor carnet
        val contenedor = findViewById<LinearLayout>(R.id.contenedorCarnet)

        //configurar el cuadro de dialogo
        val view = layoutInflater.inflate(R.layout.dialog_buscar_socio, null)

        val dialog = AlertDialog.Builder(this)
            .setView(view)
            .setCancelable(false)
            .create()

        // que el usuario pueda salir del popup
        dialog.setCancelable(true)
        dialog.setCanceledOnTouchOutside(true)

        // Si el usuario toca atrás o afuera → volver al Home
        dialog.setOnCancelListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        dialog.show()
        // Accionar boton de ID

        val botonBuscar = view.findViewById<Button>(R.id.btnBuscar)

        // Comparar socio/no socio
        val rdTipoSocio = view.findViewById<RadioGroup>(R.id.rdTipoSocio)
        val dniInput = view.findViewById<EditText>(R.id.dniInput)

        botonBuscar.setOnClickListener {
            // limpiar pantalla antes de buscar
            contenedor.visibility = View.GONE

            //validar dni
            val dniIngresado = dniInput.text.toString().trim()

            if (dniIngresado.isEmpty()) {
                Toast.makeText(this, "Debe ingresar un DNI válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            //validar tipo socio
            val seleccionado = rdTipoSocio.checkedRadioButtonId

            if (seleccionado != R.id.radioSocio) {
                Toast.makeText(this, "Solo se emite carnet al socio", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            // cerrar cuadro de dialogo
            dialog.dismiss()

            // Mostrar carnet
            contenedor.visibility = View.VISIBLE


            findViewById<TextView>(R.id.txtNumeroCarnet).text =
                "N° de Carnet: 10"

            findViewById<TextView>(R.id.txtNombre).text = "Martín López"
            findViewById<TextView>(R.id.txtDni).text = "DNI: $dniIngresado"
            findViewById<TextView>(R.id.txtFechaEmision).text =
                "Fecha de emisión: 14/10/2025"
            findViewById<TextView>(R.id.txtFechaVencimiento).text =
                "Fecha de vencimiento: 4/10/2026"

            val icon = findViewById<ImageView>(R.id.btnDescargar)
            icon.setOnClickListener {
                Toast.makeText(this, "Archivo descargado exitosamente", Toast.LENGTH_LONG).show()
            }

        }

    }

}