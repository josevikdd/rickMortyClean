package com.josevicentesanchez.rickmortyclean.data.remote.api

import com.josevicentesanchez.rickmortyclean.data.remote.dto.CharacterDto
import com.josevicentesanchez.rickmortyclean.data.remote.dto.CharactersResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CharacterApi {

    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int
    ): CharactersResponseDto

    @GET("character/{id}")
    suspend fun getCharacter(
        @Path("id") id: Int
    ): CharacterDto
}