package com.example.nammahaadi.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AISummarizerScreen() {

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "AI Paper Summarizer",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Upload PDF")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Summary:",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "This paper introduces the Transformer architecture based on self-attention mechanisms."
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Summarize Paper")
        }
    }
}