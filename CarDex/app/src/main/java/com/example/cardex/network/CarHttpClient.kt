package com.example.cardex.network

import retrofit2.http.GET
import retrofit2.http.Query

public interface CarHttpClient {

    @GET("?cmd=getMakes")
    suspend fun getMakes( @Query("year") year : Int = 2005) : MakesResponse

    @GET("?cmd=getModels")
    suspend fun getModels( @Query("make") make : String) : ModelsResponse
}
