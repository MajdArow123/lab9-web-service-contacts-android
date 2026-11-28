package com.example.cagbclabex9

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cagbclabex9.ui.ContactDetailsScreen
import com.example.cagbclabex9.ui.ContactListScreen

@Composable
fun ContactApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "contacts") {
        composable("contacts") {
            ContactListScreen(
                onContactClick = { userId ->
                    navController.navigate("details/$userId")
                }
            )
        }
        composable("details/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId")?.toIntOrNull()
            ContactDetailsScreen(
                userId = userId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
