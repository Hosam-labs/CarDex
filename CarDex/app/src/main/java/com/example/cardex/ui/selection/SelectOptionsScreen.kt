package com.example.cardex.ui.selection

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SelectOptionsScreen(
    modifier: Modifier = Modifier,
    onAddButtonClicked: () -> Unit = {},
    selectViewModel: SelectViewModel
) {
    val make by selectViewModel.selectedMake
    val model by selectViewModel.selectedModel

    Column(modifier.padding(16.dp)) {
        Text(text = "Marque : $make")
        Text(text = "Marque : $model")
    }
}