package com.epn.alexander.cleanservice

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var requestPermissionLauncher: ActivityResultLauncher<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // CREAR EL LANZADOR DE PERMISOS
        requestPermissionLauncher =
            registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
                if (isGranted) {
                    // → SI ACEPTA, ESPERA 2 SEGUNDOS Y PASA A LOGIN
                    Handler(Looper.getMainLooper()).postDelayed({
                        val intent = Intent(this, Login::class.java)
                        startActivity(intent)
                        finish()
                    }, 2000)
                } else {
                    Toast.makeText(this, "Permiso denegado", Toast.LENGTH_SHORT).show()
                }
            }

        // PEDIR PERMISO
        pedirPermiso(Manifest.permission.ACCESS_FINE_LOCATION)
    }

    private fun pedirPermiso(permiso: String) {
        when {
            ContextCompat.checkSelfPermission(this, permiso) == PackageManager.PERMISSION_GRANTED -> {
                // → SI YA LO TENÍA CONCEDIDO, TAMBIÉN ESPERA 2 SEGUNDOS
                Handler(Looper.getMainLooper()).postDelayed({
                    val intent = Intent(this, Login::class.java)
                    startActivity(intent)
                    finish()
                }, 2000)
            }

            else -> {
                // → SI NO LO TIENE, LANZAR EL DIÁLOGO DE PERMISOS
                requestPermissionLauncher.launch(permiso)
            }
        }
    }
}
