package com.example.ecoswap.presentation.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// Importamos tu color verde del tema
import com.example.ecoswap.presentation.theme.EcoDarkGreen

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit, viewModel: LoginViewModel) {

    // Si el ViewModel dice que hubo éxito, disparamos la navegación
    if (viewModel.loginSuccess) {
        onLoginSuccess()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "EcoSwap",
            style = MaterialTheme.typography.displayMedium,
            color = EcoDarkGreen
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            // Llamamos a la lógica del ViewModel
            viewModel.onLoginClick("usuario@test.com", "1234567")
        }) {
            Text("Entrar con Google")
        }
    }
}