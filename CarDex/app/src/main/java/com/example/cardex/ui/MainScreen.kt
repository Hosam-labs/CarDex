package com.example.cardex.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cardex.R

enum class CarDexScreen(@StringRes val title: Int) {
    Search(title = R.string.search)
}

@Composable
fun CarDexApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = CarDexScreen.Search,
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        composable(CarDexScreen.Search.name) {

        }
    }
}