package com.example.starwarsguideapp.domain.repository

import com.example.starwarsguideapp.domain.model.Species

interface SpeciesRepository {
    suspend fun getSpecies(id: Int): Species
}