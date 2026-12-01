package com.example.actividadesintenciones

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar


class MainActivity : AppCompatActivity() {

    private lateinit var etMensaje: EditText
    private lateinit var etNombreCondiciones: EditText
    private lateinit var tvResultadoCondiciones: TextView

    //  CondicionesActivity
    private val launcherCondiciones = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val resText = result.data?.getStringExtra("respuesta") ?: "Sin respuesta"
        if (result.resultCode == RESULT_OK) {
            tvResultadoCondiciones.text = "Condiciones: $resText (OK)"
        } else if (result.resultCode == RESULT_CANCELED) {
            tvResultadoCondiciones.text = "Condiciones: $resText (Cancelado)"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Configurar Toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Inicializar vistas
        etMensaje = findViewById(R.id.etMensaje)
        etNombreCondiciones = findViewById(R.id.etNombreCondiciones)
        tvResultadoCondiciones = findViewById(R.id.tvResultadoCondiciones)

        // Boton  Segunda Actividad
        findViewById<Button>(R.id.btnSegunda).setOnClickListener {
            lanzarSegunda()
        }

        //  Verificar Condiciones
        findViewById<Button>(R.id.btnCondiciones).setOnClickListener {
            lanzarCondiciones()
        }

        // Boton Acerca De
        findViewById<Button>(R.id.btnAcercaDe).setOnClickListener {
            lanzarAcercaDe()
        }

        // Boton Edicion Lugar
        findViewById<Button>(R.id.btnEdicionLugar).setOnClickListener {
            lanzarEdicionLugar()
        }

        // Boton Vista Lugar
        findViewById<Button>(R.id.btnVistaLugar).setOnClickListener {
            lanzarVistaLugar()
        }

        // Boton Salir
        findViewById<Button>(R.id.btnSalir).setOnClickListener {
            finish()
        }
    }

    // Abrir Segunda Actividad con mensaje
    fun lanzarSegunda(view: View? = null) {
        val intent = Intent(this, SegundaActivitY::class.java)
        intent.putExtra("mensaje", etMensaje.text.toString())
        startActivity(intent)
    }

    // Abrir CondicionesActivity esperando resultado
    fun lanzarCondiciones(view: View? = null) {
        val intent = Intent(this, CondicionesActivity::class.java)
        intent.putExtra("nombre", etNombreCondiciones.text.toString())
        launcherCondiciones.launch(intent)
    }

    // Abrir AcercaDeActivity
    fun lanzarAcercaDe(view: View? = null) {
        val intent = Intent(this, AcercaDeActivity::class.java)
        startActivity(intent)
    }

    // Abrir EdicionLugarActivity
    fun lanzarEdicionLugar(view: View? = null) {
        val intent = Intent(this, EdicionLugarActivity::class.java)
        startActivity(intent)
    }

    // Abrir VistaLugarActivity
    fun lanzarVistaLugar(view: View? = null) {
        val intent = Intent(this, VistaLugarActivity::class.java)
        startActivity(intent)
    }

    // Inflar menu de la barra de acciones
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    // Manejar clics del menu de la barra de acciones
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                Toast.makeText(this, "Configuración seleccionada", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.acercaDe -> {
                lanzarAcercaDe()
                true
            }
            R.id.menu_buscar -> {
                Toast.makeText(this, "Buscar seleccionado", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}