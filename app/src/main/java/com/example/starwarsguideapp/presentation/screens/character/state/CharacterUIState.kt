package com.example.starwarsguideapp.presentation.screens.character.state

import com.example.starwarsguideapp.common.model.ScreenState



data class InfoItem(
    val label: String = "Label",
    val value: String = "Value"
)

data class CharacterDetail(
    val name: String? = null
)

data class CharacterUIState(
    val state: ScreenState = ScreenState.Loading,
    val characterDetail: CharacterDetail = CharacterDetail()
)
