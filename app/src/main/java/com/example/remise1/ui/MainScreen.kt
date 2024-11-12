package com.example.remise1.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.remise1.R

enum class AppScreen(@StringRes val title: Int) {
    Connection(title = R.string.connection),
    HomePage(title = R.string.main_screen)
}

@Composable
fun App(
    navController: NavHostController = rememberNavController(),
    connectionViewModel: ConnectionViewModel = viewModel()
) {

    NavHost(
        navController = navController,
        startDestination = AppScreen.Connection.name,
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        composable(AppScreen.Connection.name) {
            ConnectionScreen(onValidationClick = { email ->
                connectionViewModel.validateEmail(email)

                if (connectionViewModel.isValid.value) {
                    navController.navigate(AppScreen.HomePage.name)
                }
            })
        }
        composable(AppScreen.HomePage.name) {
            HomePageScreen()
        }
    }
}