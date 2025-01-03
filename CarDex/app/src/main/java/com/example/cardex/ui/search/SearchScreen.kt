package com.example.cardex.ui.search

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Query
import com.example.cardex.R

@Composable
fun SearchScreen(searchViewModel: SearchViewModel = viewModel()) {
    val searchQuery = searchViewModel.searchQuery.collectAsState().value

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        SearchBar(
            query = searchQuery, onQueryChange = { searchViewModel.onSearchQueryChanged(it) }
        )
        Spacer(modifier = Modifier.height(16.dp))

            
    }
}

@Composable
fun SearchBar(query: String, onQueryChange: (String) -> Unit) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        label = { R.string.search_bar },
        modifier = Modifier.fillMaxWidth()
    )
}
