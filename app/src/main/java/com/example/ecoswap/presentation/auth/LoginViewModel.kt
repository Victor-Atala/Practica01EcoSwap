package com.example.ecoswap.presentation.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecoswap.domain.use_case.LoginUseCase
import kotlinx.coroutines.launch

class LoginViewModel(private val loginUseCase: LoginUseCase = LoginUseCase()) : ViewModel() {
    // Estado que indica si el login fue exitoso
    var loginSuccess by mutableStateOf(false)
        private set

    fun onLoginClick(user: String, pass: String) {
        viewModelScope.launch {
            if (loginUseCase(user, pass)) {
                loginSuccess = true
            }
        }
    }
}