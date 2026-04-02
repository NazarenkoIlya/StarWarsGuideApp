package com.example.starwarsguideapp.domain.usecase

import com.example.starwarsguideapp.domain.model.Film
import com.example.starwarsguideapp.domain.repository.FilmRepository
import okio.IOException
import javax.inject.Inject

class GetFilmsUseCase @Inject constructor(
    private val filmRepository: FilmRepository
) {
    suspend operator fun invoke(ids: List<Int>): Result<List<Film>> {
        return try {
            val films = ids.map { filmRepository.getFilm(it) }
            if(films.isEmpty()) return Result.failure(Exception("No species information available"))

            Result.success(films)
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Failed to load characters: ${e.message}"))
        }
    }
}