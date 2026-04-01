package com.example.starwarsguideapp.data.service

import com.example.starwarsguideapp.data.model.CharacterDetailDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CharacterService {
    @GET("people/{id}")
    suspend fun getCharacter(
        @Path("id") id: Int
    ): CharacterDetailDto
}