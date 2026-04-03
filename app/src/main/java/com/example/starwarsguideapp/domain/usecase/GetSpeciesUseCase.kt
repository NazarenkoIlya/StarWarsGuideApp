package com.example.starwarsguideapp.domain.usecase

import com.example.starwarsguideapp.domain.model.Species
import com.example.starwarsguideapp.domain.repository.DatabaseSpeciesRepository
import com.example.starwarsguideapp.domain.repository.SpeciesRepository
import okio.IOException
import javax.inject.Inject

class GetSpeciesUseCase @Inject constructor(
    private val speciesRepository: SpeciesRepository,
    private val databaseSpeciesRepository: DatabaseSpeciesRepository
) {
    suspend operator fun invoke(ids: List<Int>): Result<List<Species>> {
        return try {

            val species = ids.map { speciesRepository.getSpecies(it) }
            species.forEach { it -> databaseSpeciesRepository.insertSpecies(it) }
            if (species.isEmpty()) return Result.failure(Exception("No species information available"))
            Result.success(species)

        } catch (e: IOException) {

            val species = ids.mapNotNull { id -> databaseSpeciesRepository.getSpecies(id) }
            if (species.isNotEmpty()) Result.success(species)
            else Result.failure(Exception("Network error: ${e.message}"))

        } catch (e: Exception) {

            val species = ids.mapNotNull { id -> databaseSpeciesRepository.getSpecies(id) }
            if (species.isNotEmpty()) Result.success(species)
            else Result.failure(Exception("Failed to load characters: ${e.message}"))
        }
    }
}