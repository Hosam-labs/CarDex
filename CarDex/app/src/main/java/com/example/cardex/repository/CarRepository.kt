package com.example.cardex.repository

import android.content.Context
import com.example.cardex.database.Car
import com.example.cardex.database.CarDatabase
import com.example.cardex.network.CarHttpClient
import com.example.cardex.network.CarService
import com.example.cardex.network.MakesResponse
import com.example.cardex.network.ModelResponse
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

    suspend fun getModel(modelId: Int?) : ModelResponse {
        val modelList = carClient.getModel(modelId)
        return modelList.first()
    }

    suspend fun getTrimsByYear(make: String, model: String, year: String) : TrimsResponse {
        return  carClient.getTrimsByYear(make, model, year)
    }

    suspend fun getCars() : List<Car> {
        carDatabase?.let { theDatabase ->
            return theDatabase.carDAO().getAllCars()
        }
        return listOf()
    }

    suspend fun getCarByModelId(modelId: Int) : Car? {
        return carDatabase?.carDAO()?.getCarByModelId(modelId)
    }

    suspend fun isModelAlreadySaved(modelId: Int?) : Boolean? {
        return carDatabase?.carDAO()?.isModelAlreadySaved(modelId)
    }

    suspend fun saveCar(car: Car) {
        carDatabase?.carDAO()?.saveCar(car)
    }
}

