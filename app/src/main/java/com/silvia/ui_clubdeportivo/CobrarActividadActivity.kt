package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class CobrarActividadActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cobrar_actividad)

        // Barra AppBar para el encabezado
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_header)
        toolbar.title = "Cobrar Actividad"
        setSupportActionBar(toolbar)

        // Flecha a la izquierda → vuelve atrás
        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }


        //Barra de Navegacion inferior
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Resaltar el ítem actual
        bottomNav.selectedItemId = R.id.nav_cobrar

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_registrar -> {
                    startActivity(Intent(this, Registro::class.java))
                    true
                }
                R.id.nav_actividades-> {
                    startActivity(Intent(this, Actividades::class.java))
                    true
                }
                R.id.nav_home-> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }
                else -> false
            }
        }

        // Cuando se acciona el botón, se abre un popup
        val botonCobrar = findViewById<Button>(R.id.btnCobrar)

        botonCobrar.setOnClickListener {
            MaterialAlertDialogBuilder(this)
                .setTitle("Confirmar")
                .setMessage("¿Confirma el pago?")
                .setPositiveButton("Si") { _, _ ->
                    val intent = Intent(this, CobroActividadOkActivity::class.java)

                    startActivity(intent)
                }
                .setNegativeButton("No", null)
                .show()
        }

    }
}