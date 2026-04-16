package com.example.swiggy.data

import com.example.swiggy.model.Dish
import com.example.swiggy.model.Restaurant

object SampleData {
    val restaurants = listOf(
        Restaurant(
            id = "1",
            name = "Burger King",
            imageUrl = "https://images.unsplash.com/photo-1586190848861-99aa4a171e90?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8YnVyZ2VyJTIwa2luZ3xlbnwwfHwwfHx8MA%3D%3D",
            rating = 4.2,
            deliveryTime = "25-30 mins",
            cuisines = listOf("Burgers", "American"),
            priceRange = "₹200 for two",
            offers = "50% OFF up to ₹100"
        ),
        Restaurant(
            id = "2",
            name = "Pizza Hut",
            imageUrl = "https://plus.unsplash.com/premium_photo-1673439304183-8840bd0dc1bf?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8cGl6emF8ZW58MHx8MHx8fDA%3D",
            rating = 4.0,
            deliveryTime = "35-40 mins",
            cuisines = listOf("Pizza", "Italian"),
            priceRange = "₹400 for two",
            isVeg = true,
            offers = "Free delivery"
        ),
        Restaurant(
            id = "3",
            name = "Paradise Biryani",
            imageUrl = "https://plus.unsplash.com/premium_photo-1694141252774-c937d97641da?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8YmlyeWFuaXxlbnwwfHwwfHx8MA%3D%3D",
            rating = 4.5,
            deliveryTime = "20-25 mins",
            cuisines = listOf("Biryani", "Hyderabadi"),
            priceRange = "₹500 for two"
        )
    )

    val dishes = listOf(
        Dish(
            id = "d1",
            name = "Whopper Junior",
            price = 149.0,
            description = "The classic Whopper Junior with a flame-grilled beef patty.",
            imageUrl = "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?q=80&w=200&h=200&auto=format&fit=crop",
            isVeg = false,
            category = "Burgers"
        ),
        Dish(
            id = "d2",
            name = "Veggie Burger",
            price = 99.0,
            description = "Delicious vegetarian patty with fresh lettuce and mayo.",
            imageUrl = "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=200&h=200&auto=format&fit=crop",
            isVeg = true,
            category = "Burgers"
        ),
        Dish(
            id = "d3",
            name = "Margherita Pizza",
            price = 299.0,
            description = "Classic tomato and mozzarella cheese pizza.",
            imageUrl = "https://images.unsplash.com/photo-1604068549290-dea0e4a305ca?q=80&w=200&h=200&auto=format&fit=crop",
            isVeg = true,
            category = "Pizza"
        )
    )
}