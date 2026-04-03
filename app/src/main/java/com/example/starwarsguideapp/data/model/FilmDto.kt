package com.example.starwarsguideapp.data.model

import com.google.gson.annotations.SerializedName

data class FilmDto(
    val url: String,
    val title: String,
    @SerializedName("opening_crawl")
    val openingCrawl: String
)