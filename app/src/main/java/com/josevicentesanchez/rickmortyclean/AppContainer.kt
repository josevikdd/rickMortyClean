package com.josevicentesanchez.rickmortyclean

import com.josevicentesanchez.rickmortyclean.data.remote.CharacterRemoteDataSource
import com.josevicentesanchez.rickmortyclean.data.remote.api.CharacterApi
import com.josevicentesanchez.rickmortyclean.data.repository.CharacterRepositoryImpl
import com.josevicentesanchez.rickmortyclean.domain.repository.CharacterRepository
import com.josevicentesanchez.rickmortyclean.domain.usecase.GetCharacterUseCase
import com.josevicentesanchez.rickmortyclean.domain.usecase.GetCharactersUseCase
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object AppContainer {

    private const val BASE_URL =
        "https://rickandmortyapi.com/api/"

    private val logger = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logger)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api: CharacterApi =
        retrofit.create(CharacterApi::class.java)

    private val remote = CharacterRemoteDataSource(api)

    private val repository: CharacterRepository =
        CharacterRepositoryImpl(remote)

    val getCharactersUseCase =
        GetCharactersUseCase(repository)

    val getCharacterUseCase =
        GetCharacterUseCase(repository)
}