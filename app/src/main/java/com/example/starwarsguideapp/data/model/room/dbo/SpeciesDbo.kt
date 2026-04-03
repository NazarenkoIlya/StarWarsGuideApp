package com.example.starwarsguideapp.data.model.room.dbo

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "species")
data class SpeciesDbo(
    @PrimaryKey(autoGenerate = false)
    val id: Int,
    val name: String,
    val classification: String,
    val designation: String
)