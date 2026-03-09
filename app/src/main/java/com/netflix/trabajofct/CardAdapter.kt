package com.netflix.trabajofct

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CardAdapter(
    private val cardList: List<BankCard>,
    private val context: Context
) : RecyclerView.Adapter<CardAdapter.CardViewHolder>() {

    class CardViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvCardNumber: TextView = view.findViewById(R.id.tvCardNumber)
        val tvBalance: TextView = view.findViewById(R.id.tvBalance)
        val tvDni: TextView = view.findViewById(R.id.tvDni)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_card, parent, false)
        return CardViewHolder(view)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        val card = cardList[position]
        holder.tvCardNumber.text = card.number
        holder.tvBalance.text = "${card.balance} €"
        holder.tvDni.text = card.dni
    }

    override fun getItemCount(): Int = cardList.size
}