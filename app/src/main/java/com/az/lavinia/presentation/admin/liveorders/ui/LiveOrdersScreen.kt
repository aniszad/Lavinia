package com.az.lavinia.presentation.admin.liveorders.ui

import android.content.Intent
import android.util.Log
import android.widget.Toast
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
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults.SecondaryIndicator
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.az.lavinia.domain.model.Order
import com.az.lavinia.presentation.admin.liveorders.viewmodel.LiveOrdersViewModel
import com.az.lavinia.presentation.admin.liveorders.ui.components.AdminOrderCard
import com.az.lavinia.presentation.admin.liveorders.ui.components.HistoryOrderCard
import com.az.lavinia.presentation.user.MainActivity
import com.az.lavinia.ui.theme.BackgroundGray
import com.az.lavinia.ui.theme.BaselGreen
import com.az.lavinia.ui.theme.CheeseBeige
import com.az.lavinia.ui.theme.DarkGray
import com.az.lavinia.ui.theme.Orange
import com.az.lavinia.ui.theme.TomatoRed
import com.az.lavinia.ui.theme.YellowAccent
import kotlinx.coroutines.delay

@Composable
fun LiveOrdersScreen(
    navHostController: NavHostController,
    innerPadding: PaddingValues
) {
    val liveOrdersViewModel: LiveOrdersViewModel = hiltViewModel()
    val liveOrdersResult = liveOrdersViewModel.liveOrders.collectAsState()
    val ordersHistoryResult = liveOrdersViewModel.ordersHistory.collectAsState()
    val cancelOrderResult = liveOrdersViewModel.cancelOrderResult.collectAsState()
    val completeOrderResult = liveOrdersViewModel.completeOrderResult.collectAsState()
    val signOutResult = liveOrdersViewModel.signOutResult.collectAsState()
    val context = LocalContext.current
    var showContent by remember { mutableStateOf(false) }
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        Log.e("LiveOrdersScreen", "Fetching orders")
        liveOrdersViewModel.getLiveOrders()
        liveOrdersViewModel.getOrdersHistory()
    }
    LaunchedEffect(cancelOrderResult) {
        cancelOrderResult.value?.let { result ->
            if (result.isSuccess) {
                Log.e("LiveOrdersScreen", "Order cancelled successfully")
                Toast.makeText(
                    context,
                    "Order canceled",
                    Toast.LENGTH_SHORT
                ).show()
                liveOrdersViewModel.getLiveOrders()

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
    LaunchedEffect(completeOrderResult) {
        completeOrderResult.value?.let { result ->
            if (result.isSuccess) {
                Log.e("LiveOrdersScreen", "Order completed successfully")
                Toast.makeText(
                    context,
                    "Order completed",
                    Toast.LENGTH_SHORT
                ).show()
                liveOrdersViewModel.getLiveOrders()
            } else {
                val error = result.exceptionOrNull()
                Toast.makeText(
                    context,
                    "Failed to complete order: ${error?.message ?: "Unknown error"}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
    LaunchedEffect(liveOrdersResult) {
        liveOrdersResult.value?.let { result ->
            if (result.isSuccess) {
                Log.e("LiveOrdersScreen", "Orders fetched successfully: ${result.getOrNull()}")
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
    LaunchedEffect(signOutResult.value) {
        signOutResult.value?.let { result ->
            if (result) {
                Log.e("LiveOrdersScreen", "Sign out successful")
                Toast.makeText(
                    context,
                    "Signed out successfully",
                    Toast.LENGTH_SHORT
                ).show()

                val intent = Intent(context, MainActivity::class.java).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK) // this wipes the entire back stack
                }

                context.startActivity(intent)
            } else {
                Toast.makeText(
                    context,
                    "Failed to sign out",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    LaunchedEffect(Unit) {
        delay(1200L)
        showContent = true
    }


    val liveOrders = liveOrdersResult.value?.getOrNull() ?: emptyList()
    val completedOrCancelledOrders = ordersHistoryResult.value?.getOrNull() ?: emptyList()

    val tabs = listOf("Live Orders", "History")
    val currentOrders = if (selectedTabIndex == 0) liveOrders else completedOrCancelledOrders

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Orders Management",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                IconButton(
                    onClick = {
                        Toast.makeText(
                            context,
                            "Signing out...",
                            Toast.LENGTH_SHORT
                        ).show()
                        liveOrdersViewModel.signOut()
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.ExitToApp,
                        contentDescription = "Logout",
                        tint = TomatoRed
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Manage your live orders and view order history.",
                fontSize = 16.sp,
                color = DarkGray,
                lineHeight = 22.sp
            )
        }
        ScrollableTabRow(
            selectedTabIndex = selectedTabIndex,
            containerColor = Color.White,
            contentColor = Orange,
            indicator = { tabPositions ->
                SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                    height = 3.dp,
                    color = Orange
                )
            },
            divider = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(BackgroundGray)
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index },
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = title,
                            fontSize = 16.sp,
                            fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Medium,
                            color = if (selectedTabIndex == index) Orange else DarkGray
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        // Order count badge
                        val count = if (index == 0) liveOrders.size else completedOrCancelledOrders.size
                        if (count > 0) {
                            Surface(
                                shape = CircleShape,
                                color = if (selectedTabIndex == index) Orange else DarkGray.copy(
                                    alpha = 0.3f
                                ),
                                modifier = Modifier.size(20.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = count.toString(),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }

        // Content based on selected tab
        if (currentOrders.isEmpty()) {
            if (showContent) {
                EmptyOrdersState(
                    isHistoryTab = selectedTabIndex == 1,
                    liveOrdersViewModel = liveOrdersViewModel
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Summary card only for live orders
                if (selectedTabIndex == 0) {
                    item {
                        OrdersSummaryCard(orders = liveOrders)
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }

                items(
                    items = currentOrders,
                    key = { order -> order.id }
                ) { order ->
                    if (selectedTabIndex == 1) {
                        HistoryOrderCard(
                            order = order
                        )
                    } else if (selectedTabIndex == 0) {
                        AdminOrderCard(
                            order = order,
                            onComplete = {
                                liveOrdersViewModel.completeOrder(order.id)
                            },
                            onCancel = {
                                liveOrdersViewModel.cancelOrder(order.id)
                            }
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
                count = orders.count { it.status.lowercase() == "preparing" || it.status.lowercase() == "ready" },
                label = "In Progress",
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
private fun EmptyOrdersState(
    isHistoryTab: Boolean = false,
    liveOrdersViewModel: LiveOrdersViewModel
) {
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
                        text = if (isHistoryTab) "📋" else "🍕",
                        fontSize = 40.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = if (isHistoryTab) "No Order History" else "No Live Orders",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (isHistoryTab)
                    "Completed orders will appear here\nonce you finish them"
                else
                    "New orders will appear here\nwhen customers place them",
                fontSize = 14.sp,
                color = DarkGray,
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )

            if (!isHistoryTab) {
                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        liveOrdersViewModel.getLiveOrders()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Orange,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Refresh Orders",
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}