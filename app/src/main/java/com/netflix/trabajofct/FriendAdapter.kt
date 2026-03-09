package com.netflix.trabajofct

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class FriendAdapter(
    private val onChat: (Usuario) -> Unit,
    private val onDelete: (Usuario) -> Unit
) : RecyclerView.Adapter<FriendAdapter.FriendVH>() {

    private val items = mutableListOf<Usuario>()

    inner class FriendVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivPic    = itemView.findViewById<ImageView>(R.id.ivFriendPic)
        private val tvName   = itemView.findViewById<TextView>(R.id.tvFriendName)
        private val btnDel   = itemView.findViewById<ImageButton>(R.id.btnDelete)

        fun bind(user: Usuario) {
            tvName.text = "${user.nombre} ${user.apellidos}"
            Glide.with(ivPic.context)
                .load(user.profileUrl)
                .circleCrop()
                .placeholder(R.drawable.iconoanadirusuario)
                .into(ivPic)

            itemView.setOnClickListener { onChat(user) }
            btnDel.setOnClickListener    { onDelete(user) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FriendVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_friend_with_delete, parent, false)
        return FriendVH(view)
    }

    override fun onBindViewHolder(holder: FriendVH, position: Int) =
        holder.bind(items[position])

    override fun getItemCount(): Int = items.size

    /** Reemplaza la lista completa */
    fun setAll(list: List<Usuario>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }
}
