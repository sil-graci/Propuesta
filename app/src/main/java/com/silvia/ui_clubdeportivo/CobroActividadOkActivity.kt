package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class CobroActividadOkActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cobro_activ_ok)
        // Barra AppBar para el encabezado
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_header)
        toolbar.title = "Cobrar Actividad"
        setSupportActionBar(toolbar)

        // Flecha a la izquierda → vuelve al Home
        toolbar.setNavigationOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()   // cierra la Activity actual
        }

        // Cuando se acciona el botón, se abre un popup
        val botonOtroCobro = findViewById<Button>(R.id.btnOtroCobro)

        botonOtroCobro.setOnClickListener {
            val intent = Intent(this, Cobrar::class.java)
            startActivity(intent)

        }
    }
}