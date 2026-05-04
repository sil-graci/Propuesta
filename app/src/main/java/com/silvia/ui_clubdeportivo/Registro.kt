package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioGroup
import android.widget.TextView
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

                R.id.nav_carnet -> {
                    startActivity(Intent(this, CarnetActivity::class.java))
                    true
                }

                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }

                R.id.nav_cobrar -> {
                    startActivity(Intent(this, Cobrar::class.java))
                    true
                }

                else -> false
            }
        }

        val layoutCargarApto = findViewById<LinearLayout>(R.id.layoutCargarApto)
        val txtCargarApto = findViewById<TextView>(R.id.txtCargarApto)
        val checkApto = findViewById<CheckBox>(R.id.checkApto)

        layoutCargarApto.setOnClickListener {
            if (!checkApto.isChecked) {
                Toast.makeText(this, "Primero debe marcar 'Apto físico'", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "PDF cargado", Toast.LENGTH_SHORT).show()
                txtCargarApto.text = "Archivo cargado ✔"
            }
        }

        botonRegistrar.setOnClickListener {
            val nombre = findViewById<EditText>(R.id.campoNombre)
            val apellido = findViewById<EditText>(R.id.campoApellido)
            val dni = findViewById<EditText>(R.id.campoDni)
            val direccion = findViewById<EditText>(R.id.campoDireccion)
            val telefono = findViewById<EditText>(R.id.campoTelefono)
            val correo = findViewById<EditText>(R.id.campoCorreo)
            val radioGroup = findViewById<RadioGroup>(R.id.radioGroupTipo)


            if (nombre.text.toString().isEmpty() ||
                apellido.text.toString().isEmpty() ||
                dni.text.toString().isEmpty() ||
                direccion.text.toString().isEmpty() ||
                telefono.text.toString().isEmpty() ||
                correo.text.toString().isEmpty()

                ) {
                Toast.makeText(this, "Debe completar los campos obligatorios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener

            }

            if (radioGroup.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Debe seleccionar Socio o No socio", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            MaterialAlertDialogBuilder(this)
                .setTitle("Confirmar registro")
                .setMessage("¿Desea registrar este socio/no socio?")
                .setPositiveButton("Sí") { _, _ ->

                    MaterialAlertDialogBuilder(this)
                        .setTitle("Éxito")
                        .setMessage("El registro se guardó correctamente")
                        .setPositiveButton("OK") { _, _ ->

                            val intent = Intent(this, Cobrar::class.java)
                            startActivity(intent)
                            finish()

                        }
                        .show()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}