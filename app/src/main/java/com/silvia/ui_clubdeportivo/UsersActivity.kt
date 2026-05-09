package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import com.google.android.material.appbar.MaterialToolbar

class UsersActivity : BaseActivity() {

    private var textoBusqueda = ""
    private var filtroActual = 0 // 0=Socios, 1=No socios, 2=Bloqueados

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_users)
      
        // Barra AppBar para el encabezado
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_header)
        toolbar.title = "Socios/No Socios"
        setSupportActionBar(toolbar)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        setupFiltros()
        setupBuscador()
        setupBottomNavigation(NavItem.HOME)
        loadUsuarios()
    }

    private fun loadUsuarios() {
        val lista = when (filtroActual) {
            0 -> sociosActivos
            1 -> noSocios
            else -> bloqueados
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

        val avatarImages = listOf(
            R.drawable.imagen1, R.drawable.imagen2, R.drawable.imagen3,
            R.drawable.imagen4, R.drawable.imagen5,R.drawable.imagen6,R.drawable.imagen7
        )

        result.forEach { socio ->
            val view = layoutInflater.inflate(R.layout.item_socio, container, false)

            val imgAvatar = view.findViewById<ImageView>(R.id.imgAvatar)
            //imgAvatar.setImageResource(avatarImages.random())

            // Avatar fijo por socio
            val avatar = avatarImages[(socio.id - 1) % avatarImages.size]
            imgAvatar.setImageResource(avatar)

            view.findViewById<TextView>(R.id.tvNombre).text = socio.nombre
            view.findViewById<TextView>(R.id.tvDni).text = "DNI ${socio.dni}"
            view.findViewById<TextView>(R.id.tvContacto).text = "${socio.email} · ${socio.telefono}"

            val tvEstado = view.findViewById<TextView>(R.id.tvEstado)

            when {
                socio.estado == "bloqueado" -> {
                    tvEstado.text = "Bloqueado"
                    tvEstado.setTextColor(getColor(R.color.error))
                }
                socio.cuotaPendiente -> {
                    tvEstado.text = "Cuota pendiente"
                    tvEstado.setTextColor(getColor(R.color.warning))
                }
                else -> {
                    tvEstado.text = "Al día"
                    tvEstado.setTextColor(getColor(R.color.success))
                }
            }

            view.setOnClickListener { showDetailDialog(socio) }

            container.addView(view)
        }
               

        findViewById<android.widget.ScrollView>(R.id.scrollContainer).visibility = if (result.isEmpty()) View.GONE else View.VISIBLE
        findViewById<TextView>(R.id.tvEmpty).visibility = if (result.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun setupFiltros() {
        findViewById<Button>(R.id.btnSocios).setOnClickListener {
            filtroActual = 0
            actualizarBotonesFiltro()
            loadUsuarios()
        }

        findViewById<Button>(R.id.btnNoSocios).setOnClickListener {
            filtroActual = 1
            actualizarBotonesFiltro()
            loadUsuarios()
        }

        findViewById<Button>(R.id.btnBloqueados).setOnClickListener {
            filtroActual = 2
            actualizarBotonesFiltro()
            loadUsuarios()
        }

        actualizarBotonesFiltro()
    }

    private fun actualizarBotonesFiltro() {
        val btnSocios = findViewById<Button>(R.id.btnSocios)
        val btnNoSocios = findViewById<Button>(R.id.btnNoSocios)
        val btnBloqueados = findViewById<Button>(R.id.btnBloqueados)
        val primaryColor = getColor(R.color.primary)
        val white = getColor(R.color.text_on_primary)

        val buttons = listOf(btnSocios to 0, btnNoSocios to 1, btnBloqueados to 2)

        buttons.forEach { (btn, idx) ->
            btn.backgroundTintList = null
            btn.setBackgroundColor(if (filtroActual == idx) primaryColor else android.graphics.Color.TRANSPARENT)
            btn.setTextColor(if (filtroActual == idx) white else primaryColor)
        }
    }

    private fun setupBuscador() {
        val etBuscar = findViewById<EditText>(R.id.etBuscar)
        etBuscar.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                textoBusqueda = s?.toString() ?: ""
                loadUsuarios()
            }
            override fun afterTextChanged(s: android.text.Editable?) {}
        })
    }

    private fun showDetailDialog(socio: Socio) {
        android.app.AlertDialog.Builder(this)
            .setTitle(socio.nombre)
            .setMessage("DNI: ${socio.dni}\nEmail: ${socio.email}\nTeléfono: ${socio.telefono}\nEstado: ${socio.estado}")
            .setPositiveButton("Cerrar", null)
            .show()
    }
}
