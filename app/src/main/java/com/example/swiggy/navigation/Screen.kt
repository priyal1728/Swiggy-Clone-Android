package com.example.swiggy.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object OTP : Screen("otp/{phoneNumber}") {
        fun createRoute(phoneNumber: String) = "otp/$phoneNumber"
    }
    object Home : Screen("home")
    object Search : Screen("search")
    object Cart : Screen("cart")
    object Address : Screen("address")
    object Payment : Screen("payment")
    object Success : Screen("success")
    object Profile : Screen("profile")
    object EditProfile : Screen("edit_profile")
    object Orders : Screen("orders")
    object Favorites : Screen("favorites")
    object Addresses : Screen("addresses")
    object EditAddress : Screen("edit_address/{addressType}") {
        fun createRoute(addressType: String) = "edit_address/$addressType"
    }
    object Payments : Screen("payments")
    object Help : Screen("help")
    object Ratings : Screen("ratings")
    object RestaurantDetail : Screen("restaurant/{restaurantId}") {
        fun createRoute(restaurantId: String) = "restaurant/$restaurantId"
    }
    object OrderTracking : Screen("tracking/{orderId}") {
        fun createRoute(orderId: String) = "tracking/$orderId"
    }
}