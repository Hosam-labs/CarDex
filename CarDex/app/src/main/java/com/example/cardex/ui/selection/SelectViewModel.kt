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
    private val allModels = mutableStateOf<List<ModelResponse>> (emptyList())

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
        get () = if (allModels.value.isNotEmpty()) {
            allModels.value
                .filter { it.model.startsWith(_selectedModel.value, ignoreCase = true) }
        } else {
            emptyList()
        }

    private var modelTrims: List<ModelResponse> = emptyList()

    private val _modelYears: MutableList<String> = mutableListOf()
    val modelYears: List<String> get() = _modelYears

    private val _selectedYear = mutableStateOf("")
    val selectedYear: State<String> = _selectedYear

    private val _selectedTrim = mutableStateOf("")
    val selectedTrim: State<String> = _selectedTrim

    private val _yearTrims: MutableList<String> = mutableListOf()
    val yearTrims: List<String> get() = _yearTrims

    val isSelectedMakeExist: Boolean
        get() : Boolean {
            return allMakes.value.any {
                it.make == _selectedMake.value
            }
        }

    val isModelAndMakeExist : Boolean
        get() : Boolean {
            return isSelectedMakeExist && allModels.value.any {
                it.model == _selectedModel.value
            }
        }

    val isTrimsExist : Boolean
        get() = modelTrims.isNotEmpty()

    val isYearSelected : Boolean
        get() = _selectedYear.value.isNotBlank()

    val isTrimSelected : Boolean
        get() = _selectedTrim.value.isNotBlank()

    init {
        viewModelScope.launch {
            allMakes.value = repository.getMakes().makes
        }
    }

    fun onMakeChange(selectedMake : String) {
        _selectedMake.value = selectedMake
        if (isSelectedMakeExist) {
            viewModelScope.launch {
                allModels.value = repository.getModels(selectedMake).models
            }
        } else {
            allModels.value = emptyList()
            _selectedModel.value = ""
        }
    }

    fun onModelChange(selectedModel: String) {
        _selectedModel.value = selectedModel
    }

    fun onYearChange(selectedYear: String) {
        _selectedYear.value = selectedYear
        _selectedTrim.value = ""
        _yearTrims.clear()
        viewModelScope.launch {
            repository.getTrimsByYear(_selectedMake.value,
                _selectedModel.value,
                _selectedYear.value
            ).trims.forEach {
                if (it.trim != null) {
                    _yearTrims.add(it.trim)
                }
            }
        }
    }

    fun onTrimChange(selectedTrim: String) {
        _selectedTrim.value = selectedTrim
    }

    fun updateModelTrims() {
        viewModelScope.launch {
            modelTrims = repository.getTrims(_selectedMake.value, _selectedModel.value).trims
            _selectedTrim.value = ""
            updateModelYears()
        }
    }

    private fun updateModelYears() {
        _selectedYear.value = ""
        _modelYears.clear()
        modelTrims.forEach{
            if (it.year != null && it.trim != null && !_modelYears.contains(it.year)) {
                _modelYears.add(it.year)
            }
        }
    }
}