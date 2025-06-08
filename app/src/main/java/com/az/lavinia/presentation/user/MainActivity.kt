package com.az.lavinia.presentation.user

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowInsetsControllerCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.az.lavinia.R
import com.az.lavinia.presentation.user.navigation.NavRoutes
import com.az.lavinia.ui.theme.BaselGreen
import com.az.lavinia.ui.theme.CheeseBeige
import com.az.lavinia.ui.theme.DarkGray
import com.az.lavinia.ui.theme.LaviniaTheme
import com.az.lavinia.ui.theme.Orange
import com.az.lavinia.ui.theme.TomatoRed
import com.azcode.busmanagmentsystem.presentation.navigation.AppNavGraph
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private var controller: WindowInsetsControllerCompat? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        controller = WindowInsetsControllerCompat(window, window.decorView)
        controller?.isAppearanceLightStatusBars = false
        setContent {
            val navController = rememberNavController()
            LaviniaTheme {
                Scaffold(
                    bottomBar = {
                        BottomNavigationBar(navController, controller)
                    }
                ) { innerPadding ->
                    // Apply inner padding to avoid overlapping with the BottomNavigationBar
                    AppNavGraph(
                        navController = navController,
                        innerPadding = innerPadding
                    )
                }
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    navHostController: NavHostController,
    controller: WindowInsetsControllerCompat?
) {
    val currentDestination = navHostController.currentBackStackEntryFlow
        .collectAsState(initial = navHostController.currentBackStackEntry)

    val currentRoute = currentDestination.value?.destination?.route

    NavigationBar(
        modifier = Modifier.height(110.dp),
        containerColor = Color.White,
    ) {
        NavigationBarItem(
            selected = currentRoute == NavRoutes.Home.route,
            onClick = {
                navHostController.navigate(NavRoutes.Home.route) {
                    popUpTo(NavRoutes.Home.route) { inclusive = true }
                }
                controller?.isAppearanceLightStatusBars = false
            },
            icon = { Icon(painterResource(R.drawable.ic_home), contentDescription = "Home") },
            label = null,
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Orange,
                unselectedIconColor = DarkGray,
                indicatorColor = Color.Transparent
            )
        )

        NavigationBarItem(
            selected = currentRoute == NavRoutes.Menu.route,
            onClick = {
                navHostController.navigate(NavRoutes.Menu.route) {
                    popUpTo(NavRoutes.Home.route) { inclusive = true }
                }
                controller?.isAppearanceLightStatusBars = true
            },
            icon = { Icon(painterResource(R.drawable.ic_menu), contentDescription = "Menu") },
            label = null,
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Orange,
                unselectedIconColor = DarkGray,
                indicatorColor = Color.Transparent
            )
        )

        NavigationBarItem(
            selected = currentRoute == NavRoutes.MyOrders.route,
            onClick = {
                navHostController.navigate(NavRoutes.MyOrders.route) {
                    popUpTo(NavRoutes.Home.route) { inclusive = true }
                }
            },
            icon = { Icon(painterResource(R.drawable.ic_cart), contentDescription = "My Orders") },
            label = null,
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Orange,
                unselectedIconColor = DarkGray,
                indicatorColor = Color.Transparent
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LaviniaTheme {
        //HomeScreen()
    }
}