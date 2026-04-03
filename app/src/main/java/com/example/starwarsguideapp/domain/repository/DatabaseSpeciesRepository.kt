package com.example.starwarsguideapp.domain.repository


import com.example.starwarsguideapp.domain.model.Species

interface DatabaseSpeciesRepository {
    suspend fun insertSpecies(species: Species)
    suspend fun getSpecies(id: Int): Species?
}