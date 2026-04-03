package com.example.starwarsguideapp.data.model.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.starwarsguideapp.data.model.room.dbo.SpeciesDbo

@Dao
interface SpeciesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSpecies(species: SpeciesDbo)

    @Query("SELECT * FROM species WHERE id = :id")
    suspend fun getSpecies(id: Int): SpeciesDbo?
}