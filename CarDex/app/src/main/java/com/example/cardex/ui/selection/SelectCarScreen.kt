package com.example.cardex.ui.selection

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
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
import com.example.cardex.network.MakeResponse
import com.example.cardex.network.ModelResponse

@Composable
fun SelectCarScreen(
    modifier: Modifier = Modifier,
    onValidateButtonClicked: () -> Unit = {},
    selectViewModel: SelectViewModel
) {
    val makeSuggestions = selectViewModel.makeSuggestions
    val selectedMake by selectViewModel.selectedMake

    val modelSuggestions = selectViewModel.modelSuggestions
    val selectedModel by selectViewModel.selectedModel

    val isMakeExist = selectViewModel.isSelectedMakeExist
    val isModelAndMakeExist = selectViewModel.isModelAndMakeExist

    Column(
        Modifier
            .fillMaxWidth()
            .padding(16.dp)) {
        SelectMake(
            selectedMake = selectedMake,
            onMakeChange = { makeQuery -> selectViewModel.onMakeChange(makeQuery) },
            suggestions = makeSuggestions,
        )
        SelectModel(
            selectedModel = selectedModel,
            onModelChange = { modelQuery -> selectViewModel.onModelChange(modelQuery) },
            isMakeExist = isMakeExist,
            models = modelSuggestions,
        )
        Spacer(Modifier.weight(1f, fill = true))

        val onValidate: () -> Unit = {
            selectViewModel.updateModelTrims()
            onValidateButtonClicked()
        }
        CarValidateButton(
            onclick = onValidate,
            isMakeAndModelExist = isModelAndMakeExist
        )
    }
}

@Composable
fun SelectMake(
    selectedMake: String,
    onMakeChange: (String) -> Unit,
    suggestions: List<MakeResponse>,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(
            value = selectedMake,
            onValueChange = {
                onMakeChange(it)
                if (!expanded) expanded = true
            },
            label = { Text(stringResource(id = R.string.select_make)) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth(),
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    modifier = Modifier.clickable { expanded = !expanded }
                )
            }
        )
        Box(modifier = modifier.fillMaxWidth()) {
            if (expanded) {
                Card(
                    modifier = Modifier
                        .heightIn(max = 200.dp)
                        .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
                ) {
                    LazyColumn {
                        items(suggestions) { make ->
                            Text(
                                text = make.make,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onMakeChange(make.make)
                                        expanded = false
                                    }
                                    .padding(12.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SelectModel(
    selectedModel: String,
    onModelChange: (String) -> Unit,
    models: List<ModelResponse>,
    isMakeExist: Boolean,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(
            value = selectedModel,
            onValueChange = {
                onModelChange(it)
                if (!expanded) expanded = true
            },
            label = { Text(stringResource(id = R.string.select_model)) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth(),
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    modifier = Modifier.clickable { expanded = !expanded }
                )
            },
            enabled = isMakeExist
        )
        Box(modifier = modifier.fillMaxWidth()) {
            if (expanded) {
                Card(
                    modifier = Modifier
                        .heightIn(max = 200.dp)
                        .border(1.dp, Color.Gray, RoundedCornerShape(4.dp)),
                ) {
                    LazyColumn {
                        items(models) { model ->
                            Text(
                                text = model.model,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onModelChange(model.model)
                                        expanded = false
                                    }
                                    .padding(12.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CarValidateButton(
    onclick: () -> Unit,
    isMakeAndModelExist: Boolean,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onclick,
        enabled = isMakeAndModelExist,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text( text = stringResource(id = R.string.validate_car))
    }
}