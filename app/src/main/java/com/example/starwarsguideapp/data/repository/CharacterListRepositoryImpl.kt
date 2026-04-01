package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.service.CharacterListService
import com.example.starwarsguideapp.domain.model.CharacterListItem
import com.example.starwarsguideapp.domain.repository.CharacterListRepository
import javax.inject.Inject

class CharacterListRepositoryImpl @Inject constructor(
    val characterListService: CharacterListService
) : CharacterListRepository {
    override suspend fun getAllCharacters(page: Int): List<CharacterListItem> {
        return characterListService.getCharacters(page).results.map { character ->
            CharacterListItem(
                id = character.id,
                name = character.name,
                height = character.height,
                mass = character.mass,
                hairColor = character.hairColor,
                eyeColor = character.eyeColor
            )
        }
    }
}