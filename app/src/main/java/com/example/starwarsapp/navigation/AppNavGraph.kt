package com.example.starwarsapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.starwarsapp.screens.CharacterGridScreen
import com.example.starwarsapp.screens.DetailScreen
import com.example.starwarsapp.screens.DroidGridScreen
import com.example.starwarsapp.screens.HomeScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(navController)
        }

        composable("characters") {
            CharacterGridScreen(navController)
        }

        composable("droids") {
            DroidGridScreen(navController)
        }

        composable(
            route = "details/{category}/{itemId}",
            arguments = listOf(
                navArgument("category") { type = NavType.StringType },
                navArgument("itemId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: ""
            val itemId = backStackEntry.arguments?.getString("itemId") ?: ""

            DetailScreen(
                navController = navController,
                category = category,
                itemId = itemId
            )
        }
    }
}