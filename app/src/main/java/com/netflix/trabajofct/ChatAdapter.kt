package com.netflix.trabajofct

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChatAdapter(
    private val items: List<ChatMessage>
) : RecyclerView.Adapter<ChatAdapter.MessageVH>() {

    inner class MessageVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tv = itemView.findViewById<TextView>(R.id.tvMessage)

        fun bind(msg: ChatMessage) {
            tv.text = msg.text
            val params = tv.layoutParams as ViewGroup.MarginLayoutParams

            if (msg.isUser) {
                params.marginStart = 100
                params.marginEnd = 16
                tv.background = itemView.context.getDrawable(R.drawable.bubble_user)
            } else {
                params.marginStart = 16
                params.marginEnd = 100
                tv.background = itemView.context.getDrawable(R.drawable.bubble_other)
            }
            tv.layoutParams = params

            // Animación al entrar
            val anim = if (msg.isUser) {
                AnimationUtils.loadAnimation(itemView.context, R.anim.slide_in_right)
            } else {
                AnimationUtils.loadAnimation(itemView.context, R.anim.slide_in_left)
            }
            itemView.startAnimation(anim)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.chat_message, parent, false)
        return MessageVH(view)
    }

    override fun onBindViewHolder(holder: MessageVH, position: Int) =
        holder.bind(items[position])

    override fun getItemCount(): Int = items.size
}
