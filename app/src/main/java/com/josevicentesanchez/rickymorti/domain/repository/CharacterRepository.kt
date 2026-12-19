package com.josevicentesanchez.rickymorti.domain.repository

import com.josevicentesanchez.rickymorti.domain.model.Character
import com.josevicentesanchez.rickymorti.domain.result.AppResult

interface CharacterRepository {

    suspend fun getCharacters(page: Int): AppResult<List<Character>>
    suspend fun getCharacter(id: Int): AppResult<Character>
}