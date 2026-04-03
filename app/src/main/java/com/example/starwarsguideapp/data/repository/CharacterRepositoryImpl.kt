package com.example.starwarsguideapp.data.repository

import com.example.starwarsguideapp.data.model.CharacterDto
import com.example.starwarsguideapp.data.model.room.dao.CharacterDao
import com.example.starwarsguideapp.data.model.room.dao.FilmDao
import com.example.starwarsguideapp.data.model.room.dao.SpeciesDao
import com.example.starwarsguideapp.data.model.room.dbo.CharacterDbo
import com.example.starwarsguideapp.data.service.CharacterService
import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.model.CharacterListItem
import com.example.starwarsguideapp.domain.model.PageLoadingResult
import com.example.starwarsguideapp.domain.repository.CharacterRepository
import com.example.starwarsguideapp.utils.LoadingProgress
import com.example.starwarsguideapp.utils.extractId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    val characterService: CharacterService,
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
                id = it.url.extractId().toInt(),
                hairColor = it.hairColor,
                eyeColor = it.eyeColor
            )
        }
    }

    override suspend fun getSearchCharacters(query: String): List<CharacterDetails> {
        return characterService.getSearchCharacters(query).results.map { character ->
            CharacterDetails(
                name = character.name,
                height = character.height,
                mass = character.mass,
                hairColor = character.hairColor,
                eyeColor = character.eyeColor,
                id = character.url.extractId().toInt(),
                birthYear = character.birthYear,
                gender = character.gender,
                films = character.films.map { url -> url.extractId().toInt() },
                species = character.species.map { url -> url.extractId().toInt() },
            )
        }
    }


    override suspend fun getAllCharacters(page: Int): Flow<PageLoadingResult> = flow {

        try {
            emit(PageLoadingResult.Loading)
            val response = characterService.getCharacters(page)

            emit(
                PageLoadingResult.Success(
                    response.results.map { it ->
                        CharacterDetails(
                            id = it.url.extractId().toInt(),
                            name = it.name,
                            height = it.height,
                            mass = it.mass,
                            hairColor = it.hairColor,
                            eyeColor = it.eyeColor,
                            birthYear = it.birthYear,
                            gender = it.gender,
                            films = it.films.map { it.extractId().toInt() },
                            species = it.species.map {it.extractId().toInt() }
                        )
                    }
                )
            )

            if (response.next == null){
                emit(PageLoadingResult.NoMoreData)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emit(PageLoadingResult.Error(e.message ?: "Unknown Error"))
        }



//        return characterService.getCharacters(page).results.map { character ->
//            CharacterDetails(
//                name = character.name,
//                height = character.height,
//                mass = character.mass,
//                hairColor = character.hairColor,
//                eyeColor = character.eyeColor,
//                id = character.url.extractId().toInt(),
//                birthYear = character.birthYear,
//                gender = character.gender,
//                films = character.films.map { url -> url.extractId().toInt() },
//                species = character.species.map { url -> url.extractId().toInt() },
//            )
//        }
    }




}