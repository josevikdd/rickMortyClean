package com.josevicentesanchez.rickymorti.domain.usecase

import com.josevicentesanchez.rickymorti.domain.repository.CharacterRepository

class GetCharacterUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(id: Int) =
        repository.getCharacter(id)
}