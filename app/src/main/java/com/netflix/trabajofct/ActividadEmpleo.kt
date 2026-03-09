package com.netflix.trabajofct

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ActividadEmpleo : AppCompatActivity() {

    // Para cerrar la que estuviera abierta
    private var tarjetaAbierta: CardView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_actividad_empleo)

        // Ajuste de insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // Icono de InfoJobs
        findViewById<ImageView>(R.id.ivInfojobs).setOnClickListener {
            packageManager.getLaunchIntentForPackage("net.infojobs.mobile")
                ?.let(::startActivity)
        }

        // Setup de tarjetas, ahora con ID del TextView de título
        setupTarjeta(
            cardId        = R.id.card_socorrista,
            tituloId      = R.id.tvTitulo_socorrista,
            descripcionId = R.id.tvDescripcion_socorrista,
            botonId       = R.id.btnSolicitar_socorrista
        )
        setupTarjeta(
            cardId        = R.id.card_monitor,
            tituloId      = R.id.tvTitulo_monitor,
            descripcionId = R.id.tvDescripcion_monitor,
            botonId       = R.id.btnSolicitar_monitor
        )
        setupTarjeta(
            cardId        = R.id.card_recepcionista,
            tituloId      = R.id.tvTitulo_recepcionista,
            descripcionId = R.id.tvDescripcion_recepcionista,
            botonId       = R.id.btnSolicitar_recepcionista
        )
        setupTarjeta(
            cardId        = R.id.card_entrenador,
            tituloId      = R.id.tvTitulo_entrenador,
            descripcionId = R.id.tvDescripcion_entrenador,
            botonId       = R.id.btnSolicitar_entrenador
        )
    }

    /**
     * @param cardId        ID del CardView
     * @param tituloId      ID del TextView con el nombre del puesto
     * @param descripcionId ID del TextView con la descripción
     * @param botonId       ID del Button “Solicitar trabajo”
     */
    private fun setupTarjeta(
        cardId: Int,
        tituloId: Int,
        descripcionId: Int,
        botonId: Int
    ) {
        val card        = findViewById<CardView>(cardId)
        val tvTitulo    = findViewById<TextView>(tituloId)
        val descripcion = findViewById<TextView>(descripcionId)
        val boton       = findViewById<Button>(botonId)

        // Al clicar la tarjeta: abrimos/cerramos descripción
        card.setOnClickListener {
            tarjetaAbierta?.takeIf { it != card }?.let { cerrarTarjeta(it) }
            if (descripcion.visibility == TextView.GONE) {
                descripcion.visibility = TextView.VISIBLE
                boton.visibility      = Button.VISIBLE
                tarjetaAbierta        = card
            } else {
                cerrarTarjeta(card)
                tarjetaAbierta = null
            }
        }

        // Al pulsar “Solicitar trabajo”: cerramos y lanzamos notificación
        boton.setOnClickListener {
            cerrarTarjeta(card)
            tarjetaAbierta = null

            // Lanzamos ActividadNotificaciones con extras
            val intent = Intent(this, ActividadNotificaciones::class.java).apply {
                putExtra("notif_titulo", "¡Enhorabuena!")
                putExtra(
                    "notif_mensaje",
                    "Has solicitado trabajo de ${tvTitulo.text}."
                )
            }
            startActivity(intent)
        }
    }

    // Oculta descripción y botón de la tarjeta indicada
    private fun cerrarTarjeta(card: CardView) {
        when (card.id) {
            R.id.card_socorrista -> {
                findViewById<TextView>(R.id.tvDescripcion_socorrista).visibility = TextView.GONE
                findViewById<Button>(R.id.btnSolicitar_socorrista).visibility    = Button.GONE
            }
            R.id.card_monitor -> {
                findViewById<TextView>(R.id.tvDescripcion_monitor).visibility = TextView.GONE
                findViewById<Button>(R.id.btnSolicitar_monitor).visibility    = Button.GONE
            }
            R.id.card_recepcionista -> {
                findViewById<TextView>(R.id.tvDescripcion_recepcionista).visibility = TextView.GONE
                findViewById<Button>(R.id.btnSolicitar_recepcionista).visibility    = Button.GONE
            }
            R.id.card_entrenador -> {
                findViewById<TextView>(R.id.tvDescripcion_entrenador).visibility = TextView.GONE
                findViewById<Button>(R.id.btnSolicitar_entrenador).visibility    = Button.GONE
            }
        }
    }
}
