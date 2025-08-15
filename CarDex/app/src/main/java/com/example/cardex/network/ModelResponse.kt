package com.example.cardex.network

import com.squareup.moshi.Json

data class ModelResponse(
    @Json(name = "model_id") val modelId: Int?,

    @Json(name = "model_name") val model: String,
    @Json(name = "model_make_id") val make: String,
    @Json(name = "model_trim") val trim: String?,
    @Json(name = "model_year") val year: String?,

    @Json(name = "model_body") val body: String?,
    @Json(name = "model_seats") val seatsCount: Int?,
    @Json(name = "model_doors") val doorsCount: Int?,

    @Json(name = "model_engine_position") val enginePosition: String?,
    @Json(name = "model_engine_l") val engineLiter: Double?,
    @Json(name = "model_engine_cc") val engineDisplacementCc: Int?,
    @Json(name = "model_engine_cyl") val cylindersCount: Int?,
    @Json(name = "model_engine_power_kw") val enginePowerKw: Int?,
    @Json(name = "model_engine_power_ps") val enginePowerHp: Int?,
    @Json(name = "model_engine_torque_nm") val engineTorqueNm: Int?,
    @Json(name = "model_engine_fuel") val engineFuel: String?,

    @Json(name = "model_top_speed_kph") val topSpeedKmh: Int?,
    @Json(name = "model_0_to_100_kph") val zeroTo100S: Double?,

    @Json(name = "model_drive") val wheelDriveSystem: String?,
    @Json(name = "model_transmission_type") val transmission: String?,

    @Json(name = "model_weight_kg") val weightKg: Int?,
    @Json(name = "model_length_mm") val lengthMm: Int?,
    @Json(name = "model_width_mm") val widthMm: Int?,
    @Json(name = "model_height_mm") val heightMm: Int?,
    @Json(name = "model_wheelbase_mm") val wheelbaseMm: Int?,

    @Json(name = "model_lkm_city") val cityFuelLPer100: Double?,
    @Json(name = "model_lkm_mixed") val mixedFuelLPer100: Double?,
    @Json(name = "model_fuel_cap_l") val fuelCapacityL: Int?,
    @Json(name = "model_co2") val co2GPerKm: Int?
)
