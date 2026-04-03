package com.example.starwarsguideapp.data.model.room.dbo

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "films")
data class FilmDbo(
    @PrimaryKey(autoGenerate = false)
    val id: Int,
    val title: String,
    val openingCrawl: String
)