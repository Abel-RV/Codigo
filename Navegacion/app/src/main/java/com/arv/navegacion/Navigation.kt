package com.arv.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun MyAppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.MainScreen.route
    ) {
        composable(
            route = Screen.MainScreen.route
        ) {
            MainScreen(navController)
        }
        composable(
            route= Screen.DetailScreen.route,

        ) {
            navBackStrackEntry->
            val name = navBackStrackEntry.arguments?.getString("name")?:"Anonimo"
            DetailScreen(name=name)
        }
    }
}