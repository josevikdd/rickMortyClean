package com.josevicentesanchez.rickmortyclean.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.josevicentesanchez.rickmortyclean.domain.result.AppResult
import com.josevicentesanchez.rickmortyclean.domain.usecase.GetCharacterUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DetailViewModel(
    private val getCharacter: GetCharacterUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState = _uiState.asStateFlow()

    fun loadCharacter(id: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            when (val result = getCharacter(id)) {

                is AppResult.Success -> _uiState.update {
                    it.copy(
                        character = result.data,
                        isLoading = false,
                        errorMessage = null
                    )
                }

                is AppResult.Error -> _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "No se pudo cargar"
                    )
                }
            }
        }
    }
}