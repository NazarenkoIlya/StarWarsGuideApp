package com.example.starwarsguideapp.domain.repository


import com.example.starwarsguideapp.domain.model.Film

interface FilmRepository {
    suspend fun getFilm(id: Int): Film
}