package com.example.ecoswap.data.remote.dto

data class ProductDto( // Modelo que viene de la API
    val id: String,
    val name: String,
    val desc: String,
    val image: String,
    val cat: String,
    val owner: String
)