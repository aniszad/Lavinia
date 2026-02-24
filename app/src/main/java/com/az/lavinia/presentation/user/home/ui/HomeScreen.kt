package com.az.lavinia.presentation.user.home.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.az.lavinia.R
import com.az.lavinia.domain.model.Pizza
import com.az.lavinia.presentation.admin.AdminMainActivity
import com.az.lavinia.presentation.user.home.ui.components.PizzaItem
import com.az.lavinia.presentation.user.home.viewmodel.HomeViewModel
import com.az.lavinia.ui.theme.BackgroundGray
import com.az.lavinia.ui.theme.LaviniaTheme
import com.az.lavinia.ui.theme.YellowAccent

@Composable
fun HomeScreen(
    navHostController: NavHostController,
    innerPadding: PaddingValues
) {
    val homeViewModel: HomeViewModel = hiltViewModel()
    val scrollState = rememberScrollState()
    val context = LocalContext.current
    val pizzaListResult by homeViewModel.pizzasList.collectAsState()
    val pizzaList = pizzaListResult?.getOrNull() ?: emptyList()
    val todaySpecial by homeViewModel.todaySpecial.collectAsState()
    val todaySpecialPizza = todaySpecial?.getOrNull()
    LaunchedEffect(Unit) {
        homeViewModel.getPizzasList()
        homeViewModel.getTodaysSpecial()
    }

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
            pizzaList
        )
        Spacer(modifier = Modifier.height(16.dp))
        if (todaySpecialPizza != null) {
            TodaySpecial(todaySpecialPizza)
        } else {
            Text(
                "No special pizza for today",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                textAlign = TextAlign.Center,
                fontSize = 16.sp,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        StoreGallerySection()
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
                .height(200.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
        ) {
                Image(
                    painter = painterResource(getDrawableResIdForPizza(pizza.name)),
                    contentDescription = pizza.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    contentScale = ContentScale.Fit
                )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(pizza.name, fontSize = 12.sp, color = Color.Black, fontWeight = FontWeight.Bold)
        Text(pizza.description, fontSize = 12.sp, color = Color.Black, textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 16.dp))
    }
}

@Composable
fun getDrawableResIdForPizza(name: String): Int {
    val lowerName = name.lowercase()
    return when {
        "canibala" in lowerName -> R.drawable.canibala
        "capriciosa" in lowerName -> R.drawable.capriciosa
        "carbonara" in lowerName -> R.drawable.carbonara
        "crispy" in lowerName -> R.drawable.crispy
        "diavola" in lowerName -> R.drawable.diavola
        "junior" in lowerName -> R.drawable.junior
        "margherita" in lowerName -> R.drawable.margherita
        "prosciutto" in lowerName && "funghi" in lowerName -> R.drawable.prosciutto_e_funghi
        "quattro" in lowerName && "formaggi" in lowerName -> R.drawable.quattro_formaggi
        "quattro" in lowerName && "stagioni" in lowerName -> R.drawable.quattro_stagioni
        "salami" in lowerName -> R.drawable.salami
        "tonno" in lowerName && "cipolla" in lowerName -> R.drawable.tonno_e_cipolla
        "vegetariana" in lowerName -> R.drawable.vegetariana
        "lavinia" in lowerName -> R.drawable.lavinia
        else -> R.drawable.placeholder_pizza
    }
}

@Composable
fun StoreGallerySection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        //main title
        Text(
            text = "Our Restaurant",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "Take a look inside our cozy pizzeria",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        //gallery images in grid view
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.height(400.dp) // maybe make this bigger later
        ) {
            items(4) { index ->
                GalleryImageCard(imageIndex = index + 1)
            }
        }
    }
}

@Composable
fun GalleryImageCard(imageIndex: Int) {
    val context = LocalContext.current
    // get image from drawable folder
    val imageResource = remember(imageIndex) {
        context.resources.getIdentifier(
            "im_store_$imageIndex",
            "drawable",
            context.packageName
        )
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            if (imageResource != 0) {
                Image(
                    painter = painterResource(id = imageResource),
                    contentDescription = "Restaurant Image $imageIndex",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                //add dark overlay at bottom
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.3f) // slight dark overlay
                                ),
                                startY = 0f,
                                endY = Float.POSITIVE_INFINITY
                            )
                        )
                )
            } else {
                //show placeholder when image doesnt exist
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Image,
                        contentDescription = "Image placeholder",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(48.dp)
                    )
                }
            }
        }
    }
}

//horizontal scroll version - takes less space
@Composable
fun StoreGalleryHorizontalSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Our Restaurant",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "Take a look inside our cozy pizzeria",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // gallery with horizontal scroll
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 4.dp)
        ) {
            items(6) { index ->
                GalleryImageCardHorizontal(imageIndex = index + 1)
            }
        }
    }
}

@Composable
fun GalleryImageCardHorizontal(imageIndex: Int) {
    val context = LocalContext.current
    val imageResource = remember(imageIndex) {
        context.resources.getIdentifier(
            "image$imageIndex",
            "drawable",
            context.packageName
        )
    }

    Card(
        modifier = Modifier
            .width(160.dp)
            .height(120.dp)
            .clickable {
                // add click later
            },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        if (imageResource != 0) {
            Image(
                painter = painterResource(id = imageResource),
                contentDescription = "Restaurant Image $imageIndex",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            //placeholder image
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Image,
                    contentDescription = "Image placeholder",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(32.dp)
                )
            }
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
                    subtitle = "lamineboudjema433@gmail.com",
                    onClick = {
                        val intent = Intent(Intent.ACTION_SENDTO).apply {
                            data = Uri.parse("lamineboudjema433@gmail.com")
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
                subtitle = "Strada cozia nr5",
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW).apply {
                        data = Uri.parse("geo:0,0?q=Strada+cozia+nr5")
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