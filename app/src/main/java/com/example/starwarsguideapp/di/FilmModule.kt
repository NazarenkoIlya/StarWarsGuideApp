package com.example.starwarsguideapp.di

import com.example.starwarsguideapp.data.repository.CharacterRepositoryImpl
import com.example.starwarsguideapp.data.repository.FilmRepositoryImpl
import com.example.starwarsguideapp.data.service.CharacterService
import com.example.starwarsguideapp.data.service.FilmService
import com.example.starwarsguideapp.domain.repository.CharacterRepository
import com.example.starwarsguideapp.domain.repository.FilmRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FilmModule {
    @Provides
    @Singleton
    fun provideFilmRepository(
        filmService: FilmService
    ): FilmRepository {
        return FilmRepositoryImpl(
            filmService = filmService
        )
    }

}