package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.mappers.toFilm
import com.example.starwarsguideapp.data.service.FilmService
import com.example.starwarsguideapp.domain.model.Film
import com.example.starwarsguideapp.domain.repository.FilmRepository
import javax.inject.Inject

class FilmRepositoryImpl @Inject constructor(
    val filmService: FilmService
) : FilmRepository {
    override suspend fun getFilm(id: Int): Film {
        return filmService.getFilm(id).toFilm()
    }
}