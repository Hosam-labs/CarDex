package com.example.cardex.repository

import com.example.cardex.network.CarHttpClient
import com.example.cardex.network.CarResponse
import com.example.cardex.network.CarService

class CarRepository {

    private val carClient: CarHttpClient = CarService.carClient

    suspend fun getCars(): CarResponse {
        return carClient.getCars()
    }
}