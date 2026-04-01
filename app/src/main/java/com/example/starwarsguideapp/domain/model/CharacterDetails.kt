package com.example.starwarsguideapp.domain.model

import com.google.gson.annotations.SerializedName

data class CharacterDetails(
    val name: String,
    val height: String,
    val mass: String,

    val hairColor: String,

    val skinColor: String,

    val eyeColor: String,

    val birthYear: String,

    val gender: String,
    val homeworld: String,

    val films: List<String>,
    val species: List<String>,
    val vehicles: List<String>,
    val starships: List<String>,
)