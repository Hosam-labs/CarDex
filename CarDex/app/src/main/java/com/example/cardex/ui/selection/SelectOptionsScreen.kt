package com.example.cardex.ui.selection

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
        Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Text(text = stringResource(R.string.select_make) + " : $make")
        Text(text = stringResource(R.string.select_model) + " : $model")

        if (!isTrimsExist) {
            Spacer(Modifier.height(12.dp))
            EmptyStateCard(
                title = stringResource(R.string.no_trim_title),
                message = stringResource(R.string.no_trim_message)
            )
            Spacer(Modifier.height(12.dp))
        } else {
            SelectOptionDropdown(
                label = stringResource(id = R.string.select_year),
                selectedOption = selectedYears,
                onOptionChange = { yearQuery -> selectViewModel.onYearChange(yearQuery) },
                options = modelYears,
                optionLabel = { it },
                enabled = true
            )
            SelectOptionDropdown(
                label = stringResource(id = R.string.select_trim),
                selectedOption = selectedTrim,
                onOptionChange = { trimModel: ModelResponse -> selectViewModel.onTrimChange(trimModel) },
                options = yearTrims,
                optionLabel = { it.trim.orEmpty() },
                enabled = isYearSelected
            )
            Spacer(Modifier.weight(1f, fill = true))
            if (isCarAlreadySaved) {
                val color = MaterialTheme.colorScheme.error
                Text(
                    text = stringResource(R.string.car_already_saved_message),
                    color = color,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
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
                enabled = isYearSelected && isTrimSelected
            )
        }
    }
}