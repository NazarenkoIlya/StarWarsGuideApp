package com.example.starwarsguideapp.domain.usecase

import com.example.starwarsguideapp.domain.model.CharacterListItem
import com.example.starwarsguideapp.domain.repository.CharacterListRepository
import okio.IOException
import javax.inject.Inject

class GetCharacterListUseCase @Inject constructor(
    private val characterListRepository: CharacterListRepository
) {
    suspend operator fun invoke(page: Int): Result<List<CharacterListItem>> {
        return try {
            val characters = characterListRepository.getAllCharacters(page)
            Result.success(characters)
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Failed to load characters: ${e.message}"))
        }
    }
}