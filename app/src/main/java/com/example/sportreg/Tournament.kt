package com.example.sportreg

data class Tournament(
    val sport: String,       // Вид спорта, например "Футбол"
    val date: String,        // Дата проведения, например "12.10.2025"
    val match: String, // Кто играет, например "Россия vs Франция"
    val price: Double        // Цена билета
)
