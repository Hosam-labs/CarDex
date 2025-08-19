package com.example.cardex.ui.cars

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cardex.database.Car
import com.example.cardex.repository.CarRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CarsViewModel : ViewModel() {

    private val repository = CarRepository

    private val _cars = MutableStateFlow<List<Car>> (emptyList())
    val cars: StateFlow<List<Car>> = _cars.asStateFlow()

    private var _car : Car? = null
    val car : Car? get() = _car

    val hasNoCars: Boolean
        get() = _cars.value.isEmpty()

    init {
        viewModelScope.launch {
            repository.getCars().collect { _cars.value = it }
        }
    }

    fun onCarClick(modelId: Int) {
        viewModelScope.launch {
            _car = repository.getCarByModelId(modelId)!!
        }
    }
}