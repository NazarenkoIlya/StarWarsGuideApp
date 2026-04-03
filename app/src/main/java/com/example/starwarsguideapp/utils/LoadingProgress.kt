package com.example.starwarsguideapp.utils

import com.example.starwarsguideapp.domain.model.CharacterDetails

sealed class LoadingProgress {
    object Idle : LoadingProgress()
    object Loading : LoadingProgress()
    data class Progress(val loaded: Int, val total: Int) : LoadingProgress()
    data class Success(val characters: List<CharacterDetails>) : LoadingProgress()
    data class Error(val message: String) : LoadingProgress()
}