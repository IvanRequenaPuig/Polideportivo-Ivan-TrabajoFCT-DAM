package com.netflix.trabajofct

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorPista(
    private val pistas: List<Pista>,
    private val onItemClick: (Pista) -> Unit
) : RecyclerView.Adapter<AdaptadorPista.PistaViewHolder>() {

    inner class PistaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivImagen: ImageView = itemView.findViewById(R.id.ivImagenPista)
        val tvNombre: TextView = itemView.findViewById(R.id.tvNombrePista)
        val tvTipo: TextView = itemView.findViewById(R.id.tvTipoPista)
        val tvPrecio: TextView = itemView.findViewById(R.id.tvPrecioPista)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PistaViewHolder {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_pista, parent, false)
        return PistaViewHolder(vista)
    }

    override fun onBindViewHolder(holder: PistaViewHolder, position: Int) {
        val pista = pistas[position]
        holder.ivImagen.setImageResource(pista.imagenResId)
        holder.tvNombre.text = pista.nombre
        holder.tvTipo.text = pista.tipo
        holder.tvPrecio.text = "Precio: ${pista.precio}€"

        holder.itemView.setOnClickListener {
            onItemClick(pista)
        }
    }

    override fun getItemCount(): Int = pistas.size
}
