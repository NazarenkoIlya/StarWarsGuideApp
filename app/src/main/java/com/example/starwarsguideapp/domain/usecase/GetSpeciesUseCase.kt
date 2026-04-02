package com.example.starwarsguideapp.domain.usecase

import com.example.starwarsguideapp.domain.model.CharacterListItem
import com.example.starwarsguideapp.domain.model.Species
import com.example.starwarsguideapp.domain.repository.SpeciesRepository
import okio.IOException
import javax.inject.Inject

class GetSpeciesUseCase @Inject constructor(
    private val speciesRepository: SpeciesRepository
) {
    suspend operator fun invoke(ids: List<Int>): Result<List<Species>> {
        return try {
            val species = ids.map { speciesRepository.getSpecies(it) }

            if (species.isEmpty()) return Result.failure(Exception("No species information available"))
            Result.success(species)
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Failed to load characters: ${e.message}"))
        }
    }
}