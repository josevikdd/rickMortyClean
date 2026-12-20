package com.josevicentesanchez.rickymorti.data.remote

import com.josevicentesanchez.rickymorti.data.remote.api.CharacterApi

class CharacterRemoteDataSource(
    private val api: CharacterApi
) {
    suspend fun getCharacters(page: Int) =
        api.getCharacters(page)

    suspend fun getCharacter(id: Int) =
        api.getCharacter(id)
}