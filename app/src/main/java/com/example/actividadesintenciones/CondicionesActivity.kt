package com.example.actividadesintenciones

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActiv
class CondicionesActivity : AppCompatActivity() {

    private lateinit var mensaje: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.condiciones)

        // Obtener nombre enviado en los extras
        val extras = intent.extras
        val n = extras?.getString("nombre") ?: "Sin nombre"

        mensaje = findViewById(R.id.mensaje)
        mensaje.text = "Hola $n, ¿Aceptas las condiciones?"

        // Configuracion de botones Aceptar y Rechazar
        val aceptar = findViewById<Button>(R.id.aceptar)
        aceptar.setOnClickListener {
            aceptar(null)
        }

        val rechazar = findViewById<Button>(R.id.rechazar)
        rechazar.setOnClickListener {
            rechazar(null)
        }
    }

    // Accion al aceptar
    fun aceptar(view: View? = null) {
        val intent = Intent()
        intent.putExtra("respuesta", "Aceptado")
        setResult(RESULT_OK, intent)
        finish()
    }

    // Accion al rechazar
    fun rechazar(view: View? = null) {
        val intent = Intent()
        intent.putExtra("respuesta", "Rechazado")
        setResult(RESULT_CANCELED, intent)
        finish()
    }
}