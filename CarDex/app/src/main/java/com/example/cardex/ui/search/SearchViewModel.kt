package com.example.cardex.ui.search

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cardex.network.MakeResponse
import com.example.cardex.network.ModelResponse
import com.example.cardex.repository.CarRepository
import kotlinx.coroutines.launch

class SearchViewModel(
    private val repository: CarRepository = CarRepository()
) : ViewModel() {

    private val allMakes = mutableStateOf<List<MakeResponse>> (emptyList())
    private val allModels = mutableStateOf<List<ModelResponse>> (emptyList())

    private val _selectedMake = mutableStateOf("")
    val selectedMake: State<String> = _selectedMake

    val makeSuggestions: List<MakeResponse>
        get() = if (_selectedMake.value.isBlank()) {
            allMakes.value
        } else {
            allMakes.value
                .filter{ it.make.startsWith(_selectedMake.value,true) }
        }

    init {
        viewModelScope.launch {
            allMakes.value = repository.getMakes().makes
        }
    }

    fun onMakeChange(makeSelected : String) {
        _selectedMake.value = makeSelected
    }

}