package com.example.cardex.database

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity
    (
    tableName = "Cars",
    indices = [Index(
        value = ["modelId"],
        unique = true
    )]
)
data class Car(
    @PrimaryKey(autoGenerate = true)
    val modelId: String,

    val makeName: String,
    val modelName: String,
    val trim: String,
    val year: Int,
    val body: String?,

    val enginePosition: String?,
    val engineLiter: Double?,
    val engineDisplacementCc: Int?,
    val cylindersCount: Int?,
    val enginePowerKw: Int?,
    val enginePowerHp: Int?,
    val engineTorqueNm: Int?,
    val engineMaxRPM: String?,
    val engineFuel: String?,

    val topSpeedKmh: Int?,
    val zeroTo100S: Int?,

    val wheelDriveSystem: String?,
    val transmission: String?,

    val seatsCount: Int?,
    val doorsCount: Int?,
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
