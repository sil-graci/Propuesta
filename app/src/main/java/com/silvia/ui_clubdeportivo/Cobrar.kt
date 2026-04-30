package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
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
        //defino variables antes de buscar
        val dniInput = findViewById<EditText>(R.id.dniInput)
        val contenedorDatos = findViewById<LinearLayout>(R.id.contenedorDatosSocio)
        val txtNombre = findViewById<TextView>(R.id.txtNombreSocio)
        val txtDni = findViewById<TextView>(R.id.txtDniSocio)
        val txtEstado = findViewById<TextView>(R.id.txtEstadoSocio)
        val txtVencimiento = findViewById<TextView>(R.id.txtVencimientoSocio)
        val txtCuotaPendiente = findViewById<TextView>(R.id.txtCuotaPendiente)



        // Accionar boton de ID
        val botonBuscar = findViewById<Button>(R.id.btnBuscar)


        botonBuscar.setOnClickListener {

            val dniIngresado = dniInput.text.toString().trim()

            if (dniIngresado.isEmpty()) {
                Toast.makeText(this, "Ingresá un DNI", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Buscar socio por DNI
            val socioEncontrado = allSocios.find {   it.dni.startsWith(dniIngresado)}

            if (socioEncontrado == null) {
                Toast.makeText(this, "No existe un socio con ese DNI", Toast.LENGTH_LONG).show()
                contenedorDatos.visibility = View.GONE
                return@setOnClickListener
            }

            // Mostrar datos del socio
            contenedorDatos.visibility = View.VISIBLE
            txtNombre.text = "Nombre: ${socioEncontrado.nombre}"
            txtDni.text = "DNI: ${socioEncontrado.dni}"
            txtEstado.text = "Estado: ${socioEncontrado.estado}"
            txtVencimiento.text = "Vencimiento: ${socioEncontrado.fechaVencimiento.ifEmpty { "No aplica" }}"
            txtCuotaPendiente.text = if (socioEncontrado.cuotaPendiente)
                "Cuota pendiente: Sí (${socioEncontrado.monto})"
            else
                "Cuota pendiente: No"



            if (socioEncontrado.tipo == "socio") {
                val intent = Intent(this, CobrarCuotaActivity::class.java)
                intent.putExtra("socioId", socioEncontrado.id)
                startActivity(intent)
            }

            else {
                val intent = Intent(this, CobrarActividadActivity::class.java)
                intent.putExtra("socioId", socioEncontrado.id)
                startActivity(intent)
            }
        }

    }
    //Inicializo el contenedor y el DNI
    override fun onResume() {
        super.onResume()
        val contenedorDatos = findViewById<LinearLayout>(R.id.contenedorDatosSocio)
        val dniInput = findViewById<EditText>(R.id.dniInput)

        contenedorDatos.visibility = View.GONE
        dniInput.text.clear()
    }

}