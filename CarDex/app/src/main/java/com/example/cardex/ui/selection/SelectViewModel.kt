package com.example.cardex.ui.selection

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cardex.database.Car
import com.example.cardex.network.MakeResponse
import com.example.cardex.network.ModelResponse
import com.example.cardex.repository.CarRepository
import kotlinx.coroutines.launch

class SelectViewModel : ViewModel() {

    private val repository = CarRepository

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

    private val _modelYears = mutableStateListOf<String>()
    val modelYears: List<String> = _modelYears

    private val _yearTrims = mutableStateListOf<ModelResponse>()
    val yearTrims: List<ModelResponse> = _yearTrims

    private val _selectedYear = mutableStateOf("")
    val selectedYear: State<String> = _selectedYear

    private val _selectedTrim = mutableStateOf("")
    val selectedTrim: State<String> = _selectedTrim

    private var modelId: Int? = null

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

    private val _isCarAlreadySaved = mutableStateOf(false)
    val isCarAlreadySaved: State<Boolean> = _isCarAlreadySaved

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
        modelId = null
        _yearTrims.clear()
        _isCarAlreadySaved.value = false

        _yearTrims.addAll(modelTrims.filter { it.year == selectedYear })
//        viewModelScope.launch {
//            _yearTrims.addAll( repository.getTrimsByYear(
//                _selectedMake.value,
//                _selectedModel.value,
//                _selectedYear.value
//            ).trims.filter { !it.trim.isNullOrBlank() } )
//        }
    }

    fun onTrimChange(modelTrim: ModelResponse) {
        modelId = modelTrim.modelId
        _selectedTrim.value = modelTrim.trim.orEmpty()
        _isCarAlreadySaved.value = false
    }

    fun onValidateButtonClick(onValidateButtonClick: () -> Unit) {
        viewModelScope.launch {
            if (repository.isModelAlreadySaved(modelId) == true) {
                _isCarAlreadySaved.value = true
            } else {
                val model = repository.getModel(modelId = modelId)

                val car = Car(
                    modelId = modelId!!,
                    make = _selectedMake.value,
                    model = _selectedModel.value,
                    year = _selectedYear.value,
                    trim = _selectedTrim.value,
                    body = model.body,
                    enginePosition = model.enginePosition,
                    engineLiter = model.engineLiter,
                    engineDisplacementCc = model.engineDisplacementCc,
                    cylindersCount = model.cylindersCount,
                    enginePowerKw = model.enginePowerKw,
                    enginePowerHp = model.enginePowerHp,
                    engineTorqueNm = model.engineTorqueNm,
                    engineFuel = model.engineFuel,
                    zeroTo100S = model.zeroTo100S,
                    topSpeedKmh = model.topSpeedKmh,
                    wheelDriveSystem = model.wheelDriveSystem,
                    transmission = model.transmission,
                    seatsCount = model.seatsCount,
                    doorsCount = model.doorsCount,
                    weightKg = model.weightKg,
                    lengthMm = model.lengthMm,
                    widthMm = model.widthMm,
                    heightMm = model.heightMm,
                    wheelbaseMm = model.wheelbaseMm,
                    cityFuelLPer100 = model.cityFuelLPer100,
                    mixedFuelLPer100 = model.mixedFuelLPer100,
                    fuelCapacityL = model.fuelCapacityL,
                    co2GPerKm = model.co2GPerKm
                )
                repository.saveCar(car)
                _isCarAlreadySaved.value = false
                onValidateButtonClick()
            }
        }
    }

    fun updateModelTrims() {
        _selectedTrim.value = ""
        _selectedYear.value = ""
        _modelYears.clear()
        _isCarAlreadySaved.value = false
        //modelTrims = emptyList()

        viewModelScope.launch {
            modelTrims = repository.getTrims(_selectedMake.value, _selectedModel.value).trims
                .filter { !it.year.isNullOrBlank() && !it.trim.isNullOrBlank() }
            updateModelYears()
        }
    }

    private fun updateModelYears() {
        modelTrims.forEach{
            if (!_modelYears.contains(it.year)) {
                _modelYears.add(it.year!!)
            }
        }
    }
}