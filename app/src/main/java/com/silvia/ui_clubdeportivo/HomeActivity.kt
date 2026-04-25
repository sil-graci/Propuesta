package com.silvia.ui_clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

//        findViewById<LinearLayout>(R.id.btnHome).setOnClickListener {
//            startActivity(Intent(this, HomeActivity::class.java))
//        }

        findViewById<LinearLayout>(R.id.btnRegistrar).setOnClickListener {
            startActivity(Intent(this, Registro::class.java))
        }

        findViewById<LinearLayout>(R.id.btnActividades).setOnClickListener {
            startActivity(Intent(this, Actividades::class.java))
        }

        findViewById<LinearLayout>(R.id.btnCobrar).setOnClickListener {
            startActivity(Intent(this, Cobrar::class.java))
        }


    }
}