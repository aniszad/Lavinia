package com.az.lavinia.presentation.admin.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.az.lavinia.presentation.admin.adminauth.ui.AdminLoginScreen
import com.az.lavinia.presentation.admin.adminauth.viewmodel.AuthViewModel
import com.az.lavinia.presentation.admin.adminmenu.ui.AddNewPizzaScreen
import com.az.lavinia.presentation.admin.adminmenu.ui.AdminMenuScreen
import com.az.lavinia.presentation.admin.liveorders.ui.LiveOrdersScreen

@Composable
fun AdminNavGraph(
    authViewModel: AuthViewModel,
    navController: NavHostController,
    innerPadding: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = AdminRoutes.Login.route,
        modifier = Modifier.padding(innerPadding)
    ) {
        composable(AdminRoutes.Login.route) {
            AdminLoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(AdminRoutes.LiveOrders.route) {
                        popUpTo(AdminRoutes.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(AdminRoutes.LiveOrders.route) {
            LiveOrdersScreen(
                navHostController = navController,
                innerPadding = innerPadding,
            )
        }
        composable(AdminRoutes.AdminMenu.route) {
            AdminMenuScreen(
                navController = navController,
                innerPadding = innerPadding
            )
        }
        composable(AdminRoutes.AdminAddNewPizza.route) {
            AddNewPizzaScreen(
                navHostController = navController, innerPadding = innerPadding
            )
        }
    }
}
