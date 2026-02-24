package com.az.lavinia.domain.model

data class Order (
    val id: String = "",
    val customerId: String="",
    val customerPhone: String,
    val customerName: String,
    val pizzaName: String,
    val quantity: Int,
    val totalPrice: Double,
    val status: String,
    val orderDate: String,
    val customerAddress: String? = null
)