package com.example.starwarsguideapp.di

import android.content.Context
import androidx.room.Room
import com.example.starwarsguideapp.data.model.room.StarWarsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDataBase(
        @ApplicationContext context: Context
    ) = Room.databaseBuilder(
            context,
            StarWarsDatabase::class.java,
            "starwars.db"
        ).fallbackToDestructiveMigration()
            .build()

    @Provides
    @Singleton
    fun provideCharacterDao(db: StarWarsDatabase) = db.characterDao()

    @Provides
    @Singleton
    fun provideFilmDao(db: StarWarsDatabase) = db.filmDao()

    @Provides
    @Singleton
    fun provideSpeciesDao(db: StarWarsDatabase) = db.speciesDao()
}