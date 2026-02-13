package com.chirag.coincleanarch.data.remote

import com.chirag.coincleanarch.data.remote.dto.CharactersDto
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("characters")
    suspend fun getAllCharacter(): List<CharactersDto>

    @GET("character/{id}")
    suspend fun  getCharacterById(@Path("id") id: Int): CharactersDto

}