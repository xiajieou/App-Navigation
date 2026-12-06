package com.example.appnavigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appnavigation.ui.ContactScreen
import com.example.appnavigation.ui.HomeScreen

enum class AppScreen {
    Home, Contact
}

@Composable
fun NavigationApp(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = AppScreen.Home.name
    ) {
        composable(route = AppScreen.Home.name) {
            HomeScreen(
                onContactClick = { navController.navigate(AppScreen.Contact.name) }
            )
        }
        composable(route = AppScreen.Contact.name) {
            ContactScreen(
                onBackClick = {
                    navController.popBackStack(AppScreen.Home.name, inclusive = false)
                }
            )
        }
    }
}
