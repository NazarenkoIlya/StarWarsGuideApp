package com.example.starwarsguideapp.domain.usecase

import com.example.starwarsguideapp.domain.model.CharacterListItem
import com.example.starwarsguideapp.domain.repository.CharacterRepository
import com.example.starwarsguideapp.domain.repository.DatabaseCharacterRepository
import okio.IOException
import javax.inject.Inject

class GetSearchCharactersUseCase @Inject constructor(
    private val characterRepository: CharacterRepository,
    private val databaseCharacterRepository: DatabaseCharacterRepository
) {
    suspend operator fun invoke(query: String): Result<List<CharacterListItem>> {
        return try {
            val characters = characterRepository.getSearchCharacters(query)

            characters.forEach {
                databaseCharacterRepository.insertCharacter(it)
            }

            Result.success(characters.map {
                CharacterListItem(
                    id = it.id,
                    name = it.name,
                    height = it.height,
                    mass = it.mass,
                    hairColor = it.hairColor,
                    eyeColor = it.eyeColor
                )
            })
        } catch (e: IOException) {
            val characters = databaseCharacterRepository.getSearchCharacters(query)
            if (characters.isNotEmpty()) Result.success(characters.map {
                CharacterListItem(
                    id = it.id,
                    name = it.name,
                    height = it.height,
                    mass = it.hairColor,
                    hairColor = it.hairColor,
                    eyeColor = it.eyeColor
                )
            })
            else Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {
            val characters = databaseCharacterRepository.getSearchCharacters(query)
            if (characters.isNotEmpty()) Result.success(characters.map {
                CharacterListItem(
                    id = it.id,
                    name = it.name,
                    height = it.height,
                    mass = it.hairColor,
                    hairColor = it.hairColor,
                    eyeColor = it.eyeColor
                )
            })
            else Result.failure(Exception("Failed to load characters: ${e.message}"))
        }
    }
}