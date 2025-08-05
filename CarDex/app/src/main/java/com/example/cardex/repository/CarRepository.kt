package com.example.cardex.repository

import com.example.cardex.network.CarHttpClient
import com.example.cardex.network.CarResponse
import com.example.cardex.network.CarService
import com.example.cardex.network.MakeResponse

class CarRepository {

    private val carClient: CarHttpClient = CarService.carClient

    suspend fun getMakes(): List<MakeResponse> {
        return carClient.getMakes()
    }
}