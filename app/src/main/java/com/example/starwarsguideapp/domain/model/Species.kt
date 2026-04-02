package com.example.starwarsguideapp.domain.model

import com.google.gson.annotations.SerializedName

data class Species  (
    val id: Int,
    val name: String,
    val classification: String,
    val designation: String
)
