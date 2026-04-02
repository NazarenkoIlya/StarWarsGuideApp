package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.service.SpeciesService
import com.example.starwarsguideapp.domain.model.Species
import com.example.starwarsguideapp.domain.repository.SpeciesRepository
import com.example.starwarsguideapp.utils.extractId
import javax.inject.Inject

class SpeciesRepositoryImpl @Inject constructor(
    val speciesService: SpeciesService
) : SpeciesRepository {
    override suspend fun getSpecies(id: Int): Species {
        return speciesService.getSpecies(id).let {
            Species(
                id = it.url.extractId().toInt(),
                name = it.name,
                classification = it.classification,
                designation = it.designation
            )
        }
    }
}