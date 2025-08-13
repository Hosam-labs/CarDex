package com.example.cardex.ui.selection

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.cardex.R
import com.example.cardex.network.ModelResponse

@Composable
fun SelectOptionsScreen(
    modifier: Modifier = Modifier,
    onAddButtonClicked: () -> Unit = {},
    selectViewModel: SelectViewModel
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
            SelectOptionMenu(
                selectedOption = selectedYears,
                onOptionChange = { yearQuery -> selectViewModel.onYearChange(yearQuery) },
                label = stringResource(id = R.string.select_year),
                options = modelYears,
                enabled = true,
                optionLabel = { it }
            )
            SelectOptionMenu(
                selectedOption = selectedTrim,
                onOptionChange = { trimModel: ModelResponse -> selectViewModel.onTrimChange(trimModel) },
                label = stringResource(id = R.string.select_trim),
                options = yearTrims,
                enabled = isYearSelected,
                optionLabel = { it.trim!! }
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
                selectViewModel.onValidateButtonClick()
            //    onAddButtonClicked()
            }
            OptionValidateButton(
                onclick = onValidateButton,
                canBeClicked = isYearSelected && isTrimSelected
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> SelectOptionMenu(
    selectedOption: String,
    onOptionChange: (T) -> Unit,
    label: String,
    options: List<T>,
    enabled: Boolean,
    optionLabel: (T) -> String,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { if (enabled) expanded = !expanded },
        modifier = modifier
    ) {
        TextField(
            value = selectedOption,
            onValueChange = {},
            readOnly = true,
            label = { Text(text = label)},
            enabled = enabled,
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .heightIn(max = 150.dp)
                .border(1.dp, Color.Gray, RoundedCornerShape(4.dp)),
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(optionLabel(option)) },
                    onClick = {
                        onOptionChange(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun EmptyStateCard(
    title: String,
    message: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = CardDefaults.elevatedShape,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Outlined.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun OptionValidateButton(
    onclick: () -> Unit,
    canBeClicked: Boolean,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onclick,
        enabled = canBeClicked,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text( text = stringResource(id = R.string.save_car))
    }
}