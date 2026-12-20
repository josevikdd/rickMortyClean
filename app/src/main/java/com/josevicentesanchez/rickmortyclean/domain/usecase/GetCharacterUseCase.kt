package com.josevicentesanchez.rickmortyclean.domain.usecase

import com.josevicentesanchez.rickmortyclean.domain.repository.CharacterRepository

class GetCharacterUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(id: Int) =
        repository.getCharacter(id)
}