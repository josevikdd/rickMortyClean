package com.josevicentesanchez.rickmortyclean.presentation.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.josevicentesanchez.rickmortyclean.domain.usecase.GetCharactersUseCase

class CharactersViewModelFactory(
    private val useCase: GetCharactersUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        @Suppress("UNCHECKED_CAST")
        return CharactersViewModel(useCase) as T
    }
}