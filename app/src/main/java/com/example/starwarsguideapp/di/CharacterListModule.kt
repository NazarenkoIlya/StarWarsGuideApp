package com.example.starwarsguideapp.di

import com.example.starwarsguideapp.data.repository.CharacterListRepositoryImpl
import com.example.starwarsguideapp.data.service.CharacterListService
import com.example.starwarsguideapp.domain.repository.CharacterListRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CharacterListModule {
    @Provides
    @Singleton
    fun provideCharacterListRepository(
        characterListService: CharacterListService
    ): CharacterListRepository {
        return CharacterListRepositoryImpl(
            characterListService = characterListService
        )
    }
}