package com.josevicentesanchez.rickymorti.presentation.characters

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun CharactersScreen(
    uiState: CharactersUiState,
    onRetry: () -> Unit,
    onNextPage: () -> Unit
) {
    when {
        uiState.isLoading -> {
            CircularProgressIndicator()
        }

        uiState.errorMessage != null -> {
            Column {
                Text(uiState.errorMessage)

                Button(onClick = onRetry) {
                    Text("Reintentar")
                }
            }
        }

        else -> {
            LazyColumn {
                items(uiState.items) { character ->
                    Text(
                        text = "${character.name} · ${character.species}"
                    )
                }
                item {
                    Button(onClick = onNextPage) {
                        Text("Cargar más personajes")
                    }
                }
            }
        }
    }
}