package com.ortin.countries.presentation.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.ortin.countries.presentation.screen.DetailScreen
import com.ortin.countries.presentation.screen.MainScreen
import com.ortin.countries.presentation.ui.CountriesTheme

@Composable
fun MainNanGraph() {
    val navController = rememberNavController()

    CountriesTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = ScreenRoutes.MAIN_SCREEN,
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .background(Color.White),
            ) {
                composable(route = ScreenRoutes.MAIN_SCREEN) {
                    MainScreen(navController)
                }

                composable<ScreenRoutes.DetailScreen> { backStackEntry ->
                    val item: ScreenRoutes.DetailScreen = backStackEntry.toRoute()

                    DetailScreen(item, navController)
                }
            }
        }
    }
}
