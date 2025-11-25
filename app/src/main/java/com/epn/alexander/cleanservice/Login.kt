package com.epn.alexander.cleanservice

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*
import android.content.Intent

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val btnIngreso= findViewById< Button>(R.id.btnLogin)
        val btnGoogle= findViewById<Button>(R.id.btnGoogle)
        val txtRegistro= findViewById<TextView>(R.id.txtRegister)

        btnIngreso.setOnClickListener {
            val intent = Intent(this, Principal::class.java)
            startActivity(intent)
            finish()
        }

        txtRegistro.setOnClickListener {
            val intent = Intent(this, Registro::class.java)
            startActivity(intent)
            finish()
        }

        btnGoogle.setOnClickListener {  }
    }
}