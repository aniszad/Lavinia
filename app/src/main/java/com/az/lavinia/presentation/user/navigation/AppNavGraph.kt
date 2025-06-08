package com.azcode.busmanagmentsystem.presentation.navigation


import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.az.lavinia.presentation.user.home.ui.HomeScreen
import com.az.lavinia.presentation.user.menu.ui.MenuScreen
import com.az.lavinia.presentation.user.myorders.ui.MyOrdersScreen


@Composable
fun AppNavGraph(
    navController: NavHostController,
    innerPadding: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = "home_screen" // ✅ Ensure this is set correctly
    ) {
        composable("home_screen") {
            HomeScreen(
                navHostController = navController,
                innerPadding
            )
        }
        composable("menu_screen") {
            MenuScreen(navController = navController, innerPadding)
        }
        composable("my_orders_screen") {
            MyOrdersScreen(navHostController = navController,innerPadding)
        }


    }
}

