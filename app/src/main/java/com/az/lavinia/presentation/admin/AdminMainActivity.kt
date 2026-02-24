package com.az.lavinia.presentation.admin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowInsetsControllerCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.az.lavinia.R
import com.az.lavinia.presentation.admin.adminauth.viewmodel.AuthViewModel
import com.az.lavinia.presentation.admin.navigation.AdminNavGraph
import com.az.lavinia.presentation.admin.navigation.AdminRoutes
import com.az.lavinia.presentation.user.navigation.NavRoutes
import com.az.lavinia.ui.theme.DarkGray
import com.az.lavinia.ui.theme.LaviniaTheme
import com.az.lavinia.ui.theme.Orange
import com.azcode.busmanagmentsystem.presentation.navigation.AppNavGraph
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AdminMainActivity(
) : ComponentActivity() {
    private var controller: WindowInsetsControllerCompat? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        controller = WindowInsetsControllerCompat(window, window.decorView)
        controller?.isAppearanceLightStatusBars = true
        setContent {
            val authViewModel: AuthViewModel = hiltViewModel()

            LaviniaTheme {
                val navController = rememberNavController()

                Scaffold(
                    bottomBar = {
                        if (shouldShowBottomBar(navController)) {
                            AdminBottomNavigationBar(navController, controller)
                        }
                    }
                ) { innerPadding ->
                    AdminNavGraph(
                        authViewModel=authViewModel,
                        navController = navController,
                        innerPadding = innerPadding
                    )
                }
            }
        }
    }
}

@Composable
fun shouldShowBottomBar(navController: NavHostController): Boolean {
    return navController.currentBackStackEntryAsState().value?.destination?.route != AdminRoutes.Login.route
}
@Composable
fun AdminBottomNavigationBar(
    navController: NavHostController,
    controller: WindowInsetsControllerCompat?
) {
    val currentRoute = navController
        .currentBackStackEntryAsState().value?.destination?.route

    NavigationBar(
        modifier=Modifier.height(120.dp),
        containerColor = Color.White
    ) {
        NavigationBarItem(
            selected = currentRoute == AdminRoutes.LiveOrders.route,
            onClick = {
                navController.navigate(AdminRoutes.LiveOrders.route) {
                    popUpTo(AdminRoutes.LiveOrders.route) { inclusive = false }
                }
                controller?.isAppearanceLightStatusBars = true
            },
            icon = { Icon(painterResource(R.drawable.ic_cart), contentDescription = "") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Orange,
                unselectedIconColor = DarkGray,
                indicatorColor = Color.Transparent
            )
        )
        NavigationBarItem(
            selected = currentRoute == AdminRoutes.AdminMenu.route,
            onClick = {
                navController.navigate(AdminRoutes.AdminMenu.route) {
                    popUpTo(AdminRoutes.AdminMenu.route) { inclusive = false }
                }
                controller?.isAppearanceLightStatusBars = true
            },
            icon = { Icon(painterResource(R.drawable.ic_menu), contentDescription = "") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Orange,
                unselectedIconColor = DarkGray,
                indicatorColor = Color.Transparent
            )
        )
    }
}


