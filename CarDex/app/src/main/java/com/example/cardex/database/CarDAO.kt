package com.example.cardex.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CarDAO {

    @Query("SELECT * FROM Cars ORDER BY makeName, modelName, year DESC")
    suspend fun getAllCars() : List<Car>

    @Query("SELECT * FROM Cars WHERE modelId = :id")
    suspend fun getCarById(id: Int) : Car

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveCar(car: Car)

}