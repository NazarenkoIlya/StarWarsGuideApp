package com.example.starwarsguideapp.utils

fun String.extractId(): String = this.trimEnd('/').split("/").last()