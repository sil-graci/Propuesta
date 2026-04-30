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
        val socioId = intent.getIntExtra("socioId", -1)
        val socio = allSocios.find { it.id == socioId }

        val txtSocioNumero = findViewById<TextView>(R.id.txtSocioNumero)
        val txtSocioNombre = findViewById<TextView>(R.id.txtSocioNombre)
        val txtSocioDni = findViewById<TextView>(R.id.txtSocioDni)
        val txtIniciales = findViewById<TextView>(R.id.txtIniciales)

        if (socio != null) {
            txtSocioNumero.text = "Cliente Nro ${socio.id}"
            txtSocioNombre.text = socio.nombre
            txtSocioDni.text = "DNI: ${socio.dni}"
            txtIniciales.text = socio.iniciales
        }
        // Cuando se acciona el botón, se abre un popup
        val botonOtroCobro = findViewById<Button>(R.id.btnOtroCobro)

        botonOtroCobro.setOnClickListener {
            val intent = Intent(this, Cobrar::class.java)
            startActivity(intent)

        }
    }
}