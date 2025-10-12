package com.example.sportreg

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView



// Адаптер для списка турниров
class TournamentAdapter(
    private val tournaments: List<Tournament>,
    private val onAddToCartClick: (Tournament) -> Unit
) : RecyclerView.Adapter<TournamentAdapter.TournamentViewHolder>() {

    inner class TournamentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val sportText: TextView = view.findViewById(R.id.tvSport)
        val dateText: TextView = view.findViewById(R.id.tvDate)
        val participantsText: TextView = view.findViewById(R.id.tvMatch)
        val priceText: TextView = view.findViewById(R.id.tvPrice)
        val addButton: Button = view.findViewById(R.id.btnAddToCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TournamentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tournament, parent, false)
        return TournamentViewHolder(view)
    }

    override fun onBindViewHolder(holder: TournamentViewHolder, position: Int) {
        val tournament = tournaments[position]
        holder.sportText.text = tournament.sport
        holder.dateText.text = tournament.date
        holder.participantsText.text = tournament.match
        holder.priceText.text = "Цена: ${tournament.price} ₽"

        holder.addButton.setOnClickListener {
            onAddToCartClick(tournament)
        }
    }

    override fun getItemCount() = tournaments.size
}