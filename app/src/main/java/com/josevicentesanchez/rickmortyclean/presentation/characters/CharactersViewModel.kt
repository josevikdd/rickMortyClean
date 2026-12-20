package com.josevicentesanchez.rickmortyclean.presentation.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.josevicentesanchez.rickmortyclean.domain.result.AppError
import com.josevicentesanchez.rickmortyclean.domain.result.AppResult
import com.josevicentesanchez.rickmortyclean.domain.usecase.GetCharactersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CharactersViewModel(
    private val getCharacters: GetCharactersUseCase
) : ViewModel() {

    private var currentPage = 1
    private val _uiState = MutableStateFlow(CharactersUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    fun loadCharacters(page: Int = 1) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, errorMessage = null)
            }

            when (val result = getCharacters(page)) {

                is AppResult.Success -> {
                    currentPage = page
                    _uiState.update {
                        it.copy(
                            items = result.data,
                            isLoading = false
                        )
                    }
                }

                is AppResult.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = result.type.toMessage()
                        )
                    }
                }
            }
        }
    }

    private fun AppError.toMessage() = when (this) {
        AppError.NETWORK -> "Sin conexión"
        AppError.NOT_FOUND -> "No encontrado"
        AppError.SERVER -> "Error del servidor"
        AppError.UNKNOWN -> "Ha ocurrido un error"
    }

    fun loadNextPage() {
        val nextPage = currentPage + 1

        viewModelScope.launch {
            when (val result = getCharacters(nextPage)) {

                is AppResult.Success -> {
                    currentPage = nextPage

                    _uiState.update { state ->
                        state.copy(
                            items = state.items + result.data
                        )
                    }
                }

                is AppResult.Error -> {
                    // Mantener la lista actual
                }
            }
        }
    }
}