package com.example.ecoswap.presentation.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel // IMPORTANTE

@Composable
fun ChatScreen(id: String?) {
    var messageText by remember { mutableStateOf("") }


    val viewModel: ChatViewModel = viewModel()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Chat sobre producto: $id",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.headlineSmall
        )

        LazyColumn(modifier = Modifier.weight(1f).padding(vertical = 8.dp)) {
            items(viewModel.messages) { msg ->
                Text(
                    text = if (msg.isFromMe) "Tú: ${msg.text}" else "Dueño: ${msg.text}",
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = messageText,
                onValueChange = { messageText = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Escribe un mensaje...") }
            )
            Button(onClick = {
                viewModel.sendMessage(messageText)
                messageText = ""
            }) {
                Text("Enviar")
            }
        }
    }
}