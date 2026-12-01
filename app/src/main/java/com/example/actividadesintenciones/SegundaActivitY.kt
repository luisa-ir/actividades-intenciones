package com.example.actividadesintenciones

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SegundaActivitY : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda)

        // Recibir extra del Intent
        val mensajeRecibido = intent.getStringExtra("mensaje")
        val mensaje = findViewById<TextView>(R.id.mensaje)
        mensaje.text = mensajeRecibido ?: "No se recibió ningún mensaje"

        // Boton para cerrar
        val btnVolver = findViewById<Button>(R.id.btnVolverSegunda)
        btnVolver.setOnClickListener {
            finish()
        }
    }
}