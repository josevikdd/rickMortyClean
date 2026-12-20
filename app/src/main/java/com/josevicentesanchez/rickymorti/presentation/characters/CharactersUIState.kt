package com.josevicentesanchez.rickymorti.presentation.characters

import com.josevicentesanchez.rickymorti.domain.model.Character

data class CharactersUiState(
    val items: List<Character> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)