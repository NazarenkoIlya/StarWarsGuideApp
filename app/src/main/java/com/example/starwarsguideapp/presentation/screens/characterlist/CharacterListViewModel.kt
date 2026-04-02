package com.example.starwarsguideapp.presentation.screens.characterlist

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.starwarsguideapp.R
import com.example.starwarsguideapp.common.model.ScreenState
import com.example.starwarsguideapp.domain.usecase.GetCharacterListUseCase
import com.example.starwarsguideapp.manager.ResourcesManager
import com.example.starwarsguideapp.presentation.navigation.Screen
import com.example.starwarsguideapp.presentation.screens.characterlist.state.CharacterInfoItem
import com.example.starwarsguideapp.presentation.screens.characterlist.state.CharacterListUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CharacterListViewModel @Inject constructor(
    private val getCharacterListUseCase: GetCharacterListUseCase,
    private val resourcesManager: ResourcesManager
) : ViewModel() {

    private val _state = MutableStateFlow<CharacterListUIState>(CharacterListUIState())
    val state: StateFlow<CharacterListUIState> = _state
    val currentPage = 1

    init {
        compareData()
    }


    fun loadData() {
        compareData()
    }

    fun compareData() {
        viewModelScope.launch {
            _state.value = getCharacters()
        }
    }

    private suspend fun getCharacters(): CharacterListUIState {

        var state = CharacterListUIState()
        getCharacterListUseCase.invoke(currentPage)
            .onSuccess { characterList ->
                state = CharacterListUIState(
                    state = ScreenState.Success,
                    characterList = characterList.map { it ->
                        CharacterInfoItem(
                            id = it.id,
                            name = it.name,
                            info = resourcesManager.getString(
                                R.string.character_info,
                                it.height,
                                it.mass,
                                it.hairColor,
                                it.eyeColor
                            )
                        )
                    }
                )
            }.onFailure { it ->
                state = CharacterListUIState(
                    state = ScreenState.Error(it.message ?: "Unknown error")
                )
            }

        Log.d("AAAAA", "getCharacters: ${state}")
        return state
    }
}