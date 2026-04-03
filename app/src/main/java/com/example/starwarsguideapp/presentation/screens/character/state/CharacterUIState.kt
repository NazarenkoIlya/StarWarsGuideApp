package com.example.starwarsguideapp.presentation.screens.character.state

import com.example.starwarsguideapp.common.model.ScreenState

sealed class CharacterDetailItem {

    data class BasicInfo(
        val name: String,
        val height: String,
        val mass: String,
        val birthYear: String,
        val gender: String
    ) : CharacterDetailItem()

    data class SectionHeader(
        val title: String
    ) : CharacterDetailItem()

    data class Film(
        val id: Int,
        val title: String,
        val openingCrawl: String
    ) : CharacterDetailItem()

    data class Species(
        val id: Int,
        val name: String,
        val classification: String,
        val designation: String
    ) : CharacterDetailItem()

    data class SectionError(
        val message: String
    ) : CharacterDetailItem()
}

data class CharacterUIState(
    val state: ScreenState = ScreenState.Loading,
    val items: List<CharacterDetailItem> = emptyList(),
)
