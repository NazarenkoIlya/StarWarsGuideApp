package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.mappers.toFilm
import com.example.starwarsguideapp.data.mappers.toFilmDbo
import com.example.starwarsguideapp.data.model.room.dao.FilmDao
import com.example.starwarsguideapp.domain.model.Film
import com.example.starwarsguideapp.domain.repository.DatabaseFilmRepository
import javax.inject.Inject


class DatabaseFilmRepositoryImpl @Inject constructor(
    val filmDao: FilmDao
) : DatabaseFilmRepository {
    override suspend fun insertFilm(film: Film) {
        filmDao.insertFilm(film.toFilmDbo())
    }

    override suspend fun getFilm(id: Int): Film? {
        return filmDao.getFilm(id)?.toFilm()
    }
}