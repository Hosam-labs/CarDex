package com.example.cardex.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cardex.R
import com.example.cardex.ui.cars.CarDetailScreen
import com.example.cardex.ui.cars.CarsListScreen
import com.example.cardex.ui.cars.CarsViewModel
import com.example.cardex.ui.selection.SelectCarScreen
import com.example.cardex.ui.selection.SelectOptionsScreen
import com.example.cardex.ui.selection.SelectViewModel

enum class CarDexScreens(@StringRes val title: Int) {
    CarSelect(title = R.string.select_car_screen),
    OptionsSelect(title = R.string.select_options_screen),
    CarsList(title = R.string.cars_list_screen),
    CarDetail(title = R.string.car_detail_screen)
}

private data class NavItem(
    val route: String,
    val label: String,
    val iconFilled: ImageVector,
    val iconOutlined: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarDexApp(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val selectViewModel: SelectViewModel = viewModel()
    val carsViewModel: CarsViewModel = viewModel()

    val navItems = listOf(
        NavItem(
            route = CarDexScreens.CarSelect.name,
            label = stringResource(id = R.string.search_nav),
            iconFilled = Icons.Filled.Search,
            iconOutlined = Icons.Outlined.Search
        ),
        NavItem(
            route = CarDexScreens.CarsList.name,
            label = stringResource(id = R.string.cars_nav),
            iconFilled = Icons.Filled.DirectionsCar,
            iconOutlined = Icons.Outlined.DirectionsCar
        )
    )

    var selectedIndex by remember { mutableIntStateOf(0) }

    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(id = R.string.app_name)) }
            )
        },
        bottomBar = {
            NavigationBar {
                navItems.forEachIndexed { index, navItem ->
                    val isSelected = selectedIndex == index
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            if (!isSelected) {
                                selectedIndex = index
                                navController.navigate(navItem.route)
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) navItem.iconFilled else navItem.iconOutlined,
                                contentDescription = navItem.label
                            )
                        },
                        label = { Text(text = navItem.label) },
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = CarDexScreens.CarSelect.name,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(CarDexScreens.CarSelect.name) {
                SelectCarScreen(
                    selectViewModel = selectViewModel,
                    onValidateButtonClicked = { navController.navigate(CarDexScreens.OptionsSelect.name) },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )
            }
            composable(CarDexScreens.OptionsSelect.name) {
                SelectOptionsScreen(
                    selectViewModel = selectViewModel,
                    onValidateButtonClicked = {
                        navController.navigate(CarDexScreens.CarsList.name)
                        selectedIndex = 1
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )
            }
            composable(CarDexScreens.CarsList.name) {
                CarsListScreen(
                    carsViewModel = carsViewModel,
                    onCarClick = { navController.navigate(CarDexScreens.CarDetail.name) },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                )
            }
            composable(CarDexScreens.CarDetail.name) {
                CarDetailScreen(
                    carsViewModel = carsViewModel,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                )
            }
        }
    }
}