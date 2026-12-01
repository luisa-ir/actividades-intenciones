package com.example.actividadesintenciones

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class VistaLugarActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vista_lugar)

        // Boton para volver
        val btnVolver = findViewById<Button>(R.id.btnVolverVista)
        btnVolver.setOnClickListener {
            finish()
        }
    }
}