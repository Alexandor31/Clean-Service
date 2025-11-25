package com.epn.alexander.cleanservice

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresPermission
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.gms.location.*
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import android.widget.*

class Principal : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap
    private lateinit var fusedLocation: FusedLocationProviderClient
    private lateinit var locationRequest: LocationRequest
    private lateinit var locationCallback: LocationCallback

    private var firstUpdate = true

    // Launcher de permisos
    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) iniciarMapa()
            else Toast.makeText(this, "Permiso de ubicación denegado", Toast.LENGTH_SHORT).show()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_principal)

        val btnBuscar=findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.btnBuscar)
        val btnSalir=findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.btnSalir)
        val navInicio=findViewById<ImageView>(R.id.navInicio)
        val navSeguimiento=findViewById<ImageView>(R.id.navSeguimiento)
        val navPerfil=findViewById<ImageView>(R.id.navPerfil)

        btnBuscar.setOnClickListener {
            val intent = Intent(this, Buscar::class.java)
            startActivity(intent)
            finish()
        }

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

        fusedLocation = LocationServices.getFusedLocationProviderClient(this)

        crearLocationRequest()
        crearLocationCallback()

        verificarPermisos()
    }

    private fun verificarPermisos() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            iniciarMapa()
        } else {
            requestPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    private fun iniciarMapa() {
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) return

        mMap.isMyLocationEnabled = true

        iniciarActualizaciones()
    }

    /** ==============================
     *      CONFIGURAR LOCATION
     * ============================== */

    private fun crearLocationRequest() {
        locationRequest = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY, 2000  // cada 2s
        ).setMinUpdateDistanceMeters(1f)          // cada 1 metro
            .build()
    }

    private fun crearLocationCallback() {
        locationCallback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                val location = result.lastLocation ?: return

                val pos = LatLng(location.latitude, location.longitude)

                // Centramos la primera vez
                if (firstUpdate) {
                    mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 17f))
                    firstUpdate = false
                } else {
                    // Si no es la primera, solo sigue el movimiento
                    mMap.animateCamera(CameraUpdateFactory.newLatLng(pos))
                }
            }
        }
    }

    @RequiresPermission(Manifest.permission.ACCESS_FINE_LOCATION)
    private fun iniciarActualizaciones() {
        fusedLocation.requestLocationUpdates(
            locationRequest,
            locationCallback,
            mainLooper
        )
    }

    override fun onPause() {
        super.onPause()
        fusedLocation.removeLocationUpdates(locationCallback)
    }

    override fun onResume() {
        super.onResume()
        if (::mMap.isInitialized &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED
        ) {
            iniciarActualizaciones()
        }
    }
}
