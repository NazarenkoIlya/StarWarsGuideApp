package com.example.starwarsguideapp.data.service

import com.example.starwarsguideapp.data.model.CharacterListResponse
import retrofit2.http.GET
import retrofit2.http.Query


interface CharacterListService {
    @GET("people/")
    suspend fun getCharacters(
        @Query("page") page: Int
    ): CharacterListResponse
}