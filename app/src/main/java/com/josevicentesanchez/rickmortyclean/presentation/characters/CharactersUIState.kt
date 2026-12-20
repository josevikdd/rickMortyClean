package com.josevicentesanchez.rickmortyclean.presentation.characters

import com.josevicentesanchez.rickmortyclean.domain.model.Character

data class CharactersUiState(
    val items: List<Character> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)