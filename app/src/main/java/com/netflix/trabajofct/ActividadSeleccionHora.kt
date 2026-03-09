package com.netflix.trabajofct

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.netflix.trabajofct.databinding.ActivitySeleccionHoraBinding
import java.text.SimpleDateFormat
import java.util.*

class ActividadSeleccionHora : AppCompatActivity() {
    private lateinit var binding: ActivitySeleccionHoraBinding
    private lateinit var pista: Pista
    private var fechaSeleccionada: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySeleccionHoraBinding.inflate(layoutInflater)
        setContentView(binding.root)

        pista = intent.getSerializableExtra("pista") as Pista

        // 1) Botón para seleccionar fecha
        binding.btnSeleccionarFecha.setOnClickListener {
            abrirDatePicker()
        }

        // 2) Spinner de horas
        val horas = (8..22).map { "$it:00" }
        val adapterHora = ArrayAdapter(this, android.R.layout.simple_spinner_item, horas).also {
            it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.spinnerHoraInicio.adapter = adapterHora
        binding.spinnerHoraFin.adapter    = adapterHora

        // 3) Confirmar reserva
        binding.btnConfirmar.setOnClickListener {
            if (fechaSeleccionada.isEmpty()) {
                binding.btnSeleccionarFecha.error = "Debes elegir fecha"
                return@setOnClickListener
            }
            val hi = binding.spinnerHoraInicio.selectedItem.toString().substringBefore(":").toInt()
            val hf = binding.spinnerHoraFin.selectedItem.toString().substringBefore(":").toInt()
            if (hf <= hi) {
                binding.spinnerHoraFin.requestFocus()
                return@setOnClickListener
            }
            Intent(this, ActividadConfirmarReserva::class.java).also { intent ->
                intent.putExtra("pista", pista)
                intent.putExtra("fecha", fechaSeleccionada)
                intent.putExtra("horaInicio", hi)
                intent.putExtra("horaFin", hf)
                startActivity(intent)
            }
        }
    }

    private fun abrirDatePicker() {
        val cal = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, y, m, d ->
                Calendar.getInstance().apply {
                    set(y, m, d)
                    fechaSeleccionada = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(time)
                    binding.tvFechaSeleccionada.text = "Fecha: $fechaSeleccionada"
                }
            },
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH),
            cal.get(Calendar.DAY_OF_MONTH)
        ).show()
    }
}
