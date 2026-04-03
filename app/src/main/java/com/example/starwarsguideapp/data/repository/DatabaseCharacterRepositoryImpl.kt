package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.model.room.dao.CharacterDao
import com.example.starwarsguideapp.data.model.room.dbo.CharacterDbo
import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.model.CharacterListItem
import com.example.starwarsguideapp.domain.repository.DatabaseCharacterRepository
import javax.inject.Inject
import kotlin.collections.map

class DatabaseCharacterRepositoryImpl @Inject constructor(
    val characterDao: CharacterDao
) : DatabaseCharacterRepository {
    override suspend fun insertCharacter(character: CharacterDetails) {
        characterDao.insertCharacter(
            CharacterDbo(
                id = character.id,
                name = character.name,
                height = character.height,
                mass = character.mass,
                hairColor = character.hairColor,
                eyeColor = character.eyeColor,
                birthYear = character.birthYear,
                gender = character.gender,
                films = character.films,
                species = character.species
            )
        )
    }

    override suspend fun getAllCharacters(): List<CharacterDetails> {
        return characterDao.getAllCharacters().map {
            CharacterDetails(
                id = it.id,
                name = it.name,
                height = it.height,
                mass = it.mass,
                hairColor = it.hairColor,
                eyeColor = it.eyeColor,
                birthYear = it.birthYear,
                gender = it.gender,
                films = it.films,
                species = it.species
            )
        }
    }

    override suspend fun getCharacter(id: Int): CharacterDetails? {
        return characterDao.getCharacter(id)?.let { it ->
            CharacterDetails(
                id = it.id,
                name = it.name,
                height = it.height,
                mass = it.mass,
                hairColor = it.hairColor,
                eyeColor = it.eyeColor,
                birthYear = it.birthYear,
                gender = it.gender,
                films = it.films,
                species = it.species
            )
        }
    }

    override suspend fun getSearchCharacters(query: String): List<CharacterDetails> {
        return characterDao.searchCharactersByName(query).map {
            CharacterDetails(
                id = it.id,
                name = it.name,
                height = it.height,
                mass = it.mass,
                hairColor = it.hairColor,
                eyeColor = it.eyeColor,
                birthYear = it.birthYear,
                gender = it.gender,
                films = it.films,
                species = it.species
            )
        }
    }
}