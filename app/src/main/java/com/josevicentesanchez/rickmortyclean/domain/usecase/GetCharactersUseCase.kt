package com.josevicentesanchez.rickmortyclean.domain.usecase

import com.josevicentesanchez.rickmortyclean.domain.repository.CharacterRepository

class GetCharactersUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(page: Int = 1) =
        repository.getCharacters(page)
}