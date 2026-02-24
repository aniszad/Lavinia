package com.az.lavinia.domain.model

data class Pizza(
    val id: String?="",
    val name: String,
    val description: String,
    val price: Double,
    val imageUrl: String,
)
