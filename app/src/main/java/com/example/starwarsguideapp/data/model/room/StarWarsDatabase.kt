package com.example.starwarsguideapp.data.model.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.starwarsguideapp.data.model.room.converters.Converters
import com.example.starwarsguideapp.data.model.room.dao.CharacterDao
import com.example.starwarsguideapp.data.model.room.dao.FilmDao
import com.example.starwarsguideapp.data.model.room.dao.SpeciesDao
import com.example.starwarsguideapp.data.model.room.dbo.CharacterDbo
import com.example.starwarsguideapp.data.model.room.dbo.FilmDbo
import com.example.starwarsguideapp.data.model.room.dbo.SpeciesDbo

@Database(
    entities = [
        CharacterDbo::class,
        FilmDbo::class,
        SpeciesDbo::class,
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class StarWarsDatabase : RoomDatabase() {
    abstract fun characterDao(): CharacterDao
    abstract fun filmDao(): FilmDao
    abstract fun speciesDao(): SpeciesDao
}