package com.example.starwarsguideapp.domain.usecase

import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.model.PageLoadingResult
import com.example.starwarsguideapp.domain.repository.CharacterRepository
import com.example.starwarsguideapp.domain.repository.DatabaseCharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetCharacterListUseCase @Inject constructor(
    private val characterRepository: CharacterRepository,
    private val databaseCharacterRepository: DatabaseCharacterRepository
) {

    suspend operator fun invoke(page: Int): Flow<PageLoadingResult> = flow {
        characterRepository.getAllCharacters(page).collect { result ->
            when (result) {
                is PageLoadingResult.Success -> {

                    result.characters.forEach { character ->
                        databaseCharacterRepository.insertCharacter(character)
                    }
                    emit(result)
                }

                is PageLoadingResult.Error -> {

                    val cachedCharacters = databaseCharacterRepository.getAllCharacters()
                    if (cachedCharacters.isNotEmpty()) {
                        emit(
                            PageLoadingResult.Success(
                                characters = cachedCharacters.map {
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
                            )
                        )
                    } else {
                        emit(result)
                    }
                }

                PageLoadingResult.Loading -> emit(result)
                PageLoadingResult.NoMoreData -> emit(result)
            }
        }
    }
}