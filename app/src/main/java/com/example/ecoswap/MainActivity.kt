package com.example.ecoswap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ecoswap.data.repository.ProductRepositoryImpl
import com.example.ecoswap.domain.use_case.GetProductsUseCase
import com.example.ecoswap.domain.use_case.PostProductUseCase
import com.example.ecoswap.presentation.auth.LoginScreen
import com.example.ecoswap.presentation.auth.LoginViewModel
import com.example.ecoswap.presentation.chat.ChatScreen
import com.example.ecoswap.presentation.detail.DetailScreen
import com.example.ecoswap.presentation.home.HomeScreen
import com.example.ecoswap.presentation.home.HomeViewModel
import com.example.ecoswap.presentation.inventory.InventoryViewModel
import com.example.ecoswap.presentation.inventory.PostProductScreen
import com.example.ecoswap.presentation.navigation.Routes
import com.example.ecoswap.presentation.theme.EcoSwapTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repo = ProductRepositoryImpl()
        val getProductsUseCase = GetProductsUseCase(repo)
        val postProductUseCase = PostProductUseCase(repo)
        val homeViewModel = HomeViewModel(getProductsUseCase)
        val inventoryViewModel = InventoryViewModel(postProductUseCase)

        setContent {
            EcoSwapTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = Routes.Login.route
                    ) {

                        // RUTA: LOGIN
                        composable(Routes.Login.route) {
                            val loginViewModel: LoginViewModel = viewModel()
                            LoginScreen(
                                viewModel = loginViewModel,
                                onLoginSuccess = {
                                    navController.navigate(Routes.Home.route) {
                                        popUpTo(Routes.Login.route) { inclusive = true }
                                    }
                                }
                            )
                        }

                        composable(Routes.Home.route) {
                            HomeScreen(navController, homeViewModel)
                        }

                        composable(Routes.Detail.route) { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("id")
                            DetailScreen(id, navController)
                        }

                        composable(Routes.Post.route) {
                            PostProductScreen(navController, inventoryViewModel)
                        }

                        composable(Routes.Chat.route) { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("id")
                            ChatScreen(id)
                        }
                    }
                }
            }
        }
    }
}