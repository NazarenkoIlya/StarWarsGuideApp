package com.example.starwarsguideapp.di

import com.example.starwarsguideapp.data.repository.CharacterRepositoryImpl
import com.example.starwarsguideapp.data.repository.SpeciesRepositoryImpl
import com.example.starwarsguideapp.data.service.CharacterService
import com.example.starwarsguideapp.data.service.SpeciesService
import com.example.starwarsguideapp.domain.repository.CharacterRepository
import com.example.starwarsguideapp.domain.repository.SpeciesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SpeciesModule {

    @Provides
    @Singleton
    fun provideSpeciesRepository(
        speciesService: SpeciesService
    ): SpeciesRepository {
        return SpeciesRepositoryImpl(
            speciesService = speciesService
        )
    }
}