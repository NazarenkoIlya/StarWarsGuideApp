package com.example.starwarsguideapp.data.service

import com.example.starwarsguideapp.data.model.FilmDto
import com.example.starwarsguideapp.data.model.SpeciesDto
import retrofit2.http.GET
import retrofit2.http.Path

interface SpeciesService {
    @GET("species/{id}")
    suspend fun getSpecies(@Path("id") id: Int): SpeciesDto
}