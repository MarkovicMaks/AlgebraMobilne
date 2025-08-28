package hr.maks.mobilne.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BookDetailScreen(
    bookId: String,
    onBackClick: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Book Detail Screen",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Book ID: $bookId",
                style = MaterialTheme.typography.bodyLarge
            )
            Button(onClick = onBackClick) {
                Text("Go Back")
            }
        }
    }
}