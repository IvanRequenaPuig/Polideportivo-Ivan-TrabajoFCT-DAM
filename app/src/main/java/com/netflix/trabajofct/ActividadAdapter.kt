package com.netflix.trabajofct

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.netflix.trabajofct.databinding.ItemActividadBinding

class ActividadAdapter(
    private val lista: List<Actividad>,
    private val muestraEstrella: Boolean,
    private val onFavClick: (Actividad) -> Unit
) : RecyclerView.Adapter<ActividadAdapter.VH>() {

    inner class VH(val b: ItemActividadBinding) : RecyclerView.ViewHolder(b.root) {
        init {
            b.ivEstrella.setOnClickListener {
                val actividad = lista[adapterPosition]
                actividad.favorito = !actividad.favorito
                notifyItemChanged(adapterPosition)
                onFavClick(actividad)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemActividadBinding.inflate(
            LayoutInflater.from(parent.context),
            parent, false
        )
        // ocultar o mostrar la estrella
        b.ivEstrella.visibility = if (muestraEstrella) ViewGroup.VISIBLE else ViewGroup.GONE
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val act = lista[position]
        with(holder.b) {
            tvHora.text = act.hora
            tvSala.text = act.sala
            tvSala.setBackgroundColor(act.colorSala)
            tvNombre.text = act.nombre
            if (muestraEstrella) {
                ivEstrella.setImageResource(
                    if (act.favorito) R.drawable.estrella else R.drawable.estrellaseleccionada
                )
            }
        }
    }

    override fun getItemCount() = lista.size
}
