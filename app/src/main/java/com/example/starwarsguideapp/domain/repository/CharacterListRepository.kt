package com.example.starwarsguideapp.domain.repository

import com.example.starwarsguideapp.domain.model.CharacterListItem

interface CharacterListRepository  {
    suspend fun getAllCharacters(page: Int): List<CharacterListItem>
}