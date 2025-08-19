package com.example.cardex.ui.cars

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cardex.R
import com.example.cardex.ui.components.CarListItem
import com.example.cardex.ui.components.EmptyStateCard

@Composable
fun CarsListScreen(
    carsViewModel: CarsViewModel,
    onCarClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cars by carsViewModel.cars.collectAsStateWithLifecycle()
    val hasNoCars = carsViewModel.hasNoCars

    Column(
        modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = stringResource(id = R.string.cars_list_screen),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(12.dp))

        if (hasNoCars) {
            EmptyStateCard(
                title = stringResource(R.string.no_cars_title),
                message = stringResource(R.string.no_cars_message),
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .fillMaxWidth(0.9f)
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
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