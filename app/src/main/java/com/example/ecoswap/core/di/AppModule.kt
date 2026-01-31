package com.example.ecoswap.core.di

import com.example.ecoswap.data.repository.ProductRepositoryImpl
import com.example.ecoswap.domain.repository.ProductRepository
import com.example.ecoswap.domain.use_case.GetProductsUseCase
import com.example.ecoswap.domain.use_case.PostProductUseCase

object AppModule {
    val productRepository: ProductRepository by lazy { ProductRepositoryImpl() }

    val getProductsUseCase by lazy { GetProductsUseCase(productRepository) }
    val postProductUseCase by lazy { PostProductUseCase(productRepository) }
}