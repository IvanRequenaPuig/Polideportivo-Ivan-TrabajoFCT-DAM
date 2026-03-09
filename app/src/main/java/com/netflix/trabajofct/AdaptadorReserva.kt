package com.netflix.trabajofct

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorReserva(
    private val reservas: MutableList<Reserva>,
    private val onClick: (Reserva) -> Unit,
    private val onCancelarClick: (Reserva) -> Unit
) : RecyclerView.Adapter<AdaptadorReserva.ReservaViewHolder>() {

    inner class ReservaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvPistaReserva: TextView = itemView.findViewById(R.id.tvPistaReserva)
        private val tvFechaReserva: TextView = itemView.findViewById(R.id.tvFechaReserva)
        private val tvHoraReserva: TextView = itemView.findViewById(R.id.tvHoraReserva)
        private val imgPista: ImageView = itemView.findViewById(R.id.imgPista)
        private val btnCancelar: Button = itemView.findViewById(R.id.btnCancelar)

        fun bind(reserva: Reserva) {
            // Aquí mostramos la pista
            tvPistaReserva.text = "Pista: ${reserva.pistaId}"

            // Aquí mostramos la FECHA de la reserva
            tvFechaReserva.text = "Fecha: ${reserva.fecha}"

            // Y aquí la HORA
            tvHoraReserva.text = "Hora: ${reserva.hora}"

            // Imagen según tipo
            val imgRes = obtenerImagenSegunTipoPista(reserva.tipoPista)
            imgPista.setImageResource(imgRes)

            itemView.setOnClickListener    { onClick(reserva) }
            btnCancelar.setOnClickListener { onCancelarClick(reserva) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReservaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_reserva, parent, false)
        return ReservaViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReservaViewHolder, position: Int) {
        holder.bind(reservas[position])
    }

    override fun getItemCount(): Int = reservas.size

    /** Elimina la reserva del adaptador y notifica el cambio */
    fun eliminarReserva(reserva: Reserva) {
        val index = reservas.indexOf(reserva)
        if (index != -1) {
            reservas.removeAt(index)
            notifyItemRemoved(index)
        }
    }
}

// Función para obtener imagen según tipo de pista
fun obtenerImagenSegunTipoPista(tipoPista: String): Int {
    return when (tipoPista.lowercase()) {
        "padel"          -> R.drawable.padel
        "patinaje"       -> R.drawable.patinaje
        "natación"       -> R.drawable.piscina
        "fútbol sala"    -> R.drawable.futbolsala
        "fútbol césped"  -> R.drawable.cesped
        "tenis"          -> R.drawable.tenis
        "béisbol"        -> R.drawable.beisbol
        "baloncesto"     -> R.drawable.baloncesto
        else             -> R.drawable.iconodeporte
    }
}
