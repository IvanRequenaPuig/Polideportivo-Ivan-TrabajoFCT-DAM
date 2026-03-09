package com.netflix.trabajofct

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class AdaptadorUsuario(
    private val onItemClick: (Usuario) -> Unit
) : ListAdapter<Usuario, AdaptadorUsuario.UsuarioViewHolder>(UsuarioDiffCallback()) {

    inner class UsuarioViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val foto: ImageView  = itemView.findViewById(R.id.ivFoto)
        private val nombre: TextView = itemView.findViewById(R.id.tvNombre)

        fun bind(usuario: Usuario) {
            nombre.text = "${usuario.nombre} ${usuario.apellidos}"
            Glide.with(itemView.context)
                .load(usuario.profileUrl)
                .circleCrop()
                .placeholder(R.drawable.iconoanadirusuario)
                .into(foto)

            itemView.setOnClickListener { onItemClick(usuario) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UsuarioViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_usuario, parent, false)
        return UsuarioViewHolder(view)
    }

    override fun onBindViewHolder(holder: UsuarioViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

class UsuarioDiffCallback : DiffUtil.ItemCallback<Usuario>() {
    override fun areItemsTheSame(old: Usuario, new: Usuario) = old.id == new.id
    override fun areContentsTheSame(old: Usuario, new: Usuario) = old == new
}
