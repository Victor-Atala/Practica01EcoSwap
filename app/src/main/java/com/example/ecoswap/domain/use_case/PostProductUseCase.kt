package com.example.ecoswap.domain.use_case

import com.example.ecoswap.domain.model.Product
import com.example.ecoswap.domain.repository.ProductRepository

class PostProductUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(product: Product): Boolean {
        return repository.saveProduct(product)
    }
}