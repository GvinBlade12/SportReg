package com.example.sportreg

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object CartStorage {
    private const val PREFS_NAME = "cart_prefs"
    private const val CART_KEY = "cart_items"

    private fun prefs(ctx: Context) =
        ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun addItem(ctx: Context, tournament: Tournament) {
        val arr = getAll(ctx)
        val obj = JSONObject().apply {
            put("sport", tournament.sport)
            put("date", tournament.date)
            put("match", tournament.match)
            put("price", tournament.price)
        }
        arr.put(obj)
        prefs(ctx).edit().putString(CART_KEY, arr.toString()).apply()
    }

    fun getAll(ctx: Context): JSONArray {
        val json = prefs(ctx).getString(CART_KEY, "[]") ?: "[]"
        return JSONArray(json)
    }

    fun removeItem(ctx: Context, index: Int) {
        val arr = getAll(ctx)
        val newArr = JSONArray()
        for (i in 0 until arr.length()) {
            if (i != index) newArr.put(arr.getJSONObject(i))
        }
        prefs(ctx).edit().putString(CART_KEY, newArr.toString()).apply()
    }

    fun clear(ctx: Context) {
        prefs(ctx).edit().remove(CART_KEY).apply()
    }
}
