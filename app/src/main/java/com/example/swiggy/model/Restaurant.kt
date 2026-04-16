package com.example.swiggy.model

data class Restaurant(
    val id: String,
    val name: String,
    val imageUrl: String,
    val rating: Double,
    val deliveryTime: String,
    val cuisines: List<String>,
    val priceRange: String,
    val isVeg: Boolean = false,
    val offers: String? = null
)

data class Dish(
    val id: String,
    val name: String,
    val price: Double,
    val description: String,
    val imageUrl: String,
    val isVeg: Boolean,
    val category: String
)

data class CartItem(
    val dish: Dish,
    var quantity: Int
)