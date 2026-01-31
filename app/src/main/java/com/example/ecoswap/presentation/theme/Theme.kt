package com.example.ecoswap.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val EcoColorScheme = lightColorScheme(
    primary = EcoGreen,           // Color principal
    secondary = EcoDarkGreen,     // Color secundario
    tertiary = EcoAccentOrange,   // Botones de acción
    background = BackgroundLight, // Fondo de la app
    surface = SurfaceMint         // Tarjetas y chats
)

@Composable
fun EcoSwapTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EcoColorScheme,
        content = content
    )
}