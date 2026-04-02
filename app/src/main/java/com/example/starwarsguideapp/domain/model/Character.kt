package com.example.starwarsguideapp.domain.model

data class CharacterDetails(
    val id: Int,
    val name: String,
    val height: String,
    val mass: String,
    val birthYear: String,
    val gender: String,

    val films: List<Int>,
    val species: List<Int>,
    //val vehicles: List<String>,
    //val starships: List<String>,

    //val url: String,
)

data class CharacterListItem(
    val id: Int,
    val name: String,
    val height: String,
    val mass: String,
    val hairColor: String,
    val eyeColor: String,

    //val url: String,
)