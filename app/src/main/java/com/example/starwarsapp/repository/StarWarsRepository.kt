package com.example.starwarsapp.repository

import com.example.starwarsapp.model.StarWarsItem
import com.example.starwarsapp.network.RetrofitInstance

class StarWarsRepository {

    suspend fun getCharacters(limit: Int = 10): Result<List<StarWarsItem>> {
        return try {
            val response = RetrofitInstance.api.getCharacters(limit = limit)

            val items = response.data.map { item ->
                item.copy(category = "character")
            }

            Result.success(items)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getDroids(limit: Int = 10): Result<List<StarWarsItem>> {
        return try {
            val response = RetrofitInstance.api.getDroids(limit = limit)

            val items = response.data.map { item ->
                item.copy(category = "droid")
            }

            Result.success(items)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}