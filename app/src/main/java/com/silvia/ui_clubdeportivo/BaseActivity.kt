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

    }
}

