package com.example.ecoswap.presentation.navigation

sealed class Routes(val route: String) {
    object Login : Routes("login")
    object Home : Routes("home")
    object Detail : Routes("detail/{id}")
    object Post : Routes("post")
    object Chat : Routes("chat/{id}")
}