package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.service.CharacterService
import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.model.CharacterListItem
import com.example.starwarsguideapp.domain.repository.CharacterRepository
import com.example.starwarsguideapp.utils.extractId
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    val characterService: CharacterService
) : CharacterRepository {
    override suspend fun getCharacter(id: Int): CharacterDetails {
        return characterService.getCharacter(id).let {
            CharacterDetails(
                name = it.name,
                height = it.height,
                mass = it.mass,
                birthYear = it.birthYear,
                gender = it.gender,
                films = it.films.map { url -> url.extractId().toInt() },
                species = it.species.map { url -> url.extractId().toInt() },
                //url = it.url,
                id = it.url.extractId().toInt()
            )
        }
    }

    override suspend fun getAllCharacters(page: Int): List<CharacterListItem> {
        return characterService.getCharacters(page).results.map { character ->
            CharacterListItem(
                name = character.name,
                height = character.height,
                mass = character.mass,
                hairColor = character.hairColor,
                eyeColor = character.eyeColor,
                //url = character.url,
                id = character.url.extractId().toInt()
            )
        }
    }
}