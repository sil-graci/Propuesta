package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar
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