package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.model.room.dao.FilmDao
import com.example.starwarsguideapp.data.model.room.dbo.FilmDbo
import com.example.starwarsguideapp.domain.model.Film
import com.example.starwarsguideapp.domain.repository.DatabaseFilmRepository
import javax.inject.Inject


class DatabaseFilmRepositoryImpl @Inject constructor(
    val filmDao: FilmDao
) : DatabaseFilmRepository {
    override suspend fun insertFilm(film: Film) {
        filmDao.insertFilm(
            FilmDbo(
                id = film.id,
                title = film.title,
                openingCrawl = film.openingCrawl
            )
        )
    }

    override suspend fun getFilm(id: Int): Film? {
        return filmDao.getFilm(id)?.let {
            Film(
                id = it.id,
                title = it.title,
                openingCrawl = it.openingCrawl
            )
        }
    }
}