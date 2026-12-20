package com.josevicentesanchez.rickmortyclean.domain.repository

import com.josevicentesanchez.rickmortyclean.domain.model.Character
import com.josevicentesanchez.rickmortyclean.domain.result.AppResult

interface CharacterRepository {

    suspend fun getCharacters(page: Int): AppResult<List<Character>>
    suspend fun getCharacter(id: Int): AppResult<Character>
}