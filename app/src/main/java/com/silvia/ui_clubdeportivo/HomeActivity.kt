package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.PopupMenu
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        setupCardListeners()
        setupBottomNavigation(NavItem.HOME)
        cargarCuotasPendientes()
    }

    override fun onResume() {
        super.onResume()
        cargarCuotasPendientes()
    }

    private fun cargarCuotasPendientes() {
        val container = findViewById<android.widget.LinearLayout>(R.id.containerCuotas)
        container.removeAllViews()

        sociosConCuotaPendiente.forEach { socio ->
            val view = layoutInflater.inflate(R.layout.item_cuota_list, container, false)

            view.findViewById<TextView>(R.id.tvIniciales).text = socio.iniciales
            view.findViewById<TextView>(R.id.tvNombre).text = socio.nombre
            view.findViewById<TextView>(R.id.tvDni).text = "DNI: ${socio.dni}"
            view.findViewById<TextView>(R.id.tvMonto).text = "Pendiente: $${socio.monto}"
            view.findViewById<android.widget.Button>(R.id.btnBloquear).setOnClickListener { }

            container.addView(view)
        }

        val tvNoCuotas = findViewById<View>(R.id.tvNoCuotas)
        tvNoCuotas.visibility = if (sociosConCuotaPendiente.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun setupCardListeners() { 
        findViewById<View>(R.id.cardRegistro)?.setOnClickListener {
            startActivity(Intent(this, UsersActivity::class.java))
        }
    }    
}
