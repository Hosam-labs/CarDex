package com.example.cardex.ui.compare

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.cardex.R
import com.example.cardex.database.Car
import com.example.cardex.ui.components.EmptyStateCard
import com.example.cardex.ui.components.SelectOptionDropdown
import com.example.cardex.ui.specs.SpecSectionCard
import com.example.cardex.ui.specs.SpecCategory
import com.example.cardex.ui.specs.buildSpecCategories
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.Alignment
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun CarsCompareScreen(
    carsCompareViewModel: CarsCompareViewModel,
    modifier: Modifier = Modifier
) {

    val cars by carsCompareViewModel.cars.collectAsStateWithLifecycle()
    val canCompare = carsCompareViewModel.canCompare

    val leftSelectedCar by carsCompareViewModel.leftSelectedCar
    val rightSelectedCar by carsCompareViewModel.rightSelectedCar

    val optionLabel: (Car) -> String = { car ->
        "${car.make} ${car.model} - ${car.year} • ${car.trim}"
    }

    val leftCarsOptions: List<Car> = remember(cars, rightSelectedCar) {
        cars.filterNot { it.modelId == rightSelectedCar?.modelId }
    }
    val rightCarsOptions: List<Car> = remember(cars, leftSelectedCar) {
        cars.filterNot { it.modelId == leftSelectedCar?.modelId }
    }

    if (!canCompare) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            EmptyStateCard(
                title = stringResource(R.string.compare_no_possible_title),
                message = stringResource(R.string.compare_no_possible_message),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 40.dp)
                    .fillMaxWidth(0.9f)
            )
        }
    } else {
        Row(
            modifier = modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ComparePane(
                title = stringResource(id = R.string.select_left_car),
                selected = leftSelectedCar,
                options = leftCarsOptions,
                optionLabel = optionLabel,
                onSelect = carsCompareViewModel::onLeftSelectedCarChange,
                modifier = Modifier.weight(1f)
            )

            ComparePane(
                title = stringResource(id = R.string.select_right_car),
                selected = rightSelectedCar,
                options = rightCarsOptions,
                optionLabel = optionLabel,
                onSelect = carsCompareViewModel::onRightSelectedCarChange,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun ComparePane(
    title: String,
    selected: Car?,
    options: List<Car>,
    optionLabel: (Car) -> String,
    onSelect: (Car) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 4.dp, bottom = 8.dp)
        )

        SelectOptionDropdown(
            label = stringResource(id = R.string.select_car),
            selectedOption = selected?.let(optionLabel) ?: "",
            onOptionChange = onSelect,
            options = options,
            optionLabel = optionLabel,
            enabled = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        if (selected == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(id = R.string.select_car_message),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            Text(
                text = "${selected.make} • ${selected.model}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 8.dp, bottom = 8.dp)
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            val categories: List<SpecCategory> = remember(selected) {
                buildSpecCategories(selected)
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                contentPadding = PaddingValues(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = categories,
                    key = { it.titleRes }
                ) { cat ->
                    SpecSectionCard(
                        category = cat,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}