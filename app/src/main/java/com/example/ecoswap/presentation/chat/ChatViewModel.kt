package com.example.ecoswap.presentation.chat

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

data class Message(val text: String, val isFromMe: Boolean)

class ChatViewModel : ViewModel() {
    val messages = mutableStateListOf<Message>(
        Message("Hola, ¿en qué estado se encuentra el producto?", true),
        Message("¡Hola! Está prácticamente nuevo.", false)
    )

    fun sendMessage(text: String) {
        if (text.isNotBlank()) {
            messages.add(Message(text, true))
        }
    }
}