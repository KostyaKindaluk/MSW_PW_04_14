package com.example.pw_04_14.navigation

sealed class Screen(val route: String) {
    object PlantList : Screen("plants")
    object PlantDetails : Screen("details/{plantId}") {
        fun createRoute(plantId: Int): String {
            return "details/$plantId"
        }
    }
}
