package com.az.lavinia.presentation.user.navigation


sealed class NavRoutes(val route: String) {
    object Home : NavRoutes("home_screen")
    object Menu : NavRoutes("menu_screen")
    object MyOrders : NavRoutes("my_orders_screen")
    object OrderPizza : NavRoutes("order_pizza_screen")


}
