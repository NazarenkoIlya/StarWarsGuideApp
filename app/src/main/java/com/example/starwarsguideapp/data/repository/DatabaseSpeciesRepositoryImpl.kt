package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.model.room.dao.SpeciesDao
import com.example.starwarsguideapp.data.model.room.dbo.SpeciesDbo
import com.example.starwarsguideapp.domain.model.Species
import com.example.starwarsguideapp.domain.repository.DatabaseSpeciesRepository
import javax.inject.Inject

class DatabaseSpeciesRepositoryImpl @Inject constructor(
    val speciesDao: SpeciesDao
) : DatabaseSpeciesRepository {
    override suspend fun insertSpecies(species: Species) {
        speciesDao.insertSpecies(
            SpeciesDbo(
                id = species.id,
                name = species.name,
                classification = species.classification,
                designation = species.designation
            )
        )
    }

    override suspend fun getSpecies(id: Int): Species? {
        return speciesDao.getSpecies(id)?.let {
            Species(
                id = it.id,
                name = it.name,
                classification = it.classification,
                designation = it.designation
            )
        }
    }
}