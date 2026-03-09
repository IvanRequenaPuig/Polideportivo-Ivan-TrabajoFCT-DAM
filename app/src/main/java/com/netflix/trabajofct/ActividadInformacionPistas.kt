package com.netflix.trabajofct

import android.content.Intent
import android.os.Bundle
import com.google.android.material.card.MaterialCardView
import androidx.appcompat.app.AppCompatActivity


class ActividadInformacionPistas : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_actividad_informacion_pistas)

        // Referencias a los CardView
        val pistaPadel       = findViewById<MaterialCardView>(R.id.pista_padel)
        val pistaTenis       = findViewById<MaterialCardView>(R.id.pista_tenis)
        val pistaFutbolSala  = findViewById<MaterialCardView>(R.id.pista_futbol_sala)
        val pistaCesped      = findViewById<MaterialCardView>(R.id.pista_cesped)
        val pistaBeisbol     = findViewById<MaterialCardView>(R.id.pista_beisbol)
        val pistaBaloncesto  = findViewById<MaterialCardView>(R.id.pista_baloncesto)
        val pistaPatinaje    = findViewById<MaterialCardView>(R.id.pista_patinaje)
        val pistaNatacion    = findViewById<MaterialCardView>(R.id.pista_natacion)

        fun lanzarDetalle(nombre: String, descripcion: String, imagenRes: Int) {
            val intent = Intent(this, DetallePistaActivity::class.java)
            intent.putExtra("nombre", nombre)
            intent.putExtra("descripcion", descripcion)
            intent.putExtra("imagen", imagenRes)
            startActivity(intent)
        }

        pistaPadel.setOnClickListener {
            lanzarDetalle(
                "Pista de Pádel",
                "Pista de pádel profesional con césped artificial, focos LED y cerramiento perimetral.",
                R.drawable.padel
            )
        }

        pistaTenis.setOnClickListener {
            lanzarDetalle(
                "Pista de Tenis",
                "Pista de tenis con superficie de resina, ideal para entrenamientos y torneos.",
                R.drawable.tenis
            )
        }

        pistaFutbolSala.setOnClickListener {
            lanzarDetalle(
                "Campo de Fútbol Sala",
                "Campo de fútbol sala techado, con porterías y marcaje oficial.",
                R.drawable.futbolsala
            )
        }

        pistaCesped.setOnClickListener {
            lanzarDetalle(
                "Campo de Fútbol Césped",
                "Campo de fútbol con césped natural, porterías reglamentarias y marcaje oficial.",
                R.drawable.cesped
            )
        }

        pistaBeisbol.setOnClickListener {
            lanzarDetalle(
                "Campo de Béisbol",
                "Campo de béisbol al aire libre, con bases oficiales y gradas para espectadores.",
                R.drawable.beisbol
            )
        }

        pistaBaloncesto.setOnClickListener {
            lanzarDetalle(
                "Cancha de Baloncesto",
                "Cancha de baloncesto con tableros acrílicos y suelo de parquet deportivo.",
                R.drawable.baloncesto
            )
        }

        pistaPatinaje.setOnClickListener {
            lanzarDetalle(
                "Pista de Patinaje",
                "Pista de patinaje sobre hielo cubierta con iluminación y sistema de climatización.",
                R.drawable.patinaje
            )
        }

        pistaNatacion.setOnClickListener {
            lanzarDetalle(
                "Piscina Olímpica",
                "Piscina olímpica climatizada, con carriles para entrenamiento y competiciones.",
                R.drawable.piscina
            )
        }
    }
}
