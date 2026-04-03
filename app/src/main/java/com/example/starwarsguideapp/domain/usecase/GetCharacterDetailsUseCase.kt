package com.example.starwarsguideapp.domain.usecase

import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.repository.CharacterRepository
import com.example.starwarsguideapp.domain.repository.DatabaseCharacterRepository
import okio.IOException
import javax.inject.Inject

class GetCharacterDetailsUseCase @Inject constructor(
    private val characterDetailRepository: CharacterRepository,
    private val databaseCharacterRepository: DatabaseCharacterRepository
) {
    suspend operator fun invoke(id: Int): Result<CharacterDetails> {
        return try {
            val character = characterDetailRepository.getCharacter(id)

            databaseCharacterRepository.insertCharacter(character)


            Result.success(character)
        } catch (e: IOException) {
            val character = databaseCharacterRepository.getCharacter(id)

            character?.let { it ->
                return Result.success(
                    CharacterDetails(
                        id = it.id,
                        name = it.name,
                        height = it.height,
                        mass = it.hairColor,
                        hairColor = it.hairColor,
                        eyeColor = it.eyeColor,
                        birthYear = it.birthYear,
                        gender = it.gender,
                        films = it.films,
                        species = it.species
                    )
                )
            }
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {

            val character = databaseCharacterRepository.getCharacter(id)

            character?.let { it ->
                return Result.success(
                    CharacterDetails(
                        id = it.id,
                        name = it.name,
                        height = it.height,
                        mass = it.hairColor,
                        hairColor = it.hairColor,
                        eyeColor = it.eyeColor,
                        birthYear = it.birthYear,
                        gender = it.gender,
                        films = it.films,
                        species = it.species
                    )
                )
            }

            Result.failure(Exception("Failed to load characters: ${e.message}"))
        }
    }
}