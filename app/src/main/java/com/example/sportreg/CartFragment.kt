package com.example.sportreg

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray

class CartFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var totalText: TextView
    private lateinit var payButton: Button
    private lateinit var adapter: CartAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_cart, container, false)

        recyclerView = view.findViewById(R.id.recyclerCart)
        totalText = view.findViewById(R.id.tvTotal)
        payButton = view.findViewById(R.id.btnPay)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        updateCart()

        payButton.setOnClickListener {
            val ctx = requireContext()
            val items = getItemsFromStorage(ctx)

            if (items.isEmpty()) {
                Toast.makeText(ctx, "Корзина пуста!", Toast.LENGTH_SHORT).show()
            } else {
                // Оплата: добавляем в профиль и очищаем корзину
                ProfileStorage.addPurchasedItems(ctx, items)
                CartStorage.clear(ctx)
                updateCart()
                Toast.makeText(ctx, "Оплата прошла успешно!", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }

    private fun updateCart() {
        val ctx = requireContext()
        val items = getItemsFromStorage(ctx).toMutableList()

        adapter = CartAdapter(items) { tournament ->
            val index = items.indexOf(tournament) // Ищем индекс объекта
            if (index != -1) {
                CartStorage.removeItem(ctx, index)
                updateCart()
            }
        }

        recyclerView.adapter = adapter

        // Считаем общую сумму
        val total = items.sumOf { it.price }
        totalText.text = "Итого: ${"%.2f".format(total)} ₽" // безопасно, с копейками
    }

    // ===== Вспомогательные функции =====
    private fun getItemsFromStorage(ctx: android.content.Context): List<Tournament> {
        val arr: JSONArray = CartStorage.getAll(ctx)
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
                    match = obj.getString("match"),
                    price = price
                )
            )
        }
        return list
    }
}
