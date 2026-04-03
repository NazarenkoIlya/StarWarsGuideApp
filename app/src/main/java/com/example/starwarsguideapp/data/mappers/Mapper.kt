package com.example.starwarsguideapp.data.mappers

import com.example.starwarsguideapp.data.model.CharacterDto
import com.example.starwarsguideapp.data.model.FilmDto
import com.example.starwarsguideapp.data.model.SpeciesDto
import com.example.starwarsguideapp.data.model.room.dbo.CharacterDbo
import com.example.starwarsguideapp.data.model.room.dbo.FilmDbo
import com.example.starwarsguideapp.data.model.room.dbo.SpeciesDbo
import com.example.starwarsguideapp.domain.model.CharacterDetails
import com.example.starwarsguideapp.domain.model.Film
import com.example.starwarsguideapp.domain.model.Species
import com.example.starwarsguideapp.utils.extractId


fun CharacterDto.toCharacterDetails(): CharacterDetails {
    return CharacterDetails(
        name = name,
        height = height,
        mass = mass,
        birthYear = birthYear,
        gender = gender,
        films = films.map { url -> url.extractId().toInt() },
        species = species.map { url -> url.extractId().toInt() },
        id = url.extractId().toInt(),
        hairColor = hairColor,
        eyeColor = eyeColor
    )
}

fun CharacterDbo.toCharacterDetails(): CharacterDetails {
    return CharacterDetails(
        name = name,
        height = height,
        mass = mass,
        birthYear = birthYear,
        gender = gender,
        films = films,
        species = species,
        id = id,
        hairColor = hairColor,
        eyeColor = eyeColor
    )
}

fun CharacterDetails.toCharacterDbo(): CharacterDbo {
    return CharacterDbo(
        name = name,
        height = height,
        mass = mass,
        birthYear = birthYear,
        gender = gender,
        films = films,
        species = species,
        id = id,
        hairColor = hairColor,
        eyeColor = eyeColor
    )
}

fun Film.toFilmDbo(): FilmDbo {
    return FilmDbo(
        id = id,
        title = title,
        openingCrawl = openingCrawl
    )
}

fun FilmDbo.toFilm(): Film {
    return Film(
        id = id,
        title = title,
        openingCrawl = openingCrawl
    )
}

fun SpeciesDbo.toSpecies(): Species {
    return Species(
        id = id,
        name = name,
        classification = classification,
        designation = designation
    )
}

fun Species.toSpeciesDbo(): SpeciesDbo {
    return SpeciesDbo(
        id = id,
        name = name,
        classification = classification,
        designation = designation
    )
}

fun FilmDto.toFilm(): Film {
    return Film(
        id = url.extractId().toInt(),
        title = title,
        openingCrawl = openingCrawl
    )
}


fun SpeciesDto.toSpecies(): Species {
    return Species(
        id = url.extractId().toInt(),
        name = name,
        classification = classification,
        designation = designation
    )
}