package com.silvia.ui_clubdeportivo

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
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


        // Flecha a la izquierda → vuelve atrás
        toolbar.setNavigationOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()   // NO  vuelve a la activity Cobrar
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

                R.id.nav_carnet -> {
                    startActivity(Intent(this, CarnetActivity::class.java))
                    true
                }

                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }

                else -> false
            }
        }
        //configuro el cuadro de dialogo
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
            finish()   // NO  vuelve a la activity Cobrar
        }
        dialog.show()
        // Accionar boton de ID

        val botonBuscar = view.findViewById<Button>(R.id.btnBuscar)

        // Comparar socio/no socio
        val rdTipoSocio = view.findViewById<RadioGroup>(R.id.rdTipoSocio)
        val dniInput = view.findViewById<EditText>(R.id.dniInput)
        botonBuscar.setOnClickListener {
            //valido dni
            val dniIngresado = dniInput.text.toString().trim()

            if (dniIngresado.isEmpty()) {
                Toast.makeText(this, "Debe ingresar un DNI válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            //valido tipo socio
            val seleccionado = rdTipoSocio.checkedRadioButtonId

            if (seleccionado == R.id.radioSocio) {
                val intent = Intent(this, CobrarCuotaActivity::class.java)
                startActivity(intent)
                dialog.dismiss()   // cerrar acá
                finish()   // NO  vuelve a la activity Cobrar

            } else if (seleccionado == R.id.radioNoSocio) {
                val intent = Intent(this, CobrarActividadActivity::class.java)
                startActivity(intent)
                finish()   // NO  vuelve a la activity Cobrar

            } else {
                Toast.makeText(this, "Debe seleccionar Socio o No Socio", Toast.LENGTH_LONG).show()

            }
        }
    }
}