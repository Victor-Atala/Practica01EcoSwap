package com.example.ecoswap.presentation.home

import com.example.ecoswap.domain.model.Product

data class HomeState(
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)