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
    private val items = mutableListOf<Tournament>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Только inflate и findViewById
        val view = inflater.inflate(R.layout.fragment_cart, container, false)

        recyclerView = view.findViewById(R.id.recyclerCart)
        totalText = view.findViewById(R.id.tvTotal)
        payButton = view.findViewById(R.id.btnPay)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        try {

            items.addAll(getItemsFromStorage(requireContext()))

            adapter = CartAdapter(items) { tournament ->
                removeItemFromCart(tournament)
            }
            recyclerView.adapter = adapter

            updateTotal()

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(requireContext(), "Ошибка при загрузке корзины: ${e.message}", Toast.LENGTH_LONG).show()
        }

        payButton.setOnClickListener {
            try {
                handlePayment()
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(requireContext(), "Ошибка при оплате: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun removeItemFromCart(tournament: Tournament) {
        try {
            val index = items.indexOf(tournament)
            if (index != -1) {
                items.removeAt(index)
                CartStorage.removeItem(requireContext(), index)
                adapter.notifyItemRemoved(index)
                updateTotal()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(requireContext(), "Ошибка при удалении элемента: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun handlePayment() {
        val ctx = requireContext()
        if (items.isEmpty()) {
            Toast.makeText(ctx, "Корзина пуста!", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            // Добавляем в профиль
            ProfileStorage.addPurchasedItems(ctx, items)

            // Очищаем корзину
            CartStorage.clear(ctx)
            items.clear()
            adapter.notifyDataSetChanged()

            // Обновляем сумму
            updateTotal()

            Toast.makeText(ctx, "Оплата прошла успешно!", Toast.LENGTH_SHORT).show()

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(ctx, "Ошибка при оплате: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun updateTotal() {
        try {
            val total = items.sumOf { it.price }
            totalText.text = "Итого: ${"%.2f".format(total)} ₽"
        } catch (e: Exception) {
            e.printStackTrace()
            totalText.text = "Итого: 0.00 ₽"
        }
    }

    private fun getItemsFromStorage(ctx: android.content.Context): List<Tournament> {
        val list = mutableListOf<Tournament>()
        try {
            val arr: JSONArray = CartStorage.getAll(ctx)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val price = obj.optDouble("price", 0.0) // безопасный вариант

                list.add(
                    Tournament(
                        sport = obj.optString("sport", "Неизвестно"),
                        date = obj.optString("date", ""),
                        match = obj.optString("match", ""),
                        price = price
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(ctx, "Ошибка при чтении корзины: ${e.message}", Toast.LENGTH_LONG).show()
        }
        return list
    }
}
