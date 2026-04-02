package com.example.starwarsguideapp.presentation.screens.character.state

import com.example.starwarsguideapp.common.model.ScreenState


//sealed interface CharacterDetailsUI


//data class Film(
//    val id: Int = 0,
//    val title: String = "",
//    val openingCrawl: String = ""
//) : CharacterDetailsUI
//
//data class Species(
//    val id: Int = 0,
//    val name: String = "",
//    val classification: String = "",
//    val designation: String = ""
//) : CharacterDetailsUI
//
//
//data class FilmsUI(
//    val films: List<Film> = emptyList(),
//    val error: String? = null
//) : CharacterDetailsUI
//
//data class SpeciesUI(
//    val species: List<Species> = emptyList(),
//    val error: String? = null
//) : CharacterDetailsUI
//
//
//data class Title(
//    val text: String
//) : CharacterDetailsUI
//
//data class InfoBase(
//    val info: String = ""
//) : CharacterDetailsUI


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
       // val section: String,  // "Films", "Species"
        val message: String
    ) : CharacterDetailItem()
}

//// UI состояние всего экрана
//data class CharacterDetailUiState(
//    //val basicInfo: BasicInfo? = null,
//    val items: List<CharacterDetailItem> = emptyList(),
//    val isLoading: Boolean = false,
//    val error: String? = null  // глобальная ошибка
//)

//data class CharacterDetailsUI(
//    val name: String = "",
//    val height: String = "",
//    val mass: String = "",
//    val birthYear: String = "",
//    val gender: String = "",
//
//    val films: FilmsUI = FilmsUI(),
//    val species: SpeciesUI = SpeciesUI(),
//
//    val title: List<String> = emptyList()
//    //val vehicles: List<String> = emptyList(),
//    //val starships: List<String> = emptyList(),
//)

data class CharacterUIState(
    val state: ScreenState = ScreenState.Loading,
    val items: List<CharacterDetailItem> = emptyList(),
)
