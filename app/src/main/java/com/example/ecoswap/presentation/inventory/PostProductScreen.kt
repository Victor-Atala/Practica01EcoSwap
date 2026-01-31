package com.example.ecoswap.presentation.inventory

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun PostProductScreen(navController: NavController, viewModel: InventoryViewModel) { // <--- Agregamos esto
    var title by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Publicar Artículo",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Nombre del objeto") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                // Llamamos a la función del ViewModel
                viewModel.onUploadClick(title) {
                    // Volvemos al Home cuando termine
                    navController.popBackStack()
                }
            }
        ) {
            Text("Publicar Ahora")
        }
    }
}