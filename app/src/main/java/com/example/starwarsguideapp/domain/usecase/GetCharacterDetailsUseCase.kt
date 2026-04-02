package com.example.starwarsguideapp.domain.usecase

import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.repository.CharacterRepository
import okio.IOException
import javax.inject.Inject

class GetCharacterDetailsUseCase @Inject constructor(
    private val characterDetailRepository: CharacterRepository
) {
    suspend operator fun invoke(id: Int): Result<CharacterDetails> {
        return try {
            val character = characterDetailRepository.getCharacter(id)
            Result.success(character)
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Failed to load characters: ${e.message}"))
        }
    }
}