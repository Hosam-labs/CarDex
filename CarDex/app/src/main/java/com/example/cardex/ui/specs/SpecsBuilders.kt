package com.example.cardex.ui.specs

import com.example.cardex.R
import com.example.cardex.database.Car

fun buildSpecCategories(car: Car): List<SpecCategory> {

    val general = listOfNotNull(
        car.trim.takeIf { it.isNotBlank() }?.let { SpecItem(R.string.car_trim, it) },
        car.year.takeIf { it.isNotBlank() }?.let { SpecItem(R.string.car_year, it) },
    )

    val body = listOfNotNull(
        car.body?.let { SpecItem(R.string.car_body, it) },
        car.seatsCount?.let { SpecItem(R.string.car_seats_count, it.toString()) },
        car.doorsCount?.let { SpecItem(R.string.car_doors_count, it.toString()) },
    )

    val engine = listOfNotNull(
        car.engineFuel?.let { SpecItem(R.string.car_engine_fuel, it) },
        car.enginePosition?.let { SpecItem(R.string.car_engine_position, it) },
        car.engineLiter?.let { SpecItem(R.string.car_engine_liter, it.toString()) },
        car.engineDisplacementCc?.let { SpecItem(R.string.car_engine_displacement_cc, it.toString()) },
        car.cylindersCount?.let { SpecItem(R.string.car_cylinders_count, it.toString()) },
        car.enginePowerKw?.let { SpecItem(R.string.car_engine_power_kw, it.toString()) },
        car.enginePowerHp?.let { SpecItem(R.string.car_engine_power_hp, it.toString()) },
        car.engineTorqueNm?.let { SpecItem(R.string.car_engine_torque_nm, it.toString()) },
    )

    val performance = listOfNotNull(
        car.topSpeedKmh?.let { SpecItem(R.string.car_top_speed_kmh, "$it km/h") },
        car.zeroTo100S?.let { SpecItem(R.string.car_zero_to_100_s, "$it s") },
    )

    val transmission = listOfNotNull(
        car.wheelDriveSystem?.let { SpecItem(R.string.car_wheel_drive_system, it) },
        car.transmission?.let { SpecItem(R.string.car_transmission, it) },
    )

    val dimensions = listOfNotNull(
        car.weightKg?.let { SpecItem(R.string.car_weight_kg, "$it kg") },
        car.lengthMm?.let { SpecItem(R.string.car_length_mm, "$it mm") },
        car.widthMm?.let { SpecItem(R.string.car_width_mm, "$it mm") },
        car.heightMm?.let { SpecItem(R.string.car_height_mm, "$it mm") },
        car.wheelbaseMm?.let { SpecItem(R.string.car_wheelbase_mm, "$it mm") },
    )

    val consumption = listOfNotNull(
        car.cityFuelLPer100?.let { SpecItem(R.string.car_city_fuel_l_per_100, "$it L/100 km") },
        car.mixedFuelLPer100?.let { SpecItem(R.string.car_mixed_fuel_l_per_100, "$it L/100 km") },
        car.fuelCapacityL?.let { SpecItem(R.string.car_fuel_capacity_l, "$it L") },
        car.co2GPerKm?.let { SpecItem(R.string.car_co2_g_per_km, "$it g/km") },
    )

    return listOf(
        SpecCategory(R.string.car_category_general, general),
        SpecCategory(R.string.car_category_body, body),
        SpecCategory(R.string.car_category_engine, engine),
        SpecCategory(R.string.car_category_performance, performance),
        SpecCategory(R.string.car_category_transmission, transmission),
        SpecCategory(R.string.car_category_dimensions_weight, dimensions),
        SpecCategory(R.string.car_category_consumption_emissions, consumption),
    ).filter { it.items.isNotEmpty() }
}
