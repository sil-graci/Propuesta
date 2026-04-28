package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

open class BaseActivity : AppCompatActivity() {

    enum class NavItem { HOME, REGISTER, ACTIVIDADES, COBROS }

    protected fun setupBottomNavigation(activeItem: NavItem) {
        val bottomNav = findViewById<View>(R.id.bottomNavigation)

        // Click listeners
        bottomNav?.findViewById<View>(R.id.navHome)?.setOnClickListener {
            if (activeItem != NavItem.HOME) startActivity(Intent(this, HomeActivity::class.java))
        }
        bottomNav?.findViewById<View>(R.id.navRegistro)?.setOnClickListener {
            if (activeItem != NavItem.REGISTER) startActivity(Intent(this, Registro::class.java))
        }
        bottomNav?.findViewById<View>(R.id.navActividades)?.setOnClickListener {
            if (activeItem != NavItem.ACTIVIDADES) startActivity(Intent(this, Actividades::class.java))
        }
        bottomNav?.findViewById<View>(R.id.navCobros)?.setOnClickListener {
            if (activeItem != NavItem.COBROS) startActivity(Intent(this, Cobrar::class.java))
        }

        // Highlight active item
        setNavItemActive(R.id.navHome,        R.drawable.home,       R.string.nav_home,        activeItem == NavItem.HOME)
        setNavItemActive(R.id.navRegistro,       R.drawable.ic_group,   R.string.nav_socios,      activeItem == NavItem.REGISTER)
        setNavItemActive(R.id.navActividades, R.drawable.activities, R.string.nav_actividades, activeItem == NavItem.ACTIVIDADES)
        setNavItemActive(R.id.navCobros,      R.drawable.cobrar,     R.string.nav_cobros,      activeItem == NavItem.COBROS)
    }

    private fun setNavItemActive(containerId: Int, iconRes: Int, labelRes: Int, isActive: Boolean) {
        val bottomNav = findViewById<View>(R.id.bottomNavigation) ?: return
        val container = bottomNav.findViewById<View>(containerId) ?: return
        val color = if (isActive) ContextCompat.getColor(this, R.color.primary)
                    else ContextCompat.getColor(this, R.color.text_secondary)

        container.findViewById<ImageView>(R.id.navIcon)?.apply {
            setImageResource(iconRes)
            setColorFilter(color)
        }
        container.findViewById<TextView>(R.id.navLabel)?.setTextColor(color)
    }
}
