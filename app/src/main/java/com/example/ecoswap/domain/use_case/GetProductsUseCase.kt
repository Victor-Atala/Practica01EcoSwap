package com.example.ecoswap.domain.use_case

import com.example.ecoswap.core.common.Resource
import com.example.ecoswap.domain.model.Product
import com.example.ecoswap.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetProductsUseCase(private val repository: ProductRepository) {
    operator fun invoke(): Flow<Resource<List<Product>>> = flow {
        try {
            emit(Resource.Loading())
            val products = repository.getProducts()
            emit(Resource.Success(products))
        } catch (_: Exception) {
            emit(Resource.Error("Error de conexión"))
        }
    }
}