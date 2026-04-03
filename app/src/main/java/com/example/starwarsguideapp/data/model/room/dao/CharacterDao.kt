package com.example.starwarsguideapp.data.model.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.starwarsguideapp.data.model.room.dbo.CharacterDbo

@Dao
interface CharacterDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacter(character: CharacterDbo)

    @Query("SELECT * FROM character")
    suspend fun getAllCharacters(): List<CharacterDbo>

    @Query("SELECT * FROM character WHERE id = :id")
    suspend fun getCharacter(id: Int): CharacterDbo?

    @Query("SELECT * FROM character WHERE name LIKE '%' || :query || '%' COLLATE NOCASE")
    suspend fun searchCharactersByName(query: String): List<CharacterDbo>

}