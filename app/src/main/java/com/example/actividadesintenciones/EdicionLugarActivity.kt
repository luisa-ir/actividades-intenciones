package com.example.actividadesintenciones

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class EdicionLugarActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.edicion_lugar)

        // Boton para guardar y finalizar
        val btnGuardar = findViewById<Button>(R.id.btnGuardarLugar)
        btnGuardar.setOnClickListener {
            finish()
        }
    }
}