package com.example.sportreg

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Toast

class TournamentsFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private val tournaments = mutableListOf(
        Tournament("Футбол", "12.11.2025", "Бразилия vs Аргентина", 2500.0),
        Tournament("Теннис", "18.11.2025", "Надаль vs Джокович", 1800.0),
        Tournament("Хоккей", "25.11.2025", "Россия vs Канада", 3000.0),
        Tournament("Бокс", "03.12.2025", "Усик vs Тайсон Фьюри", 4500.0),
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_tournaments, container, false)
        recyclerView = view.findViewById(R.id.recyclerTournaments)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = TournamentAdapter(tournaments) { selected ->
            CartStorage.addItem(requireContext(), selected)
            Toast.makeText(requireContext(), "Добавлено в корзину", Toast.LENGTH_SHORT).show()
        }
        return view
    }
}
