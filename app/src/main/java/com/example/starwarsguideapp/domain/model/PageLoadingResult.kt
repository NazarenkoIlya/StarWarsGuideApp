package com.example.starwarsguideapp.domain.model

sealed class PageLoadingResult {
    object Loading : PageLoadingResult()
    data class Success(
        val characters: List<CharacterDetails>,
    ) : PageLoadingResult()

    data class Error(val message: String) : PageLoadingResult()
    object NoMoreData : PageLoadingResult()
}
