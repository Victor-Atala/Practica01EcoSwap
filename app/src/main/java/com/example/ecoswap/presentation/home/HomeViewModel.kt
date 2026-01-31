package com.example.ecoswap.presentation.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecoswap.core.common.Resource
import com.example.ecoswap.domain.use_case.GetProductsUseCase
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class HomeViewModel(private val getProductsUseCase: GetProductsUseCase) : ViewModel() {

    var state by mutableStateOf(HomeState())
        private set

    init { getProducts() }

    private fun getProducts() {
        getProductsUseCase().onEach { result ->
            state = when(result) {
                is Resource.Success -> state.copy(products = result.data ?: emptyList(), isLoading = false)
                is Resource.Error -> state.copy(error = result.message, isLoading = false)
                is Resource.Loading -> state.copy(isLoading = true)
            }
        }.launchIn(viewModelScope)
    }
}