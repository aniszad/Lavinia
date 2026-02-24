package com.az.lavinia.presentation.admin.navigation

sealed class AdminRoutes(val route: String) {
    object Login : AdminRoutes("admin_login")
    object LiveOrders : AdminRoutes("admin_live_orders")
    object AdminMenu : AdminRoutes("admin_menu")
    object AdminAddNewPizza : AdminRoutes("admin_add_new_pizza")
}
