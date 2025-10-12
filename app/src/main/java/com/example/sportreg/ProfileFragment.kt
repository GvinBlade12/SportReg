package com.example.sportreg

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray

class ProfileFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var logoutButton: Button
    private lateinit var totalText: TextView
    private lateinit var adapter: PurchasedAdapter
    private lateinit var themeButton: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        recyclerView = view.findViewById(R.id.recyclerPurchased)
        logoutButton = view.findViewById(R.id.btnLogout)
        totalText = view.findViewById(R.id.tvTotalPurchased)
        themeButton = view.findViewById(R.id.btnChangeTheme)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        updatePurchasedList()


        logoutButton.setOnClickListener {
            try {
                val prefs = requireContext().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
                if (prefs.contains("current_user")) {
                    prefs.edit().remove("current_user").apply()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

            val intent = Intent(requireContext(), LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
        }

        themeButton.setOnClickListener {
            val currentMode = AppCompatDelegate.getDefaultNightMode()
            if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            }
            requireActivity().recreate()
        }

        return view
    }

    private fun updatePurchasedList() {
        val items = getPurchasedItems(requireContext()).toMutableList()
        adapter = PurchasedAdapter(items)
        recyclerView.adapter = adapter
        totalText.text = "Всего куплено билетов: ${items.size}"
    }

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
                    match = obj.getString("match"),
                    price = price
                )
            )
        }
        return list
    }
}
