package com.example.starwarsapp.model

data class StarWarsItem(
    val _id: String,
    val name: String,
    val description: String?,
    val image: String?,
    val category: String?
)