package com.example.starwarsguideapp.domain.usecase

import com.example.starwarsguideapp.data.mappers.toCharacterDbo
import com.example.starwarsguideapp.domain.model.CharacterListItem
import com.example.starwarsguideapp.domain.model.toCharacterListItem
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
            characters.forEach { databaseCharacterRepository.insertCharacter(it) }
            Result.success(characters.map { it.toCharacterListItem() })

        } catch (e: IOException) {

            val characters = databaseCharacterRepository.getSearchCharacters(query)
            if (characters.isNotEmpty()) Result.success(characters.map { it.toCharacterListItem() })
            else Result.failure(Exception("Network error: ${e.message}"))

        } catch (e: Exception) {

            val characters = databaseCharacterRepository.getSearchCharacters(query)
            if (characters.isNotEmpty()) Result.success(characters.map { it.toCharacterListItem() })
            else Result.failure(Exception("Failed to load characters: ${e.message}"))

        }
    }
}