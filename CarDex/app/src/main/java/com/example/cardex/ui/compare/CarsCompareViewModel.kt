package com.example.cardex.ui.compare

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cardex.database.Car
import com.example.cardex.repository.CarRepository
import kotlinx.coroutines.launch

class CarsCompareViewModel : ViewModel() {

    private val repository = CarRepository

    private val _cars = mutableStateOf<List<Car>>(emptyList())
    val cars: State<List<Car>> = _cars

    private val _leftSelectedCar = mutableStateOf<Car?>(null)
    val leftSelectedCar: State<Car?> = _leftSelectedCar

    private val _rightSelectedCar = mutableStateOf<Car?>(null)
    val rightSelectedCar: State<Car?> = _rightSelectedCar

    val canCompare : Boolean
        get() = _cars.value.size > 1

    init {
        viewModelScope.launch {
            _cars.value = repository.getCars()
        }
    }

    fun carOptionLabel(car: Car) : String {
        return "${car.make} ${car.model} - ${car.year} • ${car.trim}"
    }

    fun onLeftSelectedCarChange(selectedCar: Car) {
        _leftSelectedCar.value = selectedCar
    }

    fun onRightSelectedCarChange(selectedCar: Car) {
        _rightSelectedCar.value = selectedCar
    }
}