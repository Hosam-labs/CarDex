package com.example.cardex.network

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

object CarService {

    private const val BASE_URL = "https://www.carqueryapi.com/api/0.3/"
    val carClient : CarHttpClient

    init {
        val moshi: Moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()

        val retrofitBuilder: Retrofit.Builder = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))

        val retrofit: Retrofit = retrofitBuilder.build()

        carClient = retrofit.create(CarHttpClient::class.java)
    }

    //val loggingInterceptor = HttpLoggingInterceptor().apply {
    //    level = HttpLoggingInterceptor.Level.BASIC
    //}

    //private val okHttpClient: OkHttpClient = OkHttpClient.Builder()
    //    .addInterceptor(loggingInterceptor)
    //    .build()
}