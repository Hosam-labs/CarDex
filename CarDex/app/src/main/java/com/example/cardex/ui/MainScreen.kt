package com.example.cardex.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cardex.R
import com.example.cardex.ui.selection.SelectCarScreen

enum class CarDexScreens(@StringRes val title: Int) {
    SelectCar(title = R.string.select_car_screen),
    SelectOptions(title = R.string.select_options_screen)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarDexApp(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(id = R.string.app_name)) }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = CarDexScreens.SelectCar.name,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(CarDexScreens.SelectCar.name) {
                SelectCarScreen(
                    onChooseButtonClicked = { navController.navigate(CarDexScreens.SelectOptions.name) },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )
            }
            composable(CarDexScreens.SelectOptions.name) {

            }
        }
    }
}