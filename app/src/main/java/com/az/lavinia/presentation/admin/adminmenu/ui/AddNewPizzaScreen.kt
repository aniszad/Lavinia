package com.az.lavinia.presentation.admin.adminmenu.ui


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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.az.lavinia.domain.model.Pizza
import com.az.lavinia.presentation.admin.adminmenu.viewmodel.AdminMenuViewModel
import com.az.lavinia.ui.theme.BackgroundGray
import com.az.lavinia.ui.theme.CheeseBeige
import com.az.lavinia.ui.theme.DarkGray
import com.az.lavinia.ui.theme.Orange

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddNewPizzaScreen(
    navHostController: NavHostController,
    innerPadding: PaddingValues = PaddingValues(0.dp)
) {

    val adminMenuViewModel : AdminMenuViewModel = hiltViewModel()
    val name by adminMenuViewModel.name.collectAsState()
    val description by adminMenuViewModel.description.collectAsState()
    val price by adminMenuViewModel.price.collectAsState()
    val imageUrl by adminMenuViewModel.imageUrl.collectAsState()

    val nameError by adminMenuViewModel.nameError.collectAsState()
    val descriptionError by adminMenuViewModel.descriptionError.collectAsState()
    val priceError by adminMenuViewModel.priceError.collectAsState()

    val context = LocalContext.current
    val addNewPizzaResult by adminMenuViewModel.addNewPizzaResult.collectAsState()

    LaunchedEffect(addNewPizzaResult) {
        addNewPizzaResult?.let { result ->
            if (result.isSuccess) {
                // Show toast and close screen
                Toast.makeText(context, "Pizza Added successfully!", Toast.LENGTH_SHORT).show()
                navHostController.popBackStack() // close current screen
            } else if (result.isFailure) {
                // Handle failure (optional)
                val error = result.exceptionOrNull()
                Toast.makeText(context, "Failed: ${error?.message ?: "Unknown error"}", Toast.LENGTH_SHORT).show()
            }
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
    ) {
        TopAppBar(
            title = {
                Text(
                    text = "Add New Pizza",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            },
            navigationIcon = {
                IconButton(onClick = { navHostController.navigateUp() }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.White
            )
        )

        // Form Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Image Upload Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        modifier = Modifier.size(100.dp),
                        color = CheeseBeige,
                        shape = CircleShape
                    ) {
                        Box(
                            contentAlignment = Alignment.Center
                        ) {
                            if (imageUrl.isBlank()) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Add Image",
                                    modifier = Modifier.size(40.dp),
                                    tint = DarkGray
                                )
                            } else {
                                Text(
                                    text = "🍕",
                                    fontSize = 40.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = { /* Handle image selection */ },
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Orange
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = if (imageUrl.isBlank()) "Select Image" else "Change Image",
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Pizza Name
            OutlinedTextField(
                value = name,
                onValueChange = {
                    adminMenuViewModel.name.value = it
                    adminMenuViewModel.nameError.value = false
                },
                label = { Text("Pizza Name") },
                placeholder = { Text("e.g., Margherita Pizza") },
                modifier = Modifier.fillMaxWidth(),
                isError = nameError,
                supportingText = if (nameError) {
                    { Text("Pizza name is required", color = Color.Red) }
                } else null,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Orange,
                    focusedLabelColor = Orange,
                    cursorColor = Orange
                ),
                shape = RoundedCornerShape(8.dp)
            )

            // Description
            OutlinedTextField(
                value = description,
                onValueChange = {
                    adminMenuViewModel.description.value = it
                    adminMenuViewModel.descriptionError.value = false
                },
                label = { Text("Description") },
                placeholder = { Text("Describe your pizza...") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 5,
                isError = descriptionError,
                supportingText = if (descriptionError) {
                    { Text("Description is required", color = Color.Red) }
                } else null,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Orange,
                    focusedLabelColor = Orange,
                    cursorColor = Orange
                ),
                shape = RoundedCornerShape(8.dp)
            )

            // Price
            OutlinedTextField(
                value = price,
                onValueChange = {
                    adminMenuViewModel.price.value = it
                    adminMenuViewModel.priceError.value = false
                },
                label = { Text("Price ($)") },
                placeholder = { Text("0.00") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                isError = priceError,
                supportingText = if (priceError) {
                    { Text("Valid price is required", color = Color.Red) }
                } else null,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Orange,
                    focusedLabelColor = Orange,
                    cursorColor = Orange
                ),
                shape = RoundedCornerShape(8.dp)
            )

            // Image URL (Optional)
            OutlinedTextField(
                value = imageUrl,
                onValueChange = { adminMenuViewModel.imageUrl.value = it },
                label = { Text("Image URL (Optional)") },
                placeholder = { Text("") },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Orange,
                    focusedLabelColor = Orange,
                    cursorColor = Orange
                ),
                shape = RoundedCornerShape(8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Cancel Button
                OutlinedButton(
                    onClick = { navHostController.navigateUp() },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = DarkGray
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Cancel",
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }

                Button(
                    onClick = {
                        adminMenuViewModel.nameError.value = name.isBlank()
                        adminMenuViewModel.descriptionError.value = description.isBlank()
                        adminMenuViewModel.priceError.value = price.isBlank() || price.toDoubleOrNull() == null

                        if (!nameError && !descriptionError && !priceError) {
                            val pizza = Pizza(
                                name = name,
                                description = description,
                                price = price.toDouble(),
                                imageUrl = imageUrl.ifBlank { "" }
                            )
                            // Save pizza logic here
                            adminMenuViewModel.addNewPizza(pizza)
                        }
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Orange,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Save Pizza",
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }

            // Bottom spacing
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddPizzaScreenPreview() {
    AddNewPizzaScreen(navHostController = rememberNavController())
}