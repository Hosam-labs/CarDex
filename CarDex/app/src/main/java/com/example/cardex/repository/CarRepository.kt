package com.example.cardex.repository

import com.example.cardex.network.CarHttpClient
import com.example.cardex.network.CarService
import com.example.cardex.network.MakesResponse
import com.example.cardex.network.ModelResponse
import com.example.cardex.network.ModelsResponse
import com.example.cardex.network.TrimsResponse

class CarRepository {

    private val carClient: CarHttpClient = CarService.carClient

    suspend fun getMakes() : MakesResponse {
        return carClient.getMakes()
    }

    suspend fun getModels(make: String) : ModelsResponse {
        return carClient.getModels(make)
    }

    suspend fun getTrims(make: String, model: String) : TrimsResponse {
        return  carClient.getTrims(make, model)
    }

    suspend fun getTrimsByYear(make: String, model: String, year: String) : TrimsResponse {
        return  carClient.getTrimsByYear(make, model, year)
    }
}

