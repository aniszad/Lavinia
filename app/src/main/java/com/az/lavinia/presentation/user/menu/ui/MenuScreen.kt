package com.az.lavinia.presentation.user.menu.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.az.lavinia.R
import com.az.lavinia.domain.model.Pizza
import com.az.lavinia.presentation.admin.adminmenu.viewmodel.AdminMenuViewModel
import com.az.lavinia.presentation.user.SharedViewModel
import com.az.lavinia.presentation.user.menu.ui.components.PizzaCard
import com.az.lavinia.presentation.user.menu.viewmodel.MenuViewModel
import com.az.lavinia.ui.theme.Typography

@Composable
fun MenuScreen(
    sharedViewModel : SharedViewModel,
    navController: NavHostController,
    innerPadding: PaddingValues
) {
    val searchQuery = remember { mutableStateOf("") }
    val menuViewModel: MenuViewModel = hiltViewModel()
    val pizzaListResult by menuViewModel.pizzasList.collectAsState()

    val pizzaList = (pizzaListResult?.getOrNull() ?: emptyList()).filter {
        it.name.contains(searchQuery.value, ignoreCase = true)
    }
    LaunchedEffect(Unit) {
        menuViewModel.getPizzasList()
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Menu",
                        modifier = Modifier.padding(
                            top = innerPadding.calculateTopPadding() + 8.dp,
                            bottom = 25.dp
                        ),
                        fontSize = 16.sp,
                        style = Typography.titleLarge
                    )
                },
                backgroundColor = Color.White,
                modifier = Modifier.height(100.dp)
                )
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = innerPadding.calculateTopPadding())
                    .padding(padding)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp), // or wrapContentHeight() if using constraints,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Our menu offers a variety of pizzas and some cheesy stuff like this!",
                        style = MaterialTheme.typography.bodyLarge,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .weight(0.7f)
                        ,
                    )
                    Image(
                        painter = painterResource(id = R.drawable.pizza_tr_backg),
                        contentDescription = "Pizza Image",
                        modifier = Modifier
                            .height(150.dp)
                            .weight(0.3f)
                            .padding(end = 8.dp)
                    )
                }



                DynamicSlimSearchBar(
                    value = searchQuery.value,
                    onValueChange = { searchQuery.value = it },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(
                    contentPadding = PaddingValues(bottom = 100.dp),
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    items(pizzaList) { pizza ->
                        PizzaCard(pizza = pizza, onOrderClicked = {
                            sharedViewModel.setSelectedPizza(pizza)
                            navController.navigate("order_pizza_screen")
                        })
                    }
                }
            }
        }
    )
}


@Composable
fun DynamicSlimSearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .padding(horizontal = 0.dp)
            .shadow(1.dp, RoundedCornerShape(30.dp))
            .border(1.dp, Color.LightGray, RoundedCornerShape(30.dp))
            .background(Color(0xFFF5F5F5), RoundedCornerShape(30.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = Color.Gray,
                modifier = Modifier.padding(end = 8.dp)
            )
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(
                    fontSize = 14.sp,
                    color = Color.Black
                ),
                modifier = Modifier.fillMaxWidth(),
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text(
                            text = "Search for pizza",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                    innerTextField()
                }
            )
        }
    }
}

@Preview
@Composable
fun MenuScreenPreview() {
    val sharedViewModel : SharedViewModel = hiltViewModel() // Use Hilt to get the ViewModel instance
    MenuScreen(
        sharedViewModel = sharedViewModel,
        navController = NavHostController(context = LocalContext.current), // Replace with actual NavHostController in real app
        innerPadding = PaddingValues(0.dp)
    )
}



