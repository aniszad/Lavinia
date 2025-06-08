package com.az.lavinia.presentation.user.home.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.az.lavinia.domain.model.Pizza

@Composable
fun PizzaItem(pizza: Pizza) {
    Column(
        modifier = Modifier
            .wrapContentSize()
            .padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier
                .size(80.dp)
        ) {
            if(pizza.imageUrl.isNotEmpty()) {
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
    }
}

@Preview
@Composable
fun PizzaItemPreview() {
    PizzaItem(
        pizza = Pizza(
            id = 1,
            name = "Margherita",
            description = "Classic pizza with tomato sauce and cheese",
            price = 8.99,
            imageUrl = ""
        )
    )
}