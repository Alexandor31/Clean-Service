package com.epn.alexander.cleanservice

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PerfilEmpleado : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_perfil_empleado)

        val navInicio=findViewById<ImageView>(R.id.navInicio)
        val navSeguimiento=findViewById<ImageView>(R.id.navSeguimiento)
        val navPerfil=findViewById<ImageView>(R.id.navPerfil)
        val btnReserva=findViewById<Button>(R.id.btnReservar)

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

        navSeguimiento.setOnClickListener {
            val intent = Intent(this, Seguimiento::class.java)
            startActivity(intent)
            finish()
        }

        btnReserva.setOnClickListener {
            val intent = Intent(this, Reserva::class.java)
            startActivity(intent)
            finish()
        }
    }
}