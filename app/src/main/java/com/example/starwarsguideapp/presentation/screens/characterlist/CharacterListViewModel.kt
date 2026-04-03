package com.example.starwarsguideapp.presentation.screens.characterlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsguideapp.R
import com.example.starwarsguideapp.common.model.ScreenState
import com.example.starwarsguideapp.common.model.ScreenState.*
import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.model.PageLoadingResult
import com.example.starwarsguideapp.domain.usecase.GetCharacterListUseCase
import com.example.starwarsguideapp.domain.usecase.GetSearchCharactersUseCase
import com.example.starwarsguideapp.manager.ResourcesManager
import com.example.starwarsguideapp.presentation.screens.characterlist.state.CharacterInfoItem
import com.example.starwarsguideapp.presentation.screens.characterlist.state.CharacterListUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CharacterListViewModel @Inject constructor(
    private val getCharacterListUseCase: GetCharacterListUseCase,
    private val resourcesManager: ResourcesManager,
    private val getSearchCharactersUseCase: GetSearchCharactersUseCase

) : ViewModel() {

    private val _state = MutableStateFlow<CharacterListUIState>(CharacterListUIState())
    val state: StateFlow<CharacterListUIState> = _state

    private var currentPage = 1
    private var isLoadingMore = false
    private var hasMoreData = true
    private var currentSearchQuery = ""

    init {
        loadFirstPage()
    }


    fun searchCharacter(search: String) {

        currentSearchQuery = search

        if (search.isEmpty()) {
            loadFirstPage()
            return
        }


        _state.update {
            it.copy(
                isSearching = true,
                state = ScreenState.Loading,
                characterList = emptyList()
            )
        }

        viewModelScope.launch {
            getSearchCharactersUseCase.invoke(search).fold(
                onSuccess = { characterList ->
                    _state.update {
                        it.copy(
                            state = ScreenState.Success,
                            characterList = characterList.map { character ->
                                CharacterInfoItem(
                                    id = character.id,
                                    name = character.name,
                                    info = resourcesManager.getString(
                                        R.string.character_info,
                                        character.height,
                                        character.mass,
                                        character.hairColor,
                                        character.eyeColor
                                    )
                                )
                            },
                            isSearching = false
                        )
                    }
                },
                onFailure = { exception ->
                    _state.update {
                        it.copy(
                            state = ScreenState.Error(exception.message ?: "Unknown error"),
                            isSearching = false
                        )
                    }
                }
            )
        }
    }

    fun loadFirstPage() {
        currentPage = 1
        hasMoreData = true
        isLoadingMore = false
        currentSearchQuery = ""

        _state.update {
            it.copy(
                state = Loading,
                characterList = emptyList(),
            )
        }

        loadCharacters()
    }

    fun loadNextPage() {
        if (currentSearchQuery.isNotEmpty() || isLoadingMore || !hasMoreData) {
            return
        }

        isLoadingMore = true
        loadCharacters()
    }

    private fun loadCharacters() {

        viewModelScope.launch {
            getCharacterListUseCase(currentPage).collect { result ->
                when (result) {
                    is PageLoadingResult.Success -> {
                        val newList = if (currentPage == 1) {
                            result.characters.mapToInfoItem()
                        } else {
                            _state.value.characterList + result.characters.mapToInfoItem()
                        }.distinctBy { it.id }

                        _state.update {
                            it.copy(
                                state = Success,
                                characterList = newList,
                                isLoadingNewPage = false
                            )
                        }
                        currentPage++
                        isLoadingMore = false
                    }

                    is PageLoadingResult.Error -> {
                        if (_state.value.characterList.isEmpty()) {
                            _state.update {
                                it.copy(
                                    state = Error(result.message),
                                    isLoadingNewPage = false
                                )
                            }
                        }
                        isLoadingMore = false
                    }

                    PageLoadingResult.NoMoreData -> {
                        hasMoreData = false
                        isLoadingMore = false

                    }

                    PageLoadingResult.Loading -> _state.update {
                        it.copy(
                            isLoadingNewPage = true
                        )
                    }
                }
            }
        }
    }

    private fun List<CharacterDetails>.mapToInfoItem(): List<CharacterInfoItem> {
        return this.map { character ->
            CharacterInfoItem(
                id = character.id,
                name = character.name,
                info = resourcesManager.getString(
                    R.string.character_info,
                    character.height,
                    character.mass,
                    character.hairColor,
                    character.eyeColor
                )
            )
        }
    }

}
