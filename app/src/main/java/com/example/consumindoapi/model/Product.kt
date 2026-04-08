package com.example.consumindoapi.model

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
    val images: List<String>
)


