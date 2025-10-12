package com.example.sportreg

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONObject

object AccountStorage {
    private const val PREFS_NAME = "accounts_prefs"
    private const val ACCOUNTS_KEY = "accounts_json"

    private fun prefs(ctx: Context): SharedPreferences =
        ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // Возвращает JSONObject всех аккаунтов (ключ — логин, значение — JSONObject { "email":..., "password":... })
    private fun getAll(ctx: Context): JSONObject {
        val jsonStr = prefs(ctx).getString(ACCOUNTS_KEY, null)
        return if (jsonStr.isNullOrBlank()) JSONObject() else JSONObject(jsonStr)
    }

    // Проверить учётные данные
    fun validateCredentials(ctx: Context, login: String, password: String): Boolean {
        val all = getAll(ctx)
        if (!all.has(login)) return false
        val userObj = all.getJSONObject(login)
        val storedPassword = userObj.optString("password", "")
        return storedPassword == password
    }

    // Добавить новый аккаунт. Возвращает true если успешно, false если логин уже существует
    fun addAccount(ctx: Context, login: String, email: String, password: String): Boolean {
        val all = getAll(ctx)
        if (all.has(login)) return false
        val userObj = JSONObject().apply {
            put("email", email)
            put("password", password)
        }
        all.put(login, userObj)
        prefs(ctx).edit().putString(ACCOUNTS_KEY, all.toString()).apply()
        return true
    }

    // Удалить все аккаунты
    fun clearAll(ctx: Context) {
        prefs(ctx).edit().remove(ACCOUNTS_KEY).apply()
    }

    // Для отладки/списка — возвращает массив логинов
    fun listLogins(ctx: Context): List<String> {
        val all = getAll(ctx)
        val keys = mutableListOf<String>()
        val iter = all.keys()
        while (iter.hasNext()) keys.add(iter.next())
        return keys
    }
}