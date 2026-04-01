package com.example.starwarsguideapp.common.model

sealed class ScreenState {
    object Loading : ScreenState()
    object Success : ScreenState()
    data class Error(val message: String) : ScreenState()
}