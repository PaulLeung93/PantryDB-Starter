package com.codepath.pantrydb

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.codepath.pantrydb.ui.DetailScreen
import com.codepath.pantrydb.ui.HomeScreen
import com.codepath.pantrydb.ui.PantryScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(
                onMealClick = { mealId -> navController.navigate("detail/$mealId") },
                onPantryClick = { navController.navigate("pantry") }
            )
        }

        composable(
            route = "detail/{mealId}",
            arguments = listOf(navArgument("mealId") { type = NavType.StringType })
        ) { backStackEntry ->
            val mealId = backStackEntry.arguments?.getString("mealId") ?: return@composable
            DetailScreen(
                mealId = mealId,
                onBack = { navController.popBackStack() }
            )
        }

        composable("pantry") {
            PantryScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
