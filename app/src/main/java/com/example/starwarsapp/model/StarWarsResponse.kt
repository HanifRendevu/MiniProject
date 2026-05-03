package com.example.starwarsapp.model

data class StarWarsResponse(
    val data: List<StarWarsItem> = emptyList()
)