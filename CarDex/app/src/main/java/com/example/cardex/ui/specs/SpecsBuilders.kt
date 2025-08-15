package com.example.cardex.ui.specs

import com.example.cardex.database.Car

fun buildSpecCategories(car: Car): List<SpecCategory> {

    val general = listOfNotNull(
        car.trim.takeIf { it.isNotBlank() }?.let { SpecItem("Finition", it) },
        car.year.takeIf { it.isNotBlank() }?.let { SpecItem("Année", it) },
    )

    val body = listOfNotNull(
        car.body?.let { SpecItem("Carrosserie", it) },
        car.seatsCount?.let { SpecItem("Places", it.toString()) },
        car.doorsCount?.let { SpecItem("Portes", it.toString()) },
    )

    val engine = listOfNotNull(
        car.engineFuel?.let { SpecItem("Carburant", it) },
        car.enginePosition?.let { SpecItem("Position du moteur", it) },
        car.engineLiter?.let { SpecItem("Cylindrée (L)", it.toString()) },
        car.engineDisplacementCc?.let { SpecItem("Cylindrée (cm³)", it.toString()) },
        car.cylindersCount?.let { SpecItem("Nb cylindres", it.toString()) },
        car.enginePowerKw?.let { SpecItem("Puissance (kW)", it.toString()) },
        car.enginePowerHp?.let { SpecItem("Puissance (ch)", it.toString()) },
        car.engineTorqueNm?.let { SpecItem("Couple (Nm)", it.toString()) },
    )

    val performance = listOfNotNull(
        car.topSpeedKmh?.let { SpecItem("Vitesse max", "${it.toString()} km/h") },
        car.zeroTo100S?.let { SpecItem("0–100 km/h", "${it.toString()} s") },
    )

    val transmission = listOfNotNull(
        car.wheelDriveSystem?.let { SpecItem("Roues motrices", it) },
        car.transmission?.let { SpecItem("Boîte de vitesses", it) },
    )

    val dimensions = listOfNotNull(
        car.weightKg?.let { SpecItem("Poids", "${it.toString()} kg") },
        car.lengthMm?.let { SpecItem("Longueur", "${it.toString()} mm") },
        car.widthMm?.let { SpecItem("Largeur", "${it.toString()} mm") },
        car.heightMm?.let { SpecItem("Hauteur", "${it.toString()} mm") },
        car.wheelbaseMm?.let { SpecItem("Empattement", "${it.toString()} mm") },
    )

    val consumption = listOfNotNull(
        car.cityFuelLPer100?.let { SpecItem("Conso urbaine", "${it.toString()} L/100 km") },
        car.mixedFuelLPer100?.let { SpecItem("Conso mixte", "${it.toString()} L/100 km") },
        car.fuelCapacityL?.let { SpecItem("Réservoir", "${it.toString()} L") },
        car.co2GPerKm?.let { SpecItem("CO₂", "${it.toString()} g/km") },
    )

    return listOf(
        SpecCategory("Général", general),
        SpecCategory("Carrosserie", body),
        SpecCategory("Moteur", engine),
        SpecCategory("Performance", performance),
        SpecCategory("Transmission", transmission),
        SpecCategory("Dimensions & poids", dimensions),
        SpecCategory("Consommation & émissions", consumption),
    ).filter { it.items.isNotEmpty() }
}