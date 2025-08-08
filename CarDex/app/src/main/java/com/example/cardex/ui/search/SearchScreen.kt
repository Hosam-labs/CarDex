package com.example.cardex.ui.search

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cardex.R
import com.example.cardex.network.MakeResponse

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    searchViewModel: SearchViewModel = viewModel()
) {
    val makeSuggestions = searchViewModel.makeSuggestions
    val selectedMake by searchViewModel.selectedMake
    SelectMake(
        selectedMake = selectedMake,
        onMakeChange = { query -> searchViewModel.onMakeChange(query) },
        suggestions = makeSuggestions,
    )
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
            label = { Text(stringResource(id = R.string.make)) },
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
                        .border(1.dp, Color.Gray, RoundedCornerShape(4.dp)),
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