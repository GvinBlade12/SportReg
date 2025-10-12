package com.example.sportreg

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object ProfileStorage {

    private const val PREF_NAME = "profile_storage"
    private const val KEY_PURCHASED = "purchased_items"

    fun addPurchasedItems(ctx: Context, items: List<Tournament>) {
        if (items.isEmpty()) return

        val ctx = App.context // нужно, чтобы получить Context (см. ниже)
        val prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val existing = JSONArray(prefs.getString(KEY_PURCHASED, "[]"))

        for (item in items) {
            val obj = JSONObject().apply {
                put("sport", item.sport)
                put("date", item.date)
                put("match", item.match)
                put("price", item.price)
            }
            existing.put(obj)
        }

        prefs.edit().putString(KEY_PURCHASED, existing.toString()).apply()
    }

    fun getPurchasedItems(ctx: Context): JSONArray {
        val prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return JSONArray(prefs.getString(KEY_PURCHASED, "[]"))
    }

    fun clearPurchased(ctx: Context) {
        val prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().remove(KEY_PURCHASED).apply()
    }


}
