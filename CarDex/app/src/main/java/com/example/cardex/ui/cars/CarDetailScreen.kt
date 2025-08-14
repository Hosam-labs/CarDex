package com.example.cardex.ui.cars

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CarDetailScreen(
    carsViewModel: CarsViewModel,
    modifier: Modifier = Modifier
) {
    Column {
        Text(text = "${carsViewModel.clickedCarModelId}")
    }
}