package com.netflix.trabajofct

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ActividadNotificaciones : AppCompatActivity() {

    private val todas = mutableListOf<Notificacion>()
    private lateinit var adaptador: AdaptadorNotificaciones
    private lateinit var recycler: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notificaciones)

        // RecyclerView
        recycler = findViewById(R.id.recyclerNotificaciones)
        recycler.layoutManager = LinearLayoutManager(this)
        adaptador = AdaptadorNotificaciones(todas)
        recycler.adapter = adaptador

        // Si vienen desde un Intent nuevas notificaciones…
        intent.extras?.let { b ->
            val t = b.getString("notif_titulo")
            val m = b.getString("notif_mensaje")
            if (!t.isNullOrEmpty() && !m.isNullOrEmpty()) {
                agregarNotificacion(t, m)
            }
        }

        // Filtros
        findViewById<TextView>(R.id.btnRecibidos)
            .setOnClickListener { filtrar { true } }
        findViewById<TextView>(R.id.btnLeidos)
            .setOnClickListener { filtrar { it.leido } }
        findViewById<TextView>(R.id.btnNoLeidos)
            .setOnClickListener { filtrar { !it.leido } }
    }

    private fun filtrar(cond: (Notificacion) -> Boolean) {
        val filtradas = todas.filter(cond)
        adaptador = AdaptadorNotificaciones(filtradas)
        recycler.adapter = adaptador
    }

    /** Inserta una nueva notificación al tope de la lista */
    private fun agregarNotificacion(titulo: String, mensaje: String) {
        val nueva = Notificacion(titulo, mensaje, leido = false)
        todas.add(0, nueva)
        adaptador.notifyItemInserted(0)
        recycler.scrollToPosition(0)
    }
}
