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
import org.json.JSONArray

class ProfileFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var logoutButton: Button
    private lateinit var totalText: TextView
    private lateinit var adapter: PurchasedAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        recyclerView = view.findViewById(R.id.recyclerPurchased)
        logoutButton = view.findViewById(R.id.btnLogout)
        totalText = view.findViewById(R.id.tvTotalPurchased)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        updatePurchasedList()

        logoutButton.setOnClickListener {
            val ctx = requireContext()
            // Чистим корзину и профайл
            CartStorage.clear(ctx)
            ProfileStorage.clearPurchased(ctx)
            updatePurchasedList()
        }

        return view
    }

    private fun updatePurchasedList() {
        val items = getPurchasedItems(requireContext()).toMutableList()
        adapter = PurchasedAdapter(items)
        recyclerView.adapter = adapter

        totalText.text = "Всего куплено билетов: ${items.size}"
    }

    // ===== Вспомогательные функции =====
    private fun getPurchasedItems(ctx: android.content.Context): List<Tournament> {
        val arr: JSONArray = ProfileStorage.getPurchasedItems(ctx)
        val list = mutableListOf<Tournament>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            val price = when (val p = obj.get("price")) {
                is Int -> p.toDouble()
                is Double -> p
                else -> 0.0
            }

            list.add(
                Tournament(
                    sport = obj.getString("sport"),
                    date = obj.getString("date"),
                    match = obj.getString("match"), // ✅ исправлено
                    price = price
                )
            )
        }
        return list
    }
}
