package com.example.ecoswap.presentation.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecoswap.domain.model.Product
import com.example.ecoswap.domain.repository.ProductRepository
import kotlinx.coroutines.launch

class DetailViewModel(private val repository: ProductRepository) : ViewModel() {
    var product by mutableStateOf<Product?>(null)
        private set

    fun getProduct(id: String) {
        viewModelScope.launch {
            product = repository.getProductById(id)
        }
    }
}
