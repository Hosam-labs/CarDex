package com.example.cardex.ui.specs

import com.example.cardex.database.Car

data class SpecItem(
    val label: String,
    val value: String
)

data class SpecCategory(
    val title: String,
    val items: List<SpecItem>
)