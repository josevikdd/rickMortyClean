package com.josevicentesanchez.rickymorti.presentation.detail

import com.josevicentesanchez.rickymorti.domain.model.Character

data class DetailUiState(
    val character: Character? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)