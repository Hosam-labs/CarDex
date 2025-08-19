package com.example.cardex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.cardex.repository.CarRepository
import com.example.cardex.ui.CarDexApp
import com.example.cardex.ui.theme.CarDexTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        CarRepository.initDatabase(applicationContext)
        setContent {
            CarDexTheme {
                CarDexApp()
            }
        }
    }
}