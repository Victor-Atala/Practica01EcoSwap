package com.example.ecoswap.domain.repository

import com.example.ecoswap.domain.model.Product

interface ProductRepository {
    suspend fun getProducts(): List<Product>
    suspend fun getProductById(id: String): Product
    suspend fun saveProduct(product: Product): Boolean
}