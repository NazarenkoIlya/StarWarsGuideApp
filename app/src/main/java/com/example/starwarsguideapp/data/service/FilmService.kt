package com.example.starwarsguideapp.data.service

import com.example.starwarsguideapp.data.model.FilmDto
import retrofit2.http.GET
import retrofit2.http.Path

interface FilmService {
    @GET("films/{id}")
    suspend fun getFilm(@Path("id") id: Int): FilmDto

}