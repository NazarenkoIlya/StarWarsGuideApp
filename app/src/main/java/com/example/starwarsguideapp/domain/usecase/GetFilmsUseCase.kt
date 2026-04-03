package com.example.starwarsguideapp.domain.usecase

import com.example.starwarsguideapp.domain.model.Film
import com.example.starwarsguideapp.domain.repository.DatabaseFilmRepository
import com.example.starwarsguideapp.domain.repository.FilmRepository
import okio.IOException
import javax.inject.Inject

class GetFilmsUseCase @Inject constructor(
    private val filmRepository: FilmRepository,
    private val databaseFilmRepository: DatabaseFilmRepository
) {
    suspend operator fun invoke(ids: List<Int>): Result<List<Film>> {
        return try {

            val films = ids.map {
                    filmRepository.getFilm(it)
                }
            films.forEach { film -> databaseFilmRepository.insertFilm(film) }

            if (films.isEmpty()) return Result.failure(Exception("No species information available"))

            Result.success(films)
        } catch (e: IOException) {
            val films = ids.mapNotNull { id -> databaseFilmRepository.getFilm(id) }

            if (films.isNotEmpty()) Result.success(films)
            else Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {

            val films = ids.mapNotNull { id -> databaseFilmRepository.getFilm(id) }

            if (films.isNotEmpty()) Result.success(films)
            else Result.failure(Exception("Failed to load characters: ${e.message}"))
        }
    }
}