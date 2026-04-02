package com.example.starwarsguideapp.presentation.screens.character

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsguideapp.R
import com.example.starwarsguideapp.common.model.ScreenState
import com.example.starwarsguideapp.domain.usecase.GetCharacterDetailsUseCase
import com.example.starwarsguideapp.domain.usecase.GetFilmsUseCase
import com.example.starwarsguideapp.domain.usecase.GetSpeciesUseCase
import com.example.starwarsguideapp.manager.ResourcesManager
import com.example.starwarsguideapp.presentation.screens.character.state.CharacterDetailItem
import com.example.starwarsguideapp.presentation.screens.character.state.CharacterDetailItem.BasicInfo
import com.example.starwarsguideapp.presentation.screens.character.state.CharacterDetailItem.Film
import com.example.starwarsguideapp.presentation.screens.character.state.CharacterDetailItem.SectionError
import com.example.starwarsguideapp.presentation.screens.character.state.CharacterDetailItem.SectionHeader
import com.example.starwarsguideapp.presentation.screens.character.state.CharacterDetailItem.Species
import com.example.starwarsguideapp.presentation.screens.character.state.CharacterUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CharacterViewModel @Inject constructor(
    private val getCharacterDetailsUseCase: GetCharacterDetailsUseCase,
    private val getFilmUseCase: GetFilmsUseCase,
    private val getSpeciesUseCase: GetSpeciesUseCase,
    private val resourcesManager: ResourcesManager
) : ViewModel() {


    private val _state = MutableStateFlow<CharacterUIState>(CharacterUIState())
    val state: StateFlow<CharacterUIState> = _state

    fun loadData(id: Int) {
        viewModelScope.launch {
            getCharacterDetailsUseCase.invoke(id)
                .onSuccess { character ->
                    _state.value = character.let {

                        val items = mutableListOf<CharacterDetailItem>()
                        items.add(
                            SectionHeader(
                                resourcesManager.getString(R.string.basic_information)
                            )
                        )

                        items.add(
                            BasicInfo(
                                name = it.name,
                                height = it.height,
                                mass = it.mass,
                                birthYear = it.birthYear,
                                gender = it.gender
                            )
                        )
                        items.add(
                            SectionHeader(
                                resourcesManager.getString(R.string.species)
                            )
                        )
                        items.addAll(getSpecies(it.species))
                        items.add(
                            SectionHeader(
                                resourcesManager.getString(R.string.films)
                            )
                        )
                        items.addAll(getFilms(it.films))
                        CharacterUIState(
                            state = ScreenState.Success,
                            items = items
                        )
//                        CharacterUIState(
//                            state = ScreenState.Success,
//                            characterDetail = CharacterDetailsUI(
//                                name = it.name,
//                                height = it.height,
//                                mass = it.mass,
//                                birthYear = it.birthYear,
//                                gender = it.gender,
//                                species = getSpecies(it.species),
//                                films = getFilms(it.films)
//                            )
//                        )
                    }
                }.onFailure {
                    _state.value = CharacterUIState(
                        state = ScreenState.Error(it.message ?: "Unknown error")
                    )
                }
        }
    }

    private suspend fun getFilms(filmsId: List<Int>): List<CharacterDetailItem> {


        val filmList = mutableListOf<CharacterDetailItem>()

        getFilmUseCase.invoke(filmsId).fold(
            onSuccess = { films ->

                filmList.addAll(films.map { it ->
                    Film(
                        id = it.id,
                        title = it.title,
                        openingCrawl = it.openingCrawl
                    )
                })

            },
            onFailure = {
                filmList.add(
                    SectionError(
                        message = it.message ?: "Unknown error"
                    )
                )
            }
        )
        return filmList
    }


    private suspend fun getSpecies(species: List<Int>): List<CharacterDetailItem> {
        val speciesList = mutableListOf<CharacterDetailItem>()


        getSpeciesUseCase.invoke(species).fold(
            onSuccess = { species ->

                speciesList.addAll(species.map { it ->
                    Species(
                        id = it.id,
                        name = it.name,
                        classification = it.classification,
                        designation = it.designation,
                    )
                })
            },
            onFailure = {
                speciesList.add(
                    SectionError(
                        message = it.message ?: "Unknown error"
                    )
                )
            }
        )

        return speciesList
    }
}