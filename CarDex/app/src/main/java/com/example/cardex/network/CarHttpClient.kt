package com.example.cardex.network

import retrofit2.http.GET
import retrofit2.http.Query

interface CarHttpClient {

    @GET("?cmd=getMakes")
    suspend fun getMakes() : List<MakeResponse>

    @GET("?cmd=getModels")
    suspend fun getModels( @Query("make") make : String) : List<ModelResponse>
}
