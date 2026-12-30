package com.example.pw_04_14.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pw_04_14.screens.PlantDetailsScreen
import com.example.pw_04_14.screens.PlantListScreen
import com.example.pw_04_14.viewmodel.PlantViewModel

@Composable
fun AppNavHost(navController: NavHostController, modifier: Modifier = Modifier) {
    val viewModel: PlantViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.PlantList.route,
        modifier = modifier
    ) {
        composable(Screen.PlantList.route) {
            PlantListScreen(
                viewModel = viewModel,
                onDetails = { plantId ->
                    navController.navigate(Screen.PlantDetails.createRoute(plantId))
                }
            )
        }
        composable(
            route = Screen.PlantDetails.route,
            arguments = listOf(navArgument("plantId") { type = NavType.IntType })
        ) { backStackEntry ->
            val plantId = backStackEntry.arguments?.getInt("plantId")
            PlantDetailsScreen(
                plant = viewModel.findPlant(plantId),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
