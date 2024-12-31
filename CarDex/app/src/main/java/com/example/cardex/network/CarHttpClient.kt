package com.example.cardex.network

import retrofit2.http.GET

public interface CarHttpClient {
    @GET("/api/explore/v2.1/catalog/datasets/all-vehicles-model/records")
    suspend fun getCars() : CarResponse
}