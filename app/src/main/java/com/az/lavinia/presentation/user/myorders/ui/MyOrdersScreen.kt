package com.az.lavinia.presentation.user.myorders.ui

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.az.lavinia.presentation.components.ConfirmationDialog
import com.az.lavinia.domain.model.Order
import com.az.lavinia.presentation.user.myorders.components.OrderCard
import com.az.lavinia.presentation.user.myorders.viewmodel.MyOrdersViewModel
import com.az.lavinia.ui.theme.BackgroundGray
import com.az.lavinia.ui.theme.BaselGreen
import com.az.lavinia.ui.theme.CheeseBeige
import com.az.lavinia.ui.theme.DarkGray
import com.az.lavinia.ui.theme.Orange
import com.az.lavinia.ui.theme.YellowAccent
import kotlinx.coroutines.delay

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MyOrdersScreen(
    navHostController: NavHostController,
    innerPadding: PaddingValues
) {
    val myOrdersViewModel: MyOrdersViewModel = hiltViewModel()
    val showDialog by myOrdersViewModel.showDialog.collectAsState()
    val getMyOrdersResult = myOrdersViewModel.myOrders.collectAsState()
    val cancelOrderResult by myOrdersViewModel.cancelOrderResult.collectAsState()
    val context = LocalContext.current
    var showContent by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        Log.e("MyOrdersScreen", "Fetching orders")
        myOrdersViewModel.getMyOrders()
    }

    LaunchedEffect(cancelOrderResult) {
         cancelOrderResult?.let { result ->
            if (result.isSuccess) {
                Log.e("MyOrdersScreen", "Order cancelled successfully")
                myOrdersViewModel.getMyOrders()
            } else {
                val error = result.exceptionOrNull()
                Toast.makeText(
                    context,
                    "Failed to cancel order: ${error?.message ?: "Unknown error"}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    // Handle result changes
    LaunchedEffect(getMyOrdersResult) {
        getMyOrdersResult.value?.let { result ->
            if (result.isSuccess) {
                Log.e("MyOrdersScreen", "Orders fetched successfully: ${result.getOrNull()}")
            } else {
                val error = result.exceptionOrNull()
                Toast.makeText(
                    context,
                    "Failed: ${error?.message ?: "Unknown error"}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    LaunchedEffect(Unit) {
        delay(2000L)
        showContent = true
    }

    val orders = getMyOrdersResult.value?.getOrNull() ?: emptyList()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
            .padding(
                top = innerPadding.calculateTopPadding(),
                bottom = innerPadding.calculateBottomPadding())
            ) {

                Spacer(modifier = Modifier.width(16.dp))

                if (orders.isEmpty()) {
                    if (showContent){
                        EmptyOrdersState()
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            Column(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "My Orders",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Here you can find your orders and edit them",
                                    fontSize = 16.sp,
                                    color = DarkGray,
                                    lineHeight = 22.sp
                                )

                                Spacer(modifier = Modifier.height(20.dp))

                                // Orders Summary
                                OrdersSummaryCard(orders = orders)

                                Spacer(modifier = Modifier.height(16.dp))
                            }
                        }

                        items(
                            items = orders,
                            key = { order -> order.id }
                        ) { order ->
                            OrderCard(
                                order = order,
                                onCancel = {
                                    myOrdersViewModel.onDeletePizzaClick(order.id)
                                },
                            )
                            if (showDialog) {
                                ConfirmationDialog(
                                    title = "Delete Pizza?",
                                    message = "Are you sure you want to delete this pizza?",
                                    onDismiss = { myOrdersViewModel.dismissDialog() },
                                    onConfirm = {
                                        myOrdersViewModel.cancelOrder(order.id)
                                    },
                                    confirmText = "Yes",
                                    cancelText = "No"
                                )
                            }
                        }

                        item {
                            Spacer(modifier = Modifier.height(20.dp))
                        }
                    }
                }
            }
}

@Composable
private fun OrdersSummaryCard(orders: List<Order>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            SummaryItem(
                count = orders.size,
                label = "Total Orders",
                color = Orange
            )

            VerticalDivider()

            SummaryItem(
                count = orders.count { it.status.lowercase() == "pending" },
                label = "Pending",
                color = YellowAccent
            )

            VerticalDivider()

            SummaryItem(
                count = orders.count { it.status.lowercase() == "completed" },
                label = "Completed",
                color = BaselGreen
            )
        }
    }
}

@Composable
private fun SummaryItem(
    count: Int,
    label: String,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = count.toString(),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )

        Text(
            text = label,
            fontSize = 12.sp,
            color = DarkGray,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun VerticalDivider() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(40.dp)
            .background(BackgroundGray)
    )
}

@Composable
private fun EmptyOrdersState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Empty State Icon
            Surface(
                modifier = Modifier.size(80.dp),
                color = CheeseBeige,
                shape = CircleShape
            ) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🍕",
                        fontSize = 40.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "No Orders Yet",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "When you place your first order,\nit will appear here",
                fontSize = 14.sp,
                color = DarkGray,
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { /* Navigate to menu */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Orange,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Order Now",
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EmptyOrdersScreenPreview() {
    MyOrdersScreen(
        navHostController = NavHostController(LocalContext.current),
        innerPadding = PaddingValues(0.dp)
    )
}