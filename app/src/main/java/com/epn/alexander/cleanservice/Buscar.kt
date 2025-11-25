package com.epn.alexander.cleanservice

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*
import android.content.Intent

class Buscar : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_buscar)

        val navInicio=findViewById<ImageView>(R.id.navInicio)
        val navSeguimiento=findViewById<ImageView>(R.id.navSeguimiento)
        val navPerfil=findViewById<ImageView>(R.id.navPerfil)
        val btnBuscarServicio=findViewById<Button>(R.id.btnBuscarServicio)

        navInicio.setOnClickListener {
            val intent = Intent(this, Principal::class.java)
            startActivity(intent)
            finish()
        }

        navPerfil.setOnClickListener {
            val intent = Intent(this, Perfil::class.java)
            startActivity(intent)
            finish()
        }

        btnBuscarServicio.setOnClickListener {
            val intent = Intent(this, Resultados::class.java)
            startActivity(intent)
            finish()
        }

        navSeguimiento.setOnClickListener {
            val intent = Intent(this, Seguimiento::class.java)
            startActivity(intent)
            finish()
        }
    }
}