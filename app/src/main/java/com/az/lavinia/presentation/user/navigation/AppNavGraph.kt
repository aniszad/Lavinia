package com.azcode.busmanagmentsystem.presentation.navigation


import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.az.lavinia.presentation.user.SharedViewModel
import com.az.lavinia.presentation.user.home.ui.HomeScreen
import com.az.lavinia.presentation.user.menu.ui.MenuScreen
import com.az.lavinia.presentation.user.myorders.ui.MyOrdersScreen
import com.az.lavinia.presentation.user.order.OrderPizzaScreen


@Composable
fun AppNavGraph(
    sharedViewModel: SharedViewModel,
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
                innerPadding = innerPadding
            )
        }
        composable("menu_screen") {
            MenuScreen(
                sharedViewModel = sharedViewModel,
                navController = navController,
                innerPadding = innerPadding
            )
        }
        composable("my_orders_screen") {
            MyOrdersScreen(navHostController = navController, innerPadding = innerPadding)
        }
        composable("order_pizza_screen") {
            OrderPizzaScreen(
                sharedViewModel = sharedViewModel,
                navHostController = navController, innerPadding = innerPadding
            )
        }
    }
}

