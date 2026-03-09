package com.netflix.trabajofct

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.netflix.trabajofct.databinding.ActivityActividadMisPistasBinding

class ActividadMisPistas : AppCompatActivity() {
    private lateinit var binding: ActivityActividadMisPistasBinding
    private lateinit var adapter: AdaptadorReserva
    private lateinit var reservas: MutableList<Reserva>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityActividadMisPistasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Aquí recuperamos el email de la misma forma que en ActividadConfirmarReserva
        val userId = getSharedPreferences("UsuarioPrefs", MODE_PRIVATE)
            .getString("email", "") ?: ""

        val prefs = getSharedPreferences("mis_reservas_$userId", MODE_PRIVATE)
        val json = prefs.getString("lista", "[]")
        val type = object : TypeToken<MutableList<Reserva>>() {}.type
        reservas = Gson().fromJson<MutableList<Reserva>>(json, type) ?: mutableListOf()

        adapter = AdaptadorReserva(
            reservas,
            onClick = { /* opcional: ver detalles */ },
            onCancelarClick = { r ->
                val idx = reservas.indexOf(r)
                if (idx != -1) {
                    reservas.removeAt(idx)
                    adapter.eliminarReserva(r)
                }
                prefs.edit().putString("lista", Gson().toJson(reservas)).apply()
            }
        )

        binding.recyclerViewMisPistas.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewMisPistas.adapter = adapter
    }
}
