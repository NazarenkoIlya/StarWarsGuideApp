package com.example.starwarsguideapp.domain.model

import com.google.gson.annotations.SerializedName

data class Film (
    val id: Int,
    val title: String,
    val openingCrawl: String
)