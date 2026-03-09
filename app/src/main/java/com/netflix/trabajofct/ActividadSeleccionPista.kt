package com.netflix.trabajofct

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.netflix.trabajofct.databinding.ActivitySeleccionPistaBinding

class ActividadSeleccionPista : AppCompatActivity() {
    private lateinit var binding: ActivitySeleccionPistaBinding

    private val pistas = listOf(
        Pista("p1", "Pista de Pádel",    "Padel",        15.0, true, R.drawable.padel),
        Pista("p2", "Pista de Patinaje", "Patinaje",    17.0, true, R.drawable.patinaje),
        Pista("p3", "Piscina de Natación","Natación",    20.0, true, R.drawable.piscina),
        Pista("p4", "Fútbol Sala",       "Fútbol Sala", 18.0, true, R.drawable.futbolsala),
        Pista("p5", "Fútbol Césped",     "Fútbol Césped",22.0,true, R.drawable.cesped),
        Pista("p6", "Pista de Tenis",    "Tenis",       14.5, true, R.drawable.tenis),
        Pista("p7", "Campo de Béisbol",  "Béisbol",     19.0, true, R.drawable.beisbol),
        Pista("p8", "Pista de Baloncesto","Baloncesto", 16.0, true, R.drawable.baloncesto)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySeleccionPistaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvPistas.layoutManager = LinearLayoutManager(this)
        binding.rvPistas.adapter = AdaptadorPista(pistas) { pista ->
            startActivity(
                Intent(this, ActividadSeleccionHora::class.java)
                    .putExtra("pista", pista)
            )
        }
    }
}
