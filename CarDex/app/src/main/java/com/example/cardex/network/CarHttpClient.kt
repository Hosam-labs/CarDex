package com.example.cardex.network

import retrofit2.http.GET

interface CarHttpClient {

    @GET("?cmd=getMakes")
    suspend fun getMakes() : List<MakeResponse>
}