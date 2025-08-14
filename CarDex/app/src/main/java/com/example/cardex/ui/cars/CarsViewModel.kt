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

    init {
        viewModelScope.launch {
            _cars.value = repository.getCars()
        }
    }
}