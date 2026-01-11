package com.example.exam99.screens

import androidx.compose.material3.NavigationRail
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable

fun navigate()
{
    val navController = rememberNavController()
     NavHost(navController = navController, startDestination = "main")
     {
        composable ("main") {
            MainScreen(navController)
        }


         composable ("login") {
             AuthScreen(navController)
         }


         composable ("create") {
             CreateScreen(navController)
         }

         composable("edit/{id}/{title}/{description}/{ratingKinoPoisk}/{ratingIMDB}/{genre}/{country}/{director}") { backStackEntry ->
             EditScreen(navController = navController)
         }
     }
}