package com.silvia.ui_clubdeportivo

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayout

class UsersActivity : BaseActivity() {
    
    private var tabActual = 0
    private var subFiltroSocios = 0
    private var textoBusqueda = ""
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_users)
        
        setupTabs()
        setupBuscador()
        setupBottomNavigation(NavItem.HOME)
        actualizarBotonesSocios()
        loadUsuarios()
    }
    
    private fun loadUsuarios() {
        val lista: List<Socio> = when (tabActual) {
            0 -> when (subFiltroSocios) {
                1 -> sociosPendientes
                2 -> sociosAlDia
                else -> sociosActivos
            }
            1 -> noSocios
            2 -> bloqueados
            else -> emptyList()
        }
        
        val result = if (textoBusqueda.isNotEmpty()) {
            lista.filter {
                it.nombre.contains(textoBusqueda, ignoreCase = true) ||
                it.dni.contains(textoBusqueda, ignoreCase = true)
            }
        } else {
            lista
        }
        
        val container = findViewById<LinearLayout>(R.id.containerSocios)
        container.removeAllViews()
        
        val errorColor = getColor(R.color.error)
        val errorLight = getColor(R.color.background)
        val warningColor = getColor(R.color.warning)
        val warningLight = getColor(R.color.background)
        val successColor = getColor(R.color.success)
        val successLight = getColor(R.color.background)
        
        result.forEach { socio ->
            val view = layoutInflater.inflate(R.layout.item_socio, container, false)
            
            view.findViewById<TextView>(R.id.tvIniciales).text = socio.iniciales
            view.findViewById<TextView>(R.id.tvNombre).text = socio.nombre
            view.findViewById<TextView>(R.id.tvDni).text = "DNI ${socio.dni}"
            view.findViewById<TextView>(R.id.tvContacto).text = "${socio.email} · ${socio.telefono}"
            
            val tvEstado = view.findViewById<TextView>(R.id.tvEstado)
            val btnAccion = view.findViewById<Button>(R.id.btnAccion)
            
            val isBloqueado = socio.estado == "bloqueado"
            val isPendiente = socio.cuotaPendiente
            
            when {
                isBloqueado -> {
                    tvEstado.text = "Bloqueado"
                    tvEstado.setBackgroundColor(errorLight)
                    tvEstado.setTextColor(errorColor)
                    btnAccion.text = "Desbloquear"
                    btnAccion.setBackgroundColor(successColor)
                    btnAccion.setTextColor(getColor(R.color.text_on_primary))
                    btnAccion.visibility = View.VISIBLE
                }
                isPendiente -> {
                    tvEstado.text = "Cuota pendiente"
                    tvEstado.setBackgroundColor(warningLight)
                    tvEstado.setTextColor(warningColor)
                    btnAccion.text = "Bloquear"
                    btnAccion.setBackgroundColor(errorColor)
                    btnAccion.setTextColor(getColor(R.color.text_on_primary))
                    btnAccion.visibility = View.VISIBLE
                }
                else -> {
                    tvEstado.text = "Al día"
                    tvEstado.setBackgroundColor(successLight)
                    tvEstado.setTextColor(successColor)
                    btnAccion.visibility = View.GONE
                }
            }
            
            view.setOnClickListener { showDetailDialog(socio) }
            btnAccion.setOnClickListener {  }
            
            container.addView(view)
        }
        
        val etBuscar = findViewById<android.widget.EditText>(R.id.etBuscar)
        val tieneResultados = result.isNotEmpty()
        
        etBuscar.visibility = View.VISIBLE
        findViewById<android.widget.ScrollView>(R.id.scrollContainer).visibility = if (result.isEmpty()) View.GONE else View.VISIBLE
        findViewById<TextView>(R.id.tvEmpty).visibility = if (result.isEmpty()) View.VISIBLE else View.GONE
    }
    
    private fun setupTabs() {
        findViewById<TabLayout>(R.id.tabLayout).addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                tabActual = tab?.position ?: 0
                actualizarUI()
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
        
        findViewById<Button>(R.id.btnTodos).setOnClickListener {
            subFiltroSocios = 0
            actualizarBotonesSocios()
            loadUsuarios()
        }
        
        findViewById<Button>(R.id.btnAlDia).setOnClickListener {
            subFiltroSocios = 2
            actualizarBotonesSocios()
            loadUsuarios()
        }
        
        findViewById<Button>(R.id.btnPendientes).setOnClickListener {
            subFiltroSocios = 1
            actualizarBotonesSocios()
            loadUsuarios()
        }
    }
    
    private fun setupBuscador() {
        // Buscador solo para diseño, sin funcionalidad
    }
    
    private fun actualizarUI() {
        val lySubTabs = findViewById<LinearLayout>(R.id.lySubTabs)
        lySubTabs.visibility = if (tabActual == 0) View.VISIBLE else View.GONE
        actualizarBotonesSocios()
        loadUsuarios()
    }
    
    private fun actualizarBotonesSocios() {
        val btnTodos = findViewById<Button>(R.id.btnTodos)
        val btnAlDia = findViewById<Button>(R.id.btnAlDia)
        val btnPendientes = findViewById<Button>(R.id.btnPendientes)

        if (tabActual == 0) {
            val primaryColor = getColor(R.color.primary)
            val white = getColor(R.color.text_on_primary)

            // Clear background tint to allow custom background color
            btnTodos.backgroundTintList = null
            btnAlDia.backgroundTintList = null
            btnPendientes.backgroundTintList = null

            btnTodos.setBackgroundColor(if (subFiltroSocios == 0) primaryColor else android.graphics.Color.TRANSPARENT)
            btnTodos.setTextColor(if (subFiltroSocios == 0) white else primaryColor)
            btnTodos.setPadding(0, 0, 0, 0)

            btnAlDia.setBackgroundColor(if (subFiltroSocios == 2) primaryColor else android.graphics.Color.TRANSPARENT)
            btnAlDia.setTextColor(if (subFiltroSocios == 2) white else primaryColor)
            btnAlDia.setPadding(0, 0, 0, 0)

            btnPendientes.setBackgroundColor(if (subFiltroSocios == 1) primaryColor else android.graphics.Color.TRANSPARENT)
            btnPendientes.setTextColor(if (subFiltroSocios == 1) white else primaryColor)
            btnPendientes.setPadding(0, 0, 0, 0)

            btnTodos.visibility = View.VISIBLE
            btnAlDia.visibility = View.VISIBLE
            btnPendientes.visibility = View.VISIBLE
        } else {
            btnTodos.visibility = View.GONE
            btnAlDia.visibility = View.GONE
            btnPendientes.visibility = View.GONE
        }
    }
    
    private fun showDetailDialog(socio: Socio) {
        android.app.AlertDialog.Builder(this)
            .setTitle(socio.nombre)
            .setMessage("DNI: ${socio.dni}\nEmail: ${socio.email}\nTeléfono: ${socio.telefono}\nFecha alta: ${socio.fechaAlta}\nEstado: ${socio.estado}\nTipo: ${socio.tipo}")
            .setPositiveButton("Cerrar", null)
            .setNegativeButton("Más opciones") { _, _ -> showOptionsDialog(socio) }
            .show()
    }
    
    private fun showOptionsDialog(socio: Socio) {
        val options = when (tabActual) {
            0, 1 -> arrayOf("Editar", "Eliminar")
            2 -> arrayOf("Desbloquear", "Eliminar")
            else -> arrayOf("Cerrar")
        }
        
        android.app.AlertDialog.Builder(this)
            .setTitle(socio.nombre)
            .setItems(options) { _, _ -> }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
