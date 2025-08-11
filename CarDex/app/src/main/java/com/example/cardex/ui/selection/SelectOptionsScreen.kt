package com.example.cardex.ui.selection

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.cardex.R

@Composable
fun SelectOptionsScreen(
    modifier: Modifier = Modifier,
    onAddButtonClicked: () -> Unit = {},
    selectViewModel: SelectViewModel
) {
    val make by selectViewModel.selectedMake
    val model by selectViewModel.selectedModel

    val modelYears = selectViewModel.modelYears
    val selectedYears by selectViewModel.selectedYear
    val isYearSelected = selectViewModel.isYearSelected

    val selectedTrim by selectViewModel.selectedTrim
    val yearTrims = selectViewModel.yearTrims

    Column(modifier.padding(16.dp)) {
        Text(text = "Marque : $make")
        Text(text = "Marque : $model")

        SelectOptionMenu(
            selectedOption = selectedYears,
            onOptionChange = { yearQuery -> selectViewModel.onYearChange(yearQuery) },
            label = stringResource(id = R.string.select_year),
            options = modelYears,
            enabled = true
        )
        
        SelectOptionMenu(
            selectedOption = selectedTrim,
            onOptionChange = { trimQuery -> selectViewModel.onTrimChange(trimQuery) },
            label = stringResource(id = R.string.select_trim),
            options = yearTrims,
            enabled = isYearSelected
        )
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectOptionMenu(
    selectedOption: String,
    onOptionChange: (String) -> Unit,
    label: String,
    options: List<String>,
    enabled: Boolean,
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
                    text = { Text(option) },
                    onClick = {
                        onOptionChange(option)
                        expanded = false
                    }
                )
            }
        }
    }
}