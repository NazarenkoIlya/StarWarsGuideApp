package com.example.starwarsguideapp.data.service

import com.example.starwarsguideapp.data.model.CharacterDto
import com.example.starwarsguideapp.data.model.CharacterListResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

//interface CharacterService {
//    @GET
//    suspend fun getCharacter(
//        @Url url: String
//    ): CharacterDetailDto
//}
interface CharacterService {

    @GET("people/")
    suspend fun getCharacters(
        @Query("page") page: Int
    ): CharacterListResponse

    @GET("people/{id}")
    suspend fun getCharacter(
        @Path("id") id: Int
    ): CharacterDto
}
