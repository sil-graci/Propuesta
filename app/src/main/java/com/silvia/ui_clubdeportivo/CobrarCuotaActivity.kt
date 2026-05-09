package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class CobrarCuotaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cobrar_cuota)

        // Barra AppBar para el encabezado
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_header)
        toolbar.title = "Cobrar Cuota"
        setSupportActionBar(toolbar)

        // Flecha a la izquierda → vuelve al menu
        toolbar.setNavigationOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        //Barra de Navegacion inferior
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Resaltar el ítem actual
        bottomNav.selectedItemId = R.id.nav_cobrar

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                //Sola va a Home en cobrar
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }

                else -> false
            }
        }
        // Cuando se acciona el botón, se abre un popup
        val botonCobrar = findViewById<Button>(R.id.btnCobrar)

        botonCobrar.setOnClickListener {
            val monto = findViewById<EditText>(R.id.montoInput)
            val fecha = findViewById<EditText>(R.id.fechaInput)
            if (monto.text.toString().isEmpty()||
                fecha.text.toString().isEmpty()
            )
            {
                Toast.makeText(this, "Debe completar los campos obligatorios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener

            }


            MaterialAlertDialogBuilder(this)
                .setTitle("Confirmar")
                .setMessage("¿Confirma el pago?")
                .setPositiveButton("Si") { _, _ ->
                    val dialog = MaterialAlertDialogBuilder(this)
                        .setIcon(R.drawable.exitoso)
                        .setTitle("Pago exitoso")
                        .setMessage("El pago se registró correctamente.")

                        .setPositiveButton("Aceptar") { _, _ ->
                            val intent = Intent(this, HomeActivity::class.java)
                            startActivity(intent)
                        }
                        .create()

                    dialog.show()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}