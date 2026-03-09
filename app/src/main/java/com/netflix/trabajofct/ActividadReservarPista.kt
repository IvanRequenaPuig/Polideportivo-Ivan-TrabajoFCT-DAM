package com.netflix.trabajofct

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.netflix.trabajofct.databinding.ActivityReservarPistaBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class ActividadReservarPista : AppCompatActivity() {
    private lateinit var binding: ActivityReservarPistaBinding

    private val pistas = listOf(
        Pista("p1", "Pista de Pádel", "Padel", 15.0, true, R.drawable.padel),
        Pista("p2", "Pista de Patinaje", "Patinaje", 17.0, true, R.drawable.patinaje),
        Pista("p3", "Piscina para Natación", "Natacion", 20.0, true, R.drawable.piscina),
        Pista("p4", "Campo de Fútbol Sala", "Futbol Sala", 18.0, true, R.drawable.futbolsala),
        Pista("p5", "Campo de Fútbol Césped", "Futbol Cesped", 22.0, true, R.drawable.cesped),
        Pista("p6", "Pista de Tenis", "Tenis", 14.5, true, R.drawable.tenis),
        Pista("p7", "Campo de Béisbol", "Beisbol", 19.0, true, R.drawable.beisbol),
        Pista("p8", "Pista de Baloncesto", "Baloncesto", 16.0, true, R.drawable.baloncesto)
    )

    private var pistaSeleccionada: Pista? = null
    private var horaInicio = 8
    private var horaFin = 9
    private var fechaSeleccionada = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReservarPistaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarPaso1()
        configurarPaso2()
        configurarPaso3()
        actualizarProgreso(1)
    }

    private fun configurarPaso1() {
        binding.rvPistas.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvPistas.adapter = AdaptadorPista(pistas) { pista ->
            pistaSeleccionada = pista
            binding.step1.visibility = View.GONE
            binding.step2.visibility = View.VISIBLE
            actualizarProgreso(2)
        }
    }

    private fun configurarPaso2() {
        val horas = (8..24).map { "$it:00" }
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, horas)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerInicio.adapter = adapter
        binding.spinnerFin.adapter = adapter

        // Date Picker
        binding.btnSeleccionarFecha.setOnClickListener {
            val calendario = Calendar.getInstance()
            val dialog = DatePickerDialog(this,
                { _, year, month, dayOfMonth ->
                    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    calendario.set(year, month, dayOfMonth)
                    fechaSeleccionada = sdf.format(calendario.time)
                    binding.tvFechaSeleccionada.text = "Fecha: $fechaSeleccionada"
                },
                calendario.get(Calendar.YEAR),
                calendario.get(Calendar.MONTH),
                calendario.get(Calendar.DAY_OF_MONTH)
            )
            dialog.show()
        }

        binding.btnPaso3.setOnClickListener {
            val selectedInicio = binding.spinnerInicio.selectedItemPosition + 8
            val selectedFin = binding.spinnerFin.selectedItemPosition + 8

            if (selectedFin <= selectedInicio) {
                Toast.makeText(this, "La hora de fin debe ser mayor que la de inicio", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (fechaSeleccionada.isEmpty()) {
                Toast.makeText(this, "Selecciona una fecha", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            horaInicio = selectedInicio
            horaFin = selectedFin

            mostrarResumen()

            binding.step2.visibility = View.GONE
            binding.step3.visibility = View.VISIBLE
            actualizarProgreso(3)
        }
    }

    private fun configurarPaso3() {
        binding.btnConfirmar.setOnClickListener {
            val pista = pistaSeleccionada ?: return@setOnClickListener
            val intent = Intent(this, ActividadConfirmarReserva::class.java).apply {
                putExtra("pista", pista)
                putExtra("horaInicio", horaInicio)
                putExtra("horaFin", horaFin)
                putExtra("fecha", fechaSeleccionada)
            }
            startActivity(intent)
        }
    }

    private fun mostrarResumen() {
        val pista = pistaSeleccionada ?: return
        val totalHoras = horaFin - horaInicio
        val precioTotal = pista.precio * totalHoras

        binding.ivImagenPista.setImageResource(pista.imagenResId)

        val resumen = """
            ${pista.nombre}
            Tipo: ${pista.tipo}
            Precio: ${pista.precio} €/hora
            Fecha: $fechaSeleccionada
            Horario: $horaInicio:00 - $horaFin:00
            Total: %.2f €
        """.trimIndent().format(precioTotal)

        binding.tvResumen.text = resumen
    }

    private fun actualizarProgreso(paso: Int) {
        binding.step1Label.alpha = if (paso >= 1) 1f else 0.5f
        binding.step2Label.alpha = if (paso >= 2) 1f else 0.5f
        binding.step3Label.alpha = if (paso >= 3) 1f else 0.5f
    }
}
