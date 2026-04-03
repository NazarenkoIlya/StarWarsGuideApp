package com.example.starwarsguideapp.data.model.room.converters

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromStringList(value: List<Int>): String {
        return if (value.isEmpty()) "" else value.joinToString(",")
    }

    @TypeConverter
    fun toStringList(value: String): List<Int> {
        return value.split(",").filter { it.isNotEmpty() }.map { it.toInt() }
    }
}