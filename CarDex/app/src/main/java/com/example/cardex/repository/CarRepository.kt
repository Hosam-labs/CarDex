package com.example.cardex.repository

import com.example.cardex.network.CarHttpClient
import com.example.cardex.network.CarResponse
import com.example.cardex.network.CarService
import com.example.cardex.network.MakeResponse
import com.example.cardex.network.ModelResponse
import com.example.cardex.network.ModelsResponse
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class CarRepository {

    private val carClient: CarHttpClient = CarService.carClient

    suspend fun getMakes() {
        return carClient.getMakes()
    }

    suspend fun getModels(make: String) : ModelsResponse {
        return carClient.getModels(make)
    }
}

@OptIn(DelicateCoroutinesApi::class)
suspend fun main() {
    val repo = CarRepository()

    val job = GlobalScope.launch {
        println("Début du Thread ")
        val models = repo.getModels("mazda")
        //val models = CarService.carClient.getModels("mazda")
        println("Marques (${models.models.size}) :")

    }
    job.join()


}