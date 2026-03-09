package com.netflix.trabajofct

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.netflix.trabajofct.databinding.ItemNotificacionBinding

class AdaptadorNotificaciones(
    private val lista: List<Notificacion>
) : RecyclerView.Adapter<AdaptadorNotificaciones.ViewHolder>() {

    inner class ViewHolder(val b: ItemNotificacionBinding) :
        RecyclerView.ViewHolder(b.root) {
        fun bind(n: Notificacion) {
            b.tvTitulo.text = n.titulo
            b.tvMensaje.text = n.mensaje
            // Tono de fondo distinto si ya leído
            b.root.setCardBackgroundColor(
                if (n.leido) Color.parseColor("#E0E0E0") else Color.WHITE
            )
            b.root.setOnClickListener {
                n.leido = true
                notifyItemChanged(adapterPosition)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(
            ItemNotificacionBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(lista[position])

    override fun getItemCount(): Int = lista.size
}
