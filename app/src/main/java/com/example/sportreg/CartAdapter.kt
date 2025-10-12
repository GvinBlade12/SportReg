package com.example.sportreg

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val items: MutableList<Tournament>,
    private val onRemoveClick: (Tournament) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val sportText: TextView = view.findViewById(R.id.tvCartSport)
        val dateText: TextView = view.findViewById(R.id.tvCartDate)
        val participantsText: TextView = view.findViewById(R.id.tvCartParticipants)
        val priceText: TextView = view.findViewById(R.id.tvCartPrice)
        val removeButton: Button = view.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]
        holder.sportText.text = item.sport
        holder.dateText.text = item.date
        holder.participantsText.text = item.match
        holder.priceText.text = "Цена: ${"%.2f".format(item.price)} ₽"

        holder.removeButton.setOnClickListener {
            onRemoveClick(item)
        }
    }

    override fun getItemCount() = items.size
}
