package com.example.ecoswap.presentation.inventory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecoswap.domain.model.Product
import com.example.ecoswap.domain.use_case.PostProductUseCase
import kotlinx.coroutines.launch
import java.util.UUID

class InventoryViewModel(private val postProductUseCase: PostProductUseCase) : ViewModel() {

    fun onUploadClick(title: String, onComplete: () -> Unit) {
        viewModelScope.launch {
            val newProduct = Product(
                id = UUID.randomUUID().toString(),
                title = title,
                description = "Producto agregado desde la app",
                imageUrl = "https://picsum.photos/402", // Imagen aleatoria
                category = "General",
                ownerName = "Yo",
                location = "Mi ubicación"
            )
            val success = postProductUseCase(newProduct)
            if (success) onComplete()
        }
    }
}