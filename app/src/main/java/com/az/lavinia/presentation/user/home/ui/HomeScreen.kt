package com.az.lavinia.presentation.user.home.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.az.lavinia.R
import com.az.lavinia.domain.model.Person
import com.az.lavinia.domain.model.Pizza
import com.az.lavinia.presentation.admin.AdminMainActivity
import com.az.lavinia.presentation.user.home.ui.components.PersonnelItem
import com.az.lavinia.presentation.user.home.ui.components.PizzaItem
import com.az.lavinia.ui.theme.BackgroundGray
import com.az.lavinia.ui.theme.LaviniaTheme
import com.az.lavinia.ui.theme.YellowAccent

@Composable
fun HomeScreen(
    navHostController: NavHostController,
    innerPadding: PaddingValues
) {
    val scrollState = rememberScrollState()
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .padding(
                bottom = innerPadding.calculateBottomPadding(),
            )
            .fillMaxSize()
            .background(BackgroundGray)
            .verticalScroll(scrollState)
    ) {
        StoreHeaderWithFAB()
        Spacer(modifier = Modifier.height(16.dp))
        PizzaList(
            listOf(
                Pizza(
                    id = 1,
                    name = "Margherita",
                    description = "Classic pizza with tomato sauce and cheese",
                    price = 8.99,
                    imageUrl = ""
                ),
                Pizza(
                    id = 2,
                    name = "Pepperoni",
                    description = "Spicy pepperoni with mozzarella cheese",
                    price = 9.99,
                    imageUrl = ""
                ),
                Pizza(
                    id = 3,
                    name = "Vegetarian",
                    description = "Loaded with fresh vegetables and herbs",
                    price = 10.99,
                    imageUrl = ""
                )
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        TodaySpecial(
            Pizza(
                id = 4,
                name = "Today's Special",
                description = "A surprise pizza of the day!",
                price = 12.99,
                imageUrl = ""
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        PersonnelList()
        Spacer(modifier = Modifier.height(16.dp))
        Contacts()
        Spacer(modifier = Modifier.height(16.dp))
        TextButton(
            onClick = {
                val intent = Intent(context, AdminMainActivity::class.java)
                context.startActivity(intent)
            },
            modifier = Modifier
                .wrapContentSize()
                .align(Alignment.CenterHorizontally)
                .padding(horizontal = 16.dp)
                .height(50.dp),
            ) {
            Text(
                "Admin Portal"
            )
        }
    }
}

@Composable
fun StoreHeaderWithFAB() {
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(
                topStart = 0.dp,
                topEnd = 0.dp,
                bottomStart = 0.dp,
                bottomEnd = 100.dp
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.pizzeria_banner),
                    contentDescription = "Pizza Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    contentScale = ContentScale.FillWidth
                )
            }
        }

        // FloatingActionButton manually positioned at bottom end of Card
        FloatingActionButton(
            onClick = {
                // Example: Open phone dialer with a number
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:+40753403097")
                }
                context.startActivity(intent)
            },
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = (-24).dp, y = 24.dp), // Adjust for curve/radius
            containerColor = YellowAccent,
        ) {
            Icon(
                imageVector = Icons.Default.Call,
                contentDescription = "Call Us"
            )
        }
    }
}


@Composable
fun PizzaList(pizzas: List<Pizza> = emptyList()) {
    Text(
        "Popular Pizzas",
        fontSize = 20.sp,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
        fontWeight = FontWeight.Bold
    )
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {
        items(pizzas) { pizza ->
            PizzaItem(pizza)
        }
    }
}

@Composable
fun TodaySpecial(pizza: Pizza) {
    Text(
        "Today's Special !",
        fontSize = 20.sp,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
        fontWeight = FontWeight.Bold
    )
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        ) {
            if (pizza.imageUrl.isNotEmpty()) {
                AsyncImage(
                    model = pizza.imageUrl,
                    contentDescription = pizza.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    contentScale = ContentScale.FillBounds
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(pizza.name, fontSize = 12.sp, color = Color.Black)
        Text(pizza.description, fontSize = 12.sp, color = Color.Black)
    }
}

@Composable
fun PersonnelList() {
    Text(
        modifier = Modifier.padding(16.dp),
        text = "Our Personnel",
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    )
    val personnel = remember {
        listOf(
            Person(
                id = 1,
                name = "John Doe",
                imageUrl = ""
            ),
            Person(
                id = 2,
                name = "Jane Smith",
                imageUrl = ""
            ),
            Person(
                id = 3,
                name = "Alice Johnson",
                imageUrl = ""
            )
        )
    }

    LazyRow(
        modifier = Modifier.padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(personnel) { person ->
            PersonnelItem(person)
        }
    }
}

@Composable
fun Contacts() {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Section
            Text(
                text = "Get in Touch",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Text(
                text = "We're here to help and answer any questions you might have",
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp, bottom = 32.dp)
            )

            // Contact Methods
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Phone Contact
                ContactItem(
                    icon = Icons.Default.Call,
                    title = "Call Us",
                    subtitle = "+40 753 403 097",
                    onClick = {
                        val intent = Intent(Intent.ACTION_DIAL).apply {
                            data = Uri.parse("tel:+40753403097")
                        }
                        context.startActivity(intent)
                    },
                    modifier = Modifier.weight(1f)
                )

                // Email Contact
                ContactItem(
                    icon = Icons.Default.Email,
                    title = "Email Us",
                    subtitle = "hello@company.com",
                    onClick = {
                        val intent = Intent(Intent.ACTION_SENDTO).apply {
                            data = Uri.parse("mailto:hello@company.com")
                        }
                        context.startActivity(intent)
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Location Contact
            ContactItem(
                icon = Icons.Default.LocationOn,
                title = "Visit Us",
                subtitle = "123 Business Street, City Center",
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW).apply {
                        data = Uri.parse("geo:0,0?q=123+Business+Street,+City+Center")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth(),
                isHorizontal = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Business Hours
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF8F9FA)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(bottom = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.DateRange,
                            contentDescription = "Business Hours",
                            modifier = Modifier.size(20.dp),
                            tint = Color(0xFF6C757D)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Business Hours",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                    }

                    Text(
                        text = "Monday - Friday: 9:00 AM - 6:00 PM\nSaturday: 10:00 AM - 4:00 PM\nSunday: Closed",
                        fontSize = 12.sp,
                        color = Color(0xFF6C757D),
                        lineHeight = 16.sp
                    )
                }
            }
        }
    }
}

@Composable
fun ContactItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isHorizontal: Boolean = false
) {
    Card(
        modifier = modifier
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8F9FA)
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        if (isHorizontal) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    modifier = Modifier.size(24.dp),
                    tint = Color(0xFF007BFF)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = title,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        color = Color(0xFF6C757D)
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    modifier = Modifier.size(32.dp),
                    tint = Color(0xFF007BFF)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = Color(0xFF6C757D),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LaviniaTheme {
        val innerPadding = PaddingValues(8.dp)
        HomeScreen(
            innerPadding = innerPadding,
            navHostController = NavHostController(LocalContext.current)
        )
    }
}