package com.example.starwarsguideapp.data.model.room.dbo

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "character")
data class CharacterDbo(
    @PrimaryKey(autoGenerate = false)
    val id: Int,
    val name: String,
    val height: String,
    val mass: String,
    val hairColor: String,
    val eyeColor: String,
    val birthYear: String,
    val gender: String,
    val films: List<Int> = emptyList(),
    val species: List<Int> = emptyList(),
)