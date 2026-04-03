package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.mappers.toCharacterDbo
import com.example.starwarsguideapp.data.mappers.toCharacterDetails
import com.example.starwarsguideapp.data.model.room.dao.CharacterDao
import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.repository.DatabaseCharacterRepository
import javax.inject.Inject
import kotlin.collections.map

class DatabaseCharacterRepositoryImpl @Inject constructor(
    val characterDao: CharacterDao
) : DatabaseCharacterRepository {
    override suspend fun insertCharacter(character: CharacterDetails) {
        characterDao.insertCharacter(character.toCharacterDbo())
    }

    override suspend fun getAllCharacters(): List<CharacterDetails> {
        return characterDao.getAllCharacters().map { it.toCharacterDetails() }
    }

    override suspend fun getCharacter(id: Int): CharacterDetails? {
        return characterDao.getCharacter(id)?.toCharacterDetails()
    }

    override suspend fun getSearchCharacters(query: String): List<CharacterDetails> {
        return characterDao.searchCharactersByName(query).map { it.toCharacterDetails() }
    }
}