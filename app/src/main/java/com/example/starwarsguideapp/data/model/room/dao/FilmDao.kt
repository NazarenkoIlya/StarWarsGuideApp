package com.example.starwarsguideapp.data.model.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.starwarsguideapp.data.model.room.dbo.FilmDbo

@Dao
interface FilmDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFilm(film: FilmDbo)

    @Query("SELECT * FROM films WHERE id = :id")
    suspend fun getFilm(id: Int): FilmDbo?
}