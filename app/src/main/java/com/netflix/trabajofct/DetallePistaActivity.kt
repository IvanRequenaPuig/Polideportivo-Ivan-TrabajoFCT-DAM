package com.netflix.trabajofct

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class DetallePistaActivity : AppCompatActivity() {

    private lateinit var imagenPista: ImageView
    private lateinit var nombrePista: TextView
    private lateinit var descripcionPista: TextView
    private lateinit var precioCaliente: TextView
    private lateinit var precioFrio: TextView
    private lateinit var leyenda: TextView
    private lateinit var btnVolver: Button

    private lateinit var nombre: String
    private lateinit var descripcion: String
    private var imagenResId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.actividad_detalle_pista)

        imagenPista = findViewById(R.id.imagenPista)
        nombrePista = findViewById(R.id.nombrePista)
        descripcionPista = findViewById(R.id.descripcionPista)
        precioCaliente = findViewById(R.id.precioCaliente)
        precioFrio = findViewById(R.id.precioFrio)
        leyenda = findViewById(R.id.leyenda)
        btnVolver = findViewById(R.id.btnVolver)

        // Obtener datos del intent
        nombre = intent.getStringExtra("nombre") ?: "Sin nombre"
        descripcion = intent.getStringExtra("descripcion") ?: "Sin descripción"
        imagenResId = intent.getIntExtra("imagen", 0)

        // Mostrar datos en pantalla
        nombrePista.text = nombre
        descripcionPista.text = descripcion
        imagenPista.setImageResource(imagenResId)

        // Mostrar precios de ejemplo
        precioCaliente.text = "Precio hora caliente: 20€"
        precioFrio.text = "Precio hora fría: 10€"
        leyenda.text = "Consulta las tarifas o promociones vigentes según el horario"

        btnVolver.setOnClickListener {
            finish()
        }
    }
}
