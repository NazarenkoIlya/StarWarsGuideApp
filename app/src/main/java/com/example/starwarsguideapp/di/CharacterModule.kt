package com.example.starwarsguideapp.di

import com.example.starwarsguideapp.data.model.room.dao.CharacterDao
import com.example.starwarsguideapp.data.repository.CharacterRepositoryImpl
import com.example.starwarsguideapp.data.repository.DatabaseCharacterRepositoryImpl
import com.example.starwarsguideapp.data.service.CharacterService
import com.example.starwarsguideapp.domain.repository.CharacterRepository
import com.example.starwarsguideapp.domain.repository.DatabaseCharacterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CharacterModule {
    @Provides
    @Singleton
    fun provideCharacterDetailRepository(
        characterService: CharacterService
    ): CharacterRepository {
        return CharacterRepositoryImpl(
            characterService = characterService
        )
    }


    @Provides
    @Singleton
    fun provideDatabaseCharacterRepository(
        characterDao: CharacterDao
    ): DatabaseCharacterRepository {
        return DatabaseCharacterRepositoryImpl(
            characterDao = characterDao
        )
    }
}

