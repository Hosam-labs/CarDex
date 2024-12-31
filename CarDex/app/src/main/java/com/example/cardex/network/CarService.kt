package com.example.cardex.network

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

public object CarService {

    private const val baseURL = "https://public.opendatasoft.com"
    val carClient: CarHttpClient

    init {
        // create a converter JSON -> Kotlin
        val jsonConverter = MoshiConverterFactory.create()
        // create a Retrofit builder
        val retrofitBuilder: Retrofit.Builder = Retrofit.Builder()
            .addConverterFactory(jsonConverter)
            .baseUrl(baseURL)
        // create a Retrofit instance
        val retrofit: Retrofit = retrofitBuilder.build()
        // create our client
        carClient = retrofit.create(CarHttpClient::class.java)
    }
}