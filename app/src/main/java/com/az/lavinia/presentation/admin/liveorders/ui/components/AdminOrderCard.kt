package com.az.lavinia.presentation.admin.liveorders.ui.components



import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.az.lavinia.domain.model.Order
import com.az.lavinia.ui.theme.BackgroundGray
import com.az.lavinia.ui.theme.BaselGreen
import com.az.lavinia.ui.theme.CheeseBeige
import com.az.lavinia.ui.theme.DarkGray
import com.az.lavinia.ui.theme.NavigationGreen
import com.az.lavinia.ui.theme.Orange
import com.az.lavinia.ui.theme.TomatoRed
import com.az.lavinia.ui.theme.YellowAccent


@Composable
fun AdminOrderCard(
    order: Order,
    onCancel: () -> Unit = {},
    onComplete: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Order #${order.id.take(8)}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGray
                )
                
                StatusChip(status = order.status)
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Pizzaa infos row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Pizza Icon
                Surface(
                    modifier = Modifier.size(48.dp),
                    color = CheeseBeige,
                    shape = CircleShape
                ) {
                    Box(
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "🍕",
                            fontSize = 24.sp
                        )
                    }
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                // Pizza Details
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = order.pizzaName,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    
                    Text(
                        text = "Quantity: ${order.quantity}",
                        fontSize = 14.sp,
                        color = DarkGray
                    )
                }
                
                // Price
                Surface(
                    color = Orange,
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = "${order.totalPrice.toInt()} DZD",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Customer Information
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Customer",
                    tint = DarkGray,
                    modifier = Modifier.size(16.dp)
                )
                
                Spacer(modifier = Modifier.width(8.dp))
                
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = order.customerName,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                    
                    Text(
                        text = order.customerPhone,
                        fontSize = 12.sp,
                        color = DarkGray
                    )
                    
                    order.customerAddress?.let { address ->
                        if (address.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = "Address",
                                    tint = DarkGray,
                                    modifier = Modifier.size(14.dp)
                                )
                                
                                Spacer(modifier = Modifier.width(4.dp))
                                
                                Text(
                                    text = address,
                                    fontSize = 12.sp,
                                    color = DarkGray,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Footer - Date and Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = "Date",
                        tint = DarkGray,
                        modifier = Modifier.size(14.dp)
                    )
                    
                    Spacer(modifier = Modifier.width(4.dp))
                    
                    Text(
                        text = formatOrderDate(order.orderDate),
                        fontSize = 12.sp,
                        color = DarkGray
                    )
                }
                
                // Action Buttons - Cancel and Complete
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Cancel Button
                    OutlinedButton(
                        onClick = onCancel,
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = TomatoRed
                        ),
                        border = BorderStroke(1.dp, TomatoRed),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "Cancel",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    
                    // Complete Button
                    Button(
                        onClick = onComplete,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BaselGreen,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "Complete",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusChip(status: String) {
    val (backgroundColor, textColor) = when (status.lowercase()) {
        "pending" -> YellowAccent to Color.White
        "cancelled" -> TomatoRed to Color.White
        "delivered" -> NavigationGreen to Color.White
        else -> BackgroundGray to DarkGray
    }
    
    Surface(
        color = backgroundColor,
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = status.replaceFirstChar { 
                if (it.isLowerCase()) it.titlecase() else it.toString() 
            },
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            color = textColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

// Helper function to format date
private fun formatOrderDate(isoDate: String): String {
    return try {
        // Parse ISO date and format it nicely
        // For now, returning a simple format - you can enhance this based on your needs
        val parts = isoDate.split("T")[0].split("-")
        if (parts.size == 3) {
            "${parts[2]}/${parts[1]}/${parts[0]}"
        } else {
            isoDate
        }
    } catch (e: Exception) {
        isoDate
    }
}

// Preview Composable
@Preview(showBackground = true)
@Composable
fun OrderCardPreview() {
    Column(
        modifier = Modifier
            .background(BackgroundGray)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        AdminOrderCard(
            order = Order(
                id = "ord_123456789",
                customerName = "Ahmed Benali",
                customerPhone = "+213 555 123 456",
                pizzaName = "Margherita",
                quantity = 2,
                totalPrice = 190.0,
                status = "Pending",
                orderDate = "2024-03-15T14:30:00Z",
                customerAddress = "123 Rue Didouche Mourad, Alger Centre, Algiers"
            ),
            onCancel = { /* Handle cancel */ },
            onComplete = { /* Handle complete */ }
        )
        
        AdminOrderCard(
            order = Order(
                id = "ord_987654321",
                customerName = "Fatima Kaci",
                customerPhone = "+213 555 987 654",
                pizzaName = "Pepperoni",
                quantity = 1,
                totalPrice = 95.0,
                status = "Completed",
                orderDate = "2024-03-14T19:45:00Z",
                customerAddress = "456 Boulevard Colonel Amirouche, Bab Ezzouar"
            ),
            onCancel = { /* Handle cancel */ },
            onComplete = { /* Handle complete */ }
        )
        
        AdminOrderCard(
            order = Order(
                id = "ord_456789123",
                customerName = "Karim Messaoud",
                customerPhone = "+213 555 456 789",
                pizzaName = "Vegetarian",
                quantity = 3,
                totalPrice = 285.0,
                status = "Cancelled",
                orderDate = "2024-03-13T12:15:00Z"
            ),
            onCancel = { /* Handle cancel */ },
            onComplete = { /* Handle complete */ }
        )
    }
}