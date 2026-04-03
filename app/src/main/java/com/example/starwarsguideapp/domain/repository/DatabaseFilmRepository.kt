package com.example.starwarsguideapp.domain.repository

import androidx.room.Query
import com.example.starwarsguideapp.domain.model.Film

interface DatabaseFilmRepository {
    suspend fun insertFilm(film: Film)
    suspend fun getFilm(id: Int): Film?
}