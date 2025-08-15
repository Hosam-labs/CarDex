package com.example.cardex.ui.cars

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cardex.database.Car
import com.example.cardex.repository.CarRepository
import kotlinx.coroutines.launch

class CarsViewModel : ViewModel() {

    private val repository = CarRepository

    private val _cars = mutableStateOf<List<Car>> (emptyList())
    val cars : State<List<Car>> = _cars

    private var _clickedCarModelId: Int = 0
    val clickedCarModelId: Int get() = _clickedCarModelId

    private var _car : Car? = null
    val car : Car? get() = _car

    val isCarSaved: Boolean
        get() = _cars.value.isEmpty()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _cars.value = repository.getCars()
        }
    }

    fun onCarClick(modelId: Int) {
        _clickedCarModelId = modelId
        viewModelScope.launch {
            _car = repository.getCarByModelId(modelId)!!
        }
    }
}