package com.example.cardex.ui.selection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.cardex.R
import com.example.cardex.network.ModelResponse
import com.example.cardex.ui.components.EmptyStateCard
import com.example.cardex.ui.components.SelectOptionDropdown
import com.example.cardex.ui.components.ValidateButton

@Composable
fun SelectOptionsScreen(
    selectViewModel: SelectViewModel,
    onValidateButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val make by selectViewModel.selectedMake
    val model by selectViewModel.selectedModel

    val isTrimsExist = selectViewModel.isTrimsExist

    val modelYears = selectViewModel.modelYears
    val selectedYears by selectViewModel.selectedYear
    val isYearSelected = selectViewModel.isYearSelected

    val selectedTrim by selectViewModel.selectedTrim
    val isTrimSelected = selectViewModel.isTrimSelected
    val yearTrims = selectViewModel.yearTrims

    val isCarAlreadySaved by selectViewModel.isCarAlreadySaved

    Column(
        modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = "$make • $model",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(40.dp))

        if (!isTrimsExist) {
            EmptyStateCard(
                title = stringResource(R.string.no_trim_title),
                message = stringResource(R.string.no_trim_message),
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .fillMaxWidth(0.9f)
            )
        } else {
            Row(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .fillMaxWidth(0.95f),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SelectOptionDropdown(
                    label = stringResource(id = R.string.select_year),
                    selectedOption = selectedYears,
                    onOptionChange = { yearQuery -> selectViewModel.onYearChange(yearQuery) },
                    options = modelYears,
                    optionLabel = { it },
                    enabled = true,
                    modifier = Modifier.weight(1f)
                )

                SelectOptionDropdown(
                    label = stringResource(id = R.string.select_trim),
                    selectedOption = selectedTrim,
                    onOptionChange = { trimModel: ModelResponse -> selectViewModel.onTrimChange(trimModel) },
                    options = yearTrims,
                    optionLabel = { it.trim.orEmpty() },
                    enabled = isYearSelected,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.weight(1f, fill = true))

            if (isCarAlreadySaved) {
                Text(
                    text = stringResource(R.string.car_already_saved_message),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .align(Alignment.CenterHorizontally)
                        .fillMaxWidth(0.95f)
                )
            }

            val onValidateButton : () -> Unit = {
                selectViewModel.onValidateButtonClick(
                    onValidateButtonClicked
                )
            }
            ValidateButton(
                text = stringResource(id = R.string.save_car),
                onClick = onValidateButton,
                enabled = isYearSelected && isTrimSelected,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}