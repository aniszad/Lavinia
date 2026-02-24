package com.az.lavinia.presentation.admin.adminmenu.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.az.lavinia.R
import com.az.lavinia.domain.model.Pizza
import com.az.lavinia.ui.theme.YellowAccent
import com.az.lavinia.ui.theme.DarkGray
import com.az.lavinia.ui.theme.TomatoRed

@Composable
fun AdminPizzaCard(
    pizza: Pizza,
    onDeleteOrderClicked: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.4f)
                    .height(150.dp)
                    .padding(12.dp)
            ) {
                Image(
                    painter = painterResource(id = getDrawableResIdForPizza(pizza.name)),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(126.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .padding(vertical = 12.dp, horizontal = 8.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text(
                        text = pizza.name,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = DarkGray
                        ),
                        maxLines = 2
                    )

                    Text(
                        text = "Fresh tomatoes, mozzarella & basil",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = DarkGray.copy(alpha = 0.7f)
                        ),
                        modifier = Modifier.padding(top = 4.dp),
                        maxLines = 2
                    )

                    Row(
                        modifier = Modifier.padding(top = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${ pizza.price} lei",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = TomatoRed
                            )
                        )
                    }
                }

                ElevatedButton(
                    onClick = { onDeleteOrderClicked.invoke() },
                    modifier = Modifier
                        .align(Alignment.End)
                        .wrapContentSize(),
                    colors = ButtonDefaults.elevatedButtonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black
                    ),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, TomatoRed),
                    elevation = ButtonDefaults.elevatedButtonElevation(
                        defaultElevation = 2.dp,
                        pressedElevation = 4.dp
                    )
                ) {
                    Text(
                        text = "Remove",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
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
fun PizzaCardPreview() {
    AdminPizzaCard(
        pizza = Pizza(
            id = "1",
            name = "Margherita",
            description = "Classic pizza with tomato sauce and cheese",
            price = 8.99,
            imageUrl = ""
        ),
        {}
    )
}
