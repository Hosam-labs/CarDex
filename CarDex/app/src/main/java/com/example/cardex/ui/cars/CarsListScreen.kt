package com.example.cardex.ui.cars

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.cardex.R

@Composable
fun CarsListScreen(
    modifier: Modifier = Modifier,
    carsViewModel: CarsViewModel
) {
    val cars by carsViewModel.cars

    Column(
        Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Text(text = stringResource(id = R.string.cars_list_screen))
    }
}