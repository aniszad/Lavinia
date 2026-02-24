package com.az.lavinia.presentation.user

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowInsetsControllerCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.az.lavinia.R
import com.az.lavinia.presentation.admin.AdminMainActivity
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
                val sharedViewModel: SharedViewModel = hiltViewModel()
                if (sharedViewModel.isAdminLoggedIn()) {
                    startActivity(Intent(this, AdminMainActivity::class.java))
                    finish()
                }
                val signInResult by sharedViewModel.signedInAnonymously.collectAsState()

                val context = LocalContext.current

                // Trigger anonymous sign-in
                LaunchedEffect(Unit) {
                    sharedViewModel.signInAnonymously()
                }

                // React to sign-in result
                LaunchedEffect(signInResult) {
                    signInResult?.let { result ->
                        if (result.isSuccess) {
                            Toast.makeText(context, "Signed in anonymously", Toast.LENGTH_SHORT).show()
                        } else if (result.isFailure) {
                            Toast.makeText(context, "Sign-in failed: ${result.exceptionOrNull()?.message}", Toast.LENGTH_LONG).show()
                        }
                    }
                }
                Scaffold(
                    bottomBar = {
                        BottomNavigationBar(navController, controller)
                    }
                ) { innerPadding ->
                    // Apply inner padding to avoid overlapping with the BottomNavigationBar

                    AppNavGraph(
                        sharedViewModel = sharedViewModel,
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
        modifier = Modifier.height(120.dp),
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
                controller?.isAppearanceLightStatusBars = true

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