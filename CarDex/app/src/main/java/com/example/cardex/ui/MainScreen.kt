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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cardex.R
import com.example.cardex.ui.cars.CarsListScreen
import com.example.cardex.ui.cars.CarsViewModel
import com.example.cardex.ui.selection.SelectCarScreen
import com.example.cardex.ui.selection.SelectOptionsScreen
import com.example.cardex.ui.selection.SelectViewModel

enum class CarDexScreens(@StringRes val title: Int) {
    SelectCar(title = R.string.select_car_screen),
    SelectOptions(title = R.string.select_options_screen),
    CarsList(title = R.string.cars_list_screen)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarDexApp(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val selectViewModel: SelectViewModel = viewModel()
    val carsViewModel: CarsViewModel = viewModel()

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
            //startDestination = CarDexScreens.SelectCar.name,
            startDestination = CarDexScreens.CarsList.name,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(CarDexScreens.SelectCar.name) {
                SelectCarScreen(
                    onValidateButtonClicked = { navController.navigate(CarDexScreens.SelectOptions.name) },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    selectViewModel = selectViewModel
                )
            }
            composable(CarDexScreens.SelectOptions.name) {
                SelectOptionsScreen(
                    onValidateButtonClicked = { navController.navigate(CarDexScreens.CarsList.name) },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    selectViewModel = selectViewModel
                )
            }
            composable(CarDexScreens.CarsList.name) {
                CarsListScreen(
                    carsViewModel = carsViewModel,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                )
            }
        }
    }
}