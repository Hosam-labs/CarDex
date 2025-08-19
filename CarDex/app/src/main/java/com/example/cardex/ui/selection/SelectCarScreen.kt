package com.example.cardex.ui.selection

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.cardex.R
import com.example.cardex.ui.components.SearchCarDropdown
import com.example.cardex.ui.components.ValidateButton

@Composable
fun SelectCarScreen(
    selectViewModel: SelectViewModel,
    onValidateButtonClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val makeSuggestions = selectViewModel.makeSuggestions
    val selectedMake by selectViewModel.selectedMake

    val modelSuggestions = selectViewModel.modelSuggestions
    val selectedModel by selectViewModel.selectedModel

    val isMakeExist = selectViewModel.isSelectedMakeExist
    val isModelAndMakeExist = selectViewModel.isModelAndMakeExist

    Column(
        modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        SearchCarDropdown(
            label = stringResource(id = R.string.select_make),
            selectedText = selectedMake,
            onTextChange = { make -> selectViewModel.onMakeChange(make) },
            suggestions = makeSuggestions,
            onOptionSelected = { make -> selectViewModel.onMakeChange(make.make) },
            optionLabel = { it.make }
        )
        SearchCarDropdown(
            label = stringResource(id = R.string.select_model),
            selectedText = selectedModel,
            onTextChange = { modelQuery -> selectViewModel.onModelChange(modelQuery) },
            suggestions = modelSuggestions,
            onOptionSelected = { model -> selectViewModel.onModelChange(model.model) },
            optionLabel = { it.model },
            enabled = isMakeExist
        )

        Spacer(Modifier.weight(1f, fill = true))

        val onValidate: () -> Unit = {
            selectViewModel.updateModelTrims()
            onValidateButtonClicked()
        }
        ValidateButton(
            text = stringResource(id = R.string.validate_car),
            onClick = onValidate,
            enabled = isModelAndMakeExist,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}