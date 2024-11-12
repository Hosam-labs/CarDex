package com.example.remise1.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ViewModel : ViewModel() {
    private val _email = MutableStateFlow("")
    private val _isValid = MutableStateFlow(false)

    val email: StateFlow<String> = _email.asStateFlow()
    val isValid: StateFlow<Boolean> = _isValid.asStateFlow()

    fun onEmailChanged(newEmail: String) {
        _email.value = newEmail
        _isValid.value = android.util.Patterns.EMAIL_ADDRESS.matcher(newEmail).matches()
    }

    fun validateEmail(): Boolean {
        return _isValid.value
    }
}