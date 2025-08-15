package com.example.cardex.ui.cars

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.cardex.R
import com.example.cardex.ui.components.CarListItem
import com.example.cardex.ui.components.EmptyStateCard

@Composable
fun CarsListScreen(
    carsViewModel: CarsViewModel,
    onCarClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cars by carsViewModel.cars
    val isCarSaved = carsViewModel.isCarSaved
    
    LaunchedEffect(Unit) {
        carsViewModel.refresh()
    }

    Column(
        Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Text(text = stringResource(id = R.string.cars_list_screen))

        if (isCarSaved) {
            EmptyStateCard(
                title = stringResource(R.string.no_cars_title),
                message = stringResource(R.string.no_cars_message)
            )
        } else {
            LazyColumn {
                items(
                    items = cars,
                    key = { it.modelId }
                ) { car ->
                    CarListItem(
                        make = car.make,
                        model = car.model,
                        year  = car.year,
                        trim  = car.trim,
                        onItemClick = {
                            carsViewModel.onCarClick(car.modelId)
                            onCarClick()
                        }
                    )
                }
            }

        }
    }
}