package com.example.cardex.ui.selection

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cardex.network.MakeResponse
import com.example.cardex.network.ModelResponse
import com.example.cardex.repository.CarRepository
import kotlinx.coroutines.launch

class SelectViewModel(
    private val repository: CarRepository = CarRepository()
) : ViewModel() {

    private val allMakes = mutableStateOf<List<MakeResponse>> (emptyList())

    private val _allModels = mutableStateOf<List<ModelResponse>> (emptyList())
    val allModels : State<List<ModelResponse>> = _allModels

    private val _selectedMake = mutableStateOf("")
    val selectedMake: State<String> = _selectedMake

    private val _selectedModel = mutableStateOf("")
    val selectedModel: State<String> = _selectedModel

    val makeSuggestions: List<MakeResponse>
        get() = if (_selectedMake.value.isBlank()) {
            allMakes.value
        } else {
            allMakes.value
                .filter{ it.make.startsWith(_selectedMake.value,true) }
        }

    val modelSuggestions: List<ModelResponse>
        get () = if (_allModels.value.isNotEmpty()) {
            _allModels.value
                .filter { it.model.startsWith(_selectedModel.value, ignoreCase = true) }
        } else {
            emptyList()
        }

    val isSelectedMakeExist: Boolean
        get() : Boolean {
            return allMakes.value.any {
                it.make == _selectedMake.value
            }
        }

    val isModelAndMakeExist : Boolean
        get() : Boolean {
            return isSelectedMakeExist && _allModels.value.any {
                it.model == _selectedModel.value
            }
        }

    init {
        viewModelScope.launch {
            allMakes.value = repository.getMakes().makes
        }
    }

    fun onMakeChange(makeSelected : String) {
        _selectedMake.value = makeSelected
        if (isSelectedMakeExist) {
            viewModelScope.launch {
                _allModels.value = repository.getModels(makeSelected).models
            }
        } else {
            _allModels.value = emptyList()
            _selectedModel.value = ""
        }
    }

    fun onModelChange(modelSelected: String) {
        _selectedModel.value = modelSelected
    }
}