package com.example.ecoswap.domain.use_case

class LoginUseCase() {
     operator fun invoke(email: String, pass: String): Boolean {
        return email.isNotEmpty() && pass.length > 6
    }
}