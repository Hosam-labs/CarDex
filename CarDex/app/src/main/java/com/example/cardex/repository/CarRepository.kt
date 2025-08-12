package com.example.cardex.repository

import android.content.Context
import com.example.cardex.database.CarDatabase
import com.example.cardex.network.CarHttpClient
import com.example.cardex.network.CarService
import com.example.cardex.network.MakesResponse
import com.example.cardex.network.ModelsResponse
import com.example.cardex.network.TrimsResponse

object CarRepository {

    private val carClient: CarHttpClient = CarService.carClient
    private var carDatabase: CarDatabase? = null

    fun initDatabase(context: Context) {
        if (carDatabase == null) {
            carDatabase = CarDatabase.getInstance(context)
        }
    }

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

