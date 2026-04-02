package com.example.starwarsguideapp.data.model

import com.google.gson.annotations.SerializedName


data class CharacterListResponse(
    val count: Int,
    val next: String?,
    val prev: String?,
    val results: List<CharacterDto>
)

data class CharacterDto(
    val name: String,
    val height: String,
    val mass: String,

    @SerializedName("hair_color")
    val hairColor: String,

    @SerializedName("eye_color")
    val eyeColor: String,

    @SerializedName("birth_year")
    val birthYear: String,

    val gender: String,

    val films: List<String>,
    val species: List<String>,
    //val vehicles: List<String>,
    //val starships: List<String>,

    val url: String,
)

