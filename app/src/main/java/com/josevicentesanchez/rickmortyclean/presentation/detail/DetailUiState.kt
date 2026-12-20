package com.josevicentesanchez.rickmortyclean.presentation.detail

import com.josevicentesanchez.rickmortyclean.domain.model.Character

data class DetailUiState(
    val character: Character? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)