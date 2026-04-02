package com.example.starwarsguideapp.di

import com.example.starwarsguideapp.data.repository.CharacterRepositoryImpl
import com.example.starwarsguideapp.data.service.CharacterService
import com.example.starwarsguideapp.domain.repository.CharacterRepository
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
}

