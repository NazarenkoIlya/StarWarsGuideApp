package com.example.starwarsguideapp.domain.repository

import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.model.CharacterListItem

interface CharacterRepository {
    suspend fun getCharacter(id: Int): CharacterDetails
    suspend fun getAllCharacters(page: Int): List<CharacterListItem>
}