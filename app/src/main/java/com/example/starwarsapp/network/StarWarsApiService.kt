package com.example.starwarsapp.network

import com.example.starwarsapp.model.StarWarsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface StarWarsApiService {

    @GET("characters")
    suspend fun getCharacters(
        @Query("limit") limit: Int = 10,
        @Query("page") page: Int = 1
    ): StarWarsResponse

    @GET("droids")
    suspend fun getDroids(
        @Query("limit") limit: Int = 10,
        @Query("page") page: Int = 1
    ): StarWarsResponse
}