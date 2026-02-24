package com.az.lavinia.presentation.user.home.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.az.lavinia.R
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
            modifier = Modifier.size(80.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White,
            )
        ) {
            val imageResId = getDrawableResIdForPizza(pizza.name)
            Image(
                painter = painterResource(id = imageResId),
                contentDescription = pizza.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(pizza.name, fontSize = 12.sp, color = Color.Black)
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


@Preview
@Composable
fun PizzaItemPreview() {
    PizzaItem(
        pizza = Pizza(
            id = "1",
            name = "Margherita",
            description = "Classic pizza with tomato sauce and cheese",
            price = 8.99,
            imageUrl = ""
        )
    )
}