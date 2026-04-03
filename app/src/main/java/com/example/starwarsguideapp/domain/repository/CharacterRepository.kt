package com.example.starwarsguideapp.domain.repository

import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.model.PageLoadingResult
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    suspend fun getCharacter(id: Int): CharacterDetails
    suspend fun getSearchCharacters(query: String): List<CharacterDetails>
    suspend fun getAllCharacters(page: Int): Flow<PageLoadingResult>
}