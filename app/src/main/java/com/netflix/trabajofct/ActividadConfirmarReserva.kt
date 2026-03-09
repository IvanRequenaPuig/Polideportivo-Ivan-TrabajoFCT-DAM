package com.netflix.trabajofct

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.netflix.trabajofct.databinding.ActivityConfirmarReservaBinding

class ActividadConfirmarReserva : AppCompatActivity() {
    private lateinit var binding: ActivityConfirmarReservaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConfirmarReservaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val pista      = intent.getSerializableExtra("pista") as? Pista
        val fecha      = intent.getStringExtra("fecha") ?: ""
        val horaInicio = intent.getIntExtra("horaInicio", 8)
        val horaFin    = intent.getIntExtra("horaFin", 9)

        pista?.let { p ->
            binding.ivImagenPista.setImageResource(p.imagenResId)
            binding.tvNombrePista.text  = p.nombre
            binding.tvTipoPista.text    = "Tipo: ${p.tipo}"
            binding.tvPrecioHora.text   = "Precio/hora: %.2f €".format(p.precio)

            val totalHoras  = horaFin - horaInicio
            val precioTotal = p.precio * totalHoras
            binding.tvHorario.text    = "Fecha: $fecha\nHora: $horaInicio:00 - $horaFin:00"
            binding.tvPrecioTotal.text = "Total: %.2f €".format(precioTotal)
        }

        binding.btnFinalizarReserva.setOnClickListener {
            pista?.let { p ->
                // OJO: aquí usamos el email guardado en SharedPreferences (como tenías)
                val userId = getSharedPreferences("UsuarioPrefs", MODE_PRIVATE)
                    .getString("email", "") ?: ""
                val reservaAGuardar = Reserva(
                    id          = System.currentTimeMillis().toString(),
                    userId      = userId,
                    pistaId     = p.id,
                    fecha       = fecha,
                    hora        = "${horaInicio}:00 - ${horaFin}:00",
                    totalPagado = p.precio * (horaFin - horaInicio),
                    tipoPista   = p.tipo
                )
                guardarReserva(reservaAGuardar)
            }

            Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(this)
            }
            finish()
        }
    }

    private fun guardarReserva(reserva: Reserva) {
        val prefsName = "mis_reservas_${reserva.userId}"
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)
        val gson  = Gson()
        val json  = prefs.getString("lista", "[]")
        val type  = object : TypeToken<MutableList<Reserva>>() {}.type
        val lista = gson.fromJson<MutableList<Reserva>>(json, type) ?: mutableListOf()
        lista.add(reserva)
        prefs.edit().putString("lista", gson.toJson(lista)).apply()
    }
}
