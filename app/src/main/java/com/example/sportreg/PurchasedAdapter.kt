package com.example.sportreg

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PurchasedAdapter(
    private val items: List<Tournament>
) : RecyclerView.Adapter<PurchasedAdapter.PurchasedViewHolder>() {

    inner class PurchasedViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val sportText: TextView = view.findViewById(R.id.tvPurchasedSport)
        val dateText: TextView = view.findViewById(R.id.tvPurchasedDate)
        val participantsText: TextView = view.findViewById(R.id.tvPurchasedParticipants)
        val priceText: TextView = view.findViewById(R.id.tvPurchasedPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PurchasedViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_purchased, parent, false)
        return PurchasedViewHolder(view)
    }

    override fun onBindViewHolder(holder: PurchasedViewHolder, position: Int) {
        val item = items[position]
        holder.sportText.text = item.sport
        holder.dateText.text = item.date
        holder.participantsText.text = item.match
        holder.priceText.text = "Цена: ${item.price} ₽"
    }

    override fun getItemCount() = items.size
}
