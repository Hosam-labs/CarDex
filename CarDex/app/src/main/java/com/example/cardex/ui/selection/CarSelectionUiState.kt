package com.example.cardex.ui.selection

data class CarSelectionUiState(
    val year: Int,
    val trim: String,
    val transmission: Transmission,
    val fuelType: FuelType

)

enum class Transmission (val label : String) {
    MANUAL("Boite manuelle"),
    AUTOMATIC("Boite automatique")
}

enum class FuelType (val label : String) {
    GASOLINE("Essence"),
    DIESEL("Diesel"),
    HYBRID("Hybride"),
    ELECTRIC("Electrique")
}
