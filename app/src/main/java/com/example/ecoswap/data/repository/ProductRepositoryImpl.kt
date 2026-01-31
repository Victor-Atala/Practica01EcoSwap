package com.example.ecoswap.data.repository

import com.example.ecoswap.domain.model.Product
import com.example.ecoswap.domain.repository.ProductRepository
import kotlinx.coroutines.delay

class ProductRepositoryImpl : ProductRepository {

    private val productsInMemory = mutableListOf(
        Product("1", "Sofá Vintage", "Buen estado, busco una mesa.", "https://picsum.photos/400", "Hogar", "Carlos", "Madrid"),
        Product("2", "Libro Kotlin", "Nuevo, busco libros de Java.", "https://picsum.photos/401", "Libros", "Elena", "CDMX")
    )

    override suspend fun getProducts(): List<Product> {
        delay(500)
        return productsInMemory
    }

    override suspend fun getProductById(id: String): Product {
        return productsInMemory.find { it.id == id }
            ?: Product("0", "No encontrado", "", "", "", "", "")
    }

    override suspend fun saveProduct(product: Product): Boolean {
        return productsInMemory.add(product)
    }


}