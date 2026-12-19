package com.josevicentesanchez.rickymorti.domain.usecase

import com.josevicentesanchez.rickymorti.domain.repository.CharacterRepository

class GetCharactersUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(page: Int = 1) =
        repository.getCharacters(page)
}