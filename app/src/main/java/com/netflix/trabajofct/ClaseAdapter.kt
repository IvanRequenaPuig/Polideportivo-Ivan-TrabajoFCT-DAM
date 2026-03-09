package com.netflix.trabajofct

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.netflix.trabajofct.databinding.ItemClaseBinding

class ClaseAdapter(
    private val items: List<Clase>,
    private val onClick: (Clase) -> Unit
) : RecyclerView.Adapter<ClaseAdapter.VH>() {

    inner class VH(val b: ItemClaseBinding) : RecyclerView.ViewHolder(b.root) {
        init {
            b.btnAccion.setOnClickListener {
                onClick(items[adapterPosition])
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemClaseBinding.inflate(
            LayoutInflater.from(parent.context),
            parent, false
        )
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val c = items[position]
        holder.b.tvHora.text = c.hora
        holder.b.tvNombre.text = c.nombre
        holder.b.btnAccion.text = "Ver"
    }

    override fun getItemCount() = items.size
}
