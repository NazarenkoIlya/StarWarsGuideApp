package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.mappers.toCharacterDetails
import com.example.starwarsguideapp.data.service.CharacterService
import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.model.PageLoadingResult
import com.example.starwarsguideapp.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    val characterService: CharacterService,
) : CharacterRepository {

    override suspend fun getCharacter(id: Int): CharacterDetails {
        return characterService.getCharacter(id).toCharacterDetails()
    }

    override suspend fun getSearchCharacters(query: String): List<CharacterDetails> {
        return characterService.getSearchCharacters(query).results.map { character ->
            character.toCharacterDetails()
        }
    }

    override suspend fun getAllCharacters(page: Int): Flow<PageLoadingResult> = flow {

        try {
            emit(PageLoadingResult.Loading)
            val response = characterService.getCharacters(page)

            emit(PageLoadingResult.Success(response.results.map { it -> it.toCharacterDetails() }))

            if (response.next == null) {
                emit(PageLoadingResult.NoMoreData)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emit(PageLoadingResult.Error(e.message ?: "Unknown Error"))
        }
    }
}