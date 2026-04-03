package com.example.starwarsguideapp.di

import com.example.starwarsguideapp.data.model.room.dao.SpeciesDao
import com.example.starwarsguideapp.data.repository.DatabaseSpeciesRepositoryImpl
import com.example.starwarsguideapp.data.repository.SpeciesRepositoryImpl
import com.example.starwarsguideapp.data.service.SpeciesService
import com.example.starwarsguideapp.domain.repository.DatabaseSpeciesRepository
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

    @Provides
    @Singleton
    fun provideDatabaseSpeciesRepository(
        speciesDao: SpeciesDao
    ): DatabaseSpeciesRepository {
        return DatabaseSpeciesRepositoryImpl(
            speciesDao = speciesDao
        )
    }
}