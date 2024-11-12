package com.example.remise1.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ConnectionViewModel : ViewModel() {
    private val _isValid = MutableStateFlow(false)
    val isValid: StateFlow<Boolean> = _isValid.asStateFlow()

    fun onEmailChanged(email: String) {
        _isValid.value = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}