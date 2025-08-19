package com.example.cardex.network

import retrofit2.http.GET
import retrofit2.http.Query

interface CarHttpClient {

    @GET("?cmd=getMakes")
    suspend fun getMakes( @Query("year") year : Int = 2005) : MakesResponse
    //suspend fun getMakes() : MakesResponse    Can sometimes return an empty body

    @GET("?cmd=getModels")
    suspend fun getModels( @Query("make") make : String) : ModelsResponse

    @GET("?cmd=getTrims")
    suspend fun getTrims( @Query("make") make : String, @Query("model") model : String) : TrimsResponse

    @GET("?cmd=getTrims")
    suspend fun getTrimsByYear(
        @Query("make") make : String,
        @Query("model") model : String,
        @Query("year") year : String) : TrimsResponse

    @GET("?cmd=getModel")
    suspend fun getModel( @Query("model") modelId: Int?) : List<ModelResponse>
}
