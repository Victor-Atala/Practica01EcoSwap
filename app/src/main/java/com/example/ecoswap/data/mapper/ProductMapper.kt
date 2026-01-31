package com.example.ecoswap.data.mapper

import com.example.ecoswap.data.remote.dto.ProductDto
import com.example.ecoswap.domain.model.Product

fun ProductDto.toDomain(): Product {
    return Product(id, name, desc, image, cat, owner, "Ubicación desconocida")
}