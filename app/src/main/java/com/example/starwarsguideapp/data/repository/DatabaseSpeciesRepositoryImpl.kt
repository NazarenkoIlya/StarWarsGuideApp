package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.mappers.toSpecies
import com.example.starwarsguideapp.data.mappers.toSpeciesDbo
import com.example.starwarsguideapp.data.model.room.dao.SpeciesDao
import com.example.starwarsguideapp.domain.model.Species
import com.example.starwarsguideapp.domain.repository.DatabaseSpeciesRepository
import javax.inject.Inject

class DatabaseSpeciesRepositoryImpl @Inject constructor(
    val speciesDao: SpeciesDao
) : DatabaseSpeciesRepository {
    override suspend fun insertSpecies(species: Species) {
        speciesDao.insertSpecies(species.toSpeciesDbo())
    }

    override suspend fun getSpecies(id: Int): Species? {
        return speciesDao.getSpecies(id)?.toSpecies()
    }
}