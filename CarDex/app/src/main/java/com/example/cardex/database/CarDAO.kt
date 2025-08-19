package com.example.cardex.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CarDAO {

    @Query("SELECT * FROM Cars ORDER BY make, model, year DESC")
    fun getAllCars() : Flow<List<Car>>

    @Query("SELECT * FROM Cars WHERE modelId = :id")
    suspend fun getCarByModelId(id: Int) : Car

    @Query("SELECT EXISTS(SELECT 1 FROM Cars WHERE modelId = :id)")
    suspend fun isModelAlreadySaved(id: Int?): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveCar(car: Car)

}