package com.josevicentesanchez.rickmortyclean.presentation.characters

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CharactersScreen(
    uiState: CharactersUiState,
    onRetry: () -> Unit,
    onNextPage: () -> Unit,
    onCharacterClick: (Int) -> Unit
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
                        text = "${character.name} · ${character.species}",
                        modifier = Modifier.clickable {
                            onCharacterClick(character.id)
                        }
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