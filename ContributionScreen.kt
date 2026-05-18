package com.example.nammahaadi.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Contribution(
    val title: String,
    val status: String
)

@Composable
fun ContributionScreen() {

    val contributions = listOf(
        Contribution("North Ridge Trail", "Verified"),
        Contribution("Bridge Connector", "Verified"),
        Contribution("Kolar Field Cut", "Pending")
    )

    LazyColumn(modifier = Modifier.padding(16.dp)) {

        item {
            Text(
                text = "My Contributions",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        items(contributions) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = item.title)
                    Text(text = item.status)
                }
            }
        }
    }
}