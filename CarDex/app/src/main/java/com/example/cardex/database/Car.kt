package com.example.cardex.database

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity
    (tableName = "Cars")
data class Car(
    @PrimaryKey
    val modelId: Int,

    val make: String,
    val model: String,
    val trim: String,
    val year: String,

    val body: String?,
    val seatsCount: Int?,
    val doorsCount: Int?,

    val enginePosition: String?,
    val engineLiter: Double?,
    val engineDisplacementCc: Int?,
    val cylindersCount: Int?,
    val enginePowerKw: Int?,
    val enginePowerHp: Int?,
    val engineTorqueNm: Int?,
    val engineFuel: String?,

    val topSpeedKmh: Int?,
    val zeroTo100S: Double?,

    val wheelDriveSystem: String?,
    val transmission: String?,

    val weightKg: Int?,
    val lengthMm: Int?,
    val widthMm: Int?,
    val heightMm: Int?,
    val wheelbaseMm: Int?,

    val cityFuelLPer100: Double?,
    val mixedFuelLPer100: Double?,
    val fuelCapacityL: Int?,
    val co2GPerKm: Int?
)
