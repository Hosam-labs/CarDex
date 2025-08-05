package com.example.cardex.repository

import com.example.cardex.network.CarHttpClient
import com.example.cardex.network.CarService
import com.example.cardex.network.MakesResponse
import com.example.cardex.network.ModelsResponse

class CarRepository {

    private val carClient: CarHttpClient = CarService.carClient

    suspend fun getMakes() : MakesResponse {
        return carClient.getMakes()
    }

    suspend fun getModels(make: String) : ModelsResponse {
        return carClient.getModels(make)
    }
}

