package com.example.starwarsguideapp.domain.model

data class CharacterDetails(
    val id: Int,
    val name: String,
    val height: String,
    val mass: String,
    val hairColor: String,
    val eyeColor: String,
    val birthYear: String,
    val gender: String,
    val films: List<Int>,
    val species: List<Int>,
)

fun CharacterDetails.toCharacterListItem(): CharacterListItem {
    return CharacterListItem(
        id = id,
        name = name,
        height = height,
        mass = mass,
        hairColor = hairColor,
        eyeColor = eyeColor
    )
}

data class CharacterListItem(
    val id: Int,
    val name: String,
    val height: String,
    val mass: String,
    val hairColor: String,
    val eyeColor: String,
)