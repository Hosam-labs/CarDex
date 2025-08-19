package com.example.cardex.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CompareArrows
import androidx.compose.material.icons.automirrored.outlined.CompareArrows
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.cardex.R
import com.example.cardex.ui.cars.CarDetailScreen
import com.example.cardex.ui.cars.CarsListScreen
import com.example.cardex.ui.cars.CarsViewModel
import com.example.cardex.ui.compare.CarsCompareScreen
import com.example.cardex.ui.compare.CarsCompareViewModel
import com.example.cardex.ui.selection.SelectCarScreen
import com.example.cardex.ui.selection.SelectOptionsScreen
import com.example.cardex.ui.selection.SelectViewModel

enum class CarDexScreens(@StringRes val title: Int) {
    CarSelect(title = R.string.select_car_screen),
    OptionsSelect(title = R.string.select_options_screen),
    CarsList(title = R.string.cars_list_screen),
    CarDetail(title = R.string.car_detail_screen),
    CarsCompare(title = R.string.cars_compare_screen)
}

private data class NavItem(
    val route: String,
    val startDestination: String,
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
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val selectViewModel: SelectViewModel = viewModel()
    val carsViewModel: CarsViewModel = viewModel()
    val carsCompareViewModel: CarsCompareViewModel = viewModel()

    val searchGraph = "search"
    val carsGraph = "cars"
    val carsCompareGraph = "compare"

    val navItems = listOf(
        NavItem(
            route = searchGraph,
            startDestination = CarDexScreens.CarSelect.name,
            label = stringResource(id = R.string.search_nav),
            iconFilled = Icons.Filled.Search,
            iconOutlined = Icons.Outlined.Search
        ),
        NavItem(
            route = carsGraph,
            startDestination = CarDexScreens.CarsList.name,
            label = stringResource(id = R.string.cars_nav),
            iconFilled = Icons.Filled.DirectionsCar,
            iconOutlined = Icons.Outlined.DirectionsCar
        ),
        NavItem(
            route = carsCompareGraph,
            startDestination = CarDexScreens.CarsCompare.name,
            label = stringResource(id = R.string.cars_compare_nav),
            iconFilled = Icons.AutoMirrored.Filled.CompareArrows,
            iconOutlined = Icons.AutoMirrored.Outlined.CompareArrows
        )
    )

    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(id = R.string.app_name),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
            ) {
                navItems.forEach { navItem ->
                    val selected = currentDestination
                        ?.hierarchy
                        ?.any { it.route == navItem.route } == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            if (selected) {
                                navController.popBackStack(
                                    navItem.startDestination,
                                    inclusive = false
                                )
                            } else {
                                navController.navigate(navItem.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                            }
                                launchSingleTop = true
                                restoreState = false
                                }
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (selected) navItem.iconFilled else navItem.iconOutlined,
                                contentDescription = navItem.label
                            )
                        },
                        label = {
                            Text(
                                text = navItem.label,
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            indicatorColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = searchGraph,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            navigation(
                route = searchGraph,
                startDestination = CarDexScreens.CarSelect.name
            ) {
                composable(CarDexScreens.CarSelect.name) {
                    SelectCarScreen(
                        selectViewModel = selectViewModel,
                        onValidateButtonClicked = { navController.navigate(CarDexScreens.OptionsSelect.name) },
                        modifier = Modifier
                    )
                }
                composable(CarDexScreens.OptionsSelect.name) {
                    SelectOptionsScreen(
                        selectViewModel = selectViewModel,
                        onValidateButtonClicked = {
                            navController.navigate(carsGraph) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = false
                            }
                        },
                        modifier = Modifier
                    )
                }
            }
            navigation(
                route = carsGraph,
                startDestination = CarDexScreens.CarsList.name
            ) {
                composable(CarDexScreens.CarsList.name) {
                    CarsListScreen(
                        carsViewModel = carsViewModel,
                        onCarClick = { navController.navigate(CarDexScreens.CarDetail.name) },
                        modifier = Modifier
                    )
                }
                composable(CarDexScreens.CarDetail.name) {
                    CarDetailScreen(
                        carsViewModel = carsViewModel,
                        modifier = Modifier
                    )
                }
            }
            navigation(
                route = carsCompareGraph,
                startDestination = CarDexScreens.CarsCompare.name
            ) {
                composable(CarDexScreens.CarsCompare.name) {
                    CarsCompareScreen(
                        carsCompareViewModel = carsCompareViewModel,
                        modifier = Modifier
                    )
                }
            }
        }
    }
}