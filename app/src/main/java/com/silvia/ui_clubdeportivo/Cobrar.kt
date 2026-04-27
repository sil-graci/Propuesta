package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class Cobrar : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cobrar)

        // Barra AppBar para el encabezado
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_header)
        toolbar.title = "Cobrar"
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
        // Accionar boton de ID
        val botonBuscar = findViewById<Button>(R.id.btnBuscar)

        // Comparar socio/no socio
        val rdTipoSocio = findViewById<RadioGroup>(R.id.rdTipoSocio)

        botonBuscar.setOnClickListener {

            val seleccionado = rdTipoSocio.checkedRadioButtonId

            if (seleccionado == R.id.radioSocio) {
                val intent = Intent(this, CobrarCuotaActivity::class.java)
                startActivity(intent)

            } else if (seleccionado == R.id.radioNoSocio) {
                val intent = Intent(this, CobrarActividadActivity::class.java)
                startActivity(intent)
            }
        }

    }
}