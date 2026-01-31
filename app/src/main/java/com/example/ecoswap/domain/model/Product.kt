package com.example.ecoswap.domain.model

data class Product(
    val id: String,
    val title: String,
    val description: String,
    val imageUrl: String,
    val category: String,
    val ownerName: String,
    val location: String
)