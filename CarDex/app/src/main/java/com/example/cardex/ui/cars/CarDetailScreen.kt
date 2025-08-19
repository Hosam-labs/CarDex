package com.example.cardex.ui.cars

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cardex.ui.components.SpecSectionCard
import com.example.cardex.ui.specs.SpecCategory
import com.example.cardex.ui.specs.buildSpecCategories

@SuppressLint("RememberReturnType")
@Composable
fun CarDetailScreen(
    carsViewModel: CarsViewModel,
    modifier: Modifier = Modifier
) {
    val car = carsViewModel.car ?: run {
        return
    }

    val categories: List<SpecCategory> = rememberSaveable(car) { buildSpecCategories(car) }

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp)
    ) {
        // Titre (header)
        item(key = "title") {
            Text(
                text = "${car.make} ${car.model}",
                style = MaterialTheme.typography.headlineSmall
            )
        }
        items(
            items = categories,
            key = { it.titleRes }
        ) { cat ->
            SpecSectionCard(category = cat)
        }
    }
}
