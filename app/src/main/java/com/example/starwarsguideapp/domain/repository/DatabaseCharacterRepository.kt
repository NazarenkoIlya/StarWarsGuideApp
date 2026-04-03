package com.example.starwarsguideapp.domain.repository


import androidx.room.Query
import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.model.CharacterListItem

interface DatabaseCharacterRepository {
    suspend fun insertCharacter(character: CharacterDetails)
    suspend fun getAllCharacters(): List<CharacterDetails>
    suspend fun getCharacter(id: Int): CharacterDetails?
    suspend fun getSearchCharacters(query: String): List<CharacterDetails>
}