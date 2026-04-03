package com.example.starwarsguideapp.presentation.screens.characterlist.state

import com.example.starwarsguideapp.common.model.ScreenState

data class CharacterInfoItem(
    val id: Int = 0,
    val name: String = "Label",
    val info: String = "Value"
)

data class CharacterListUIState(
    val state: ScreenState = ScreenState.Loading,
    val characterList: List<CharacterInfoItem> = emptyList(),
    val isLoadingNewPage: Boolean = false,
    val isSearching: Boolean = false
)