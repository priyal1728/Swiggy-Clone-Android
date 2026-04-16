package com.example.swiggy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.swiggy.model.CartItem
import com.example.swiggy.navigation.Screen
import com.example.swiggy.ui.screens.*
import com.example.swiggy.ui.theme.SwiggyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SwiggyTheme {
                val navController = rememberNavController()
                val cartItems = remember { mutableStateListOf<CartItem>() }

                NavHost(
                    navController = navController,
                    startDestination = Screen.Splash.route
                ) {
                    composable(Screen.Splash.route) {
                        SplashScreen(onTimeout = {
                            navController.navigate(Screen.Login.route) {
                                popUpTo(Screen.Splash.route) { inclusive = true }
                            }
                        })
                    }
                    composable(Screen.Login.route) {
                        LoginScreen(onContinue = { phoneNumber ->
                            navController.navigate(Screen.OTP.createRoute(phoneNumber))
                        })
                    }
                    composable(Screen.OTP.route) { backStackEntry ->
                        val phoneNumber = backStackEntry.arguments?.getString("phoneNumber")
                        OTPScreen(
                            phoneNumber = phoneNumber,
                            onBackClick = { navController.popBackStack() },
                            onVerifyClick = {
                                navController.navigate(Screen.Home.route) {
                                    popUpTo(Screen.Login.route) { inclusive = true }
                                }
                            }
                        )
                    }
                    composable(Screen.Home.route) {
                        HomeScreen(
                            onRestaurantClick = { id ->
                                navController.navigate(Screen.RestaurantDetail.createRoute(id))
                            },
                            onSearchClick = {
                                navController.navigate(Screen.Search.route)
                            },
                            onProfileClick = {
                                navController.navigate(Screen.Profile.route)
                            }
                        )
                    }
                    composable(Screen.Search.route) {
                        SearchScreen(
                            onBackClick = { navController.popBackStack() },
                            onRestaurantClick = { id ->
                                navController.navigate(Screen.RestaurantDetail.createRoute(id))
                            }
                        )
                    }
                    composable(Screen.RestaurantDetail.route) { backStackEntry ->
                        val restaurantId = backStackEntry.arguments?.getString("restaurantId")
                        RestaurantDetailScreen(
                            restaurantId = restaurantId,
                            onBackClick = { navController.popBackStack() },
                            onAddToCart = { dish ->
                                val existing = cartItems.find { it.dish.id == dish.id }
                                if (existing != null) {
                                    existing.quantity++
                                } else {
                                    cartItems.add(CartItem(dish, 1))
                                }
                                navController.navigate(Screen.Cart.route)
                            }
                        )
                    }
                    composable(Screen.Cart.route) {
                        CartScreen(
                            cartItems = cartItems,
                            onBackClick = { navController.popBackStack() },
                            onCheckoutClick = {
                                navController.navigate(Screen.Address.route)
                            }
                        )
                    }
                    composable(Screen.Address.route) {
                        AddressScreen(
                            onBackClick = { navController.popBackStack() },
                            onAddressSelected = {
                                navController.navigate(Screen.Payment.route)
                            }
                        )
                    }
                    composable(Screen.Payment.route) {
                        val total = cartItems.sumOf { it.dish.price * it.quantity }
                        PaymentScreen(
                            totalAmount = total,
                            onBackClick = { navController.popBackStack() },
                            onPaymentComplete = {
                                navController.navigate(Screen.Success.route) {
                                    popUpTo(Screen.Home.route) { inclusive = false }
                                }
                            }
                        )
                    }
                    composable(Screen.Success.route) {
                        OrderSuccessScreen(
                            onTrackOrderClick = {
                                val orderId = "SW" + (10000..99999).random()
                                cartItems.clear()
                                navController.navigate(Screen.OrderTracking.createRoute(orderId)) {
                                    popUpTo(Screen.Home.route)
                                }
                            },
                            onContinueShoppingClick = {
                                cartItems.clear()
                                navController.navigate(Screen.Home.route) {
                                    popUpTo(Screen.Home.route) { inclusive = true }
                                }
                            }
                        )
                    }
                    composable(Screen.OrderTracking.route) { backStackEntry ->
                        val orderId = backStackEntry.arguments?.getString("orderId")
                        OrderTrackingScreen(
                            orderId = orderId,
                            onBackClick = {
                                navController.navigate(Screen.Home.route) {
                                    popUpTo(Screen.Home.route) { inclusive = true }
                                }
                            }
                        )
                    }
                    composable(Screen.Profile.route) {
                        ProfileScreen(
                            onBackClick = { navController.popBackStack() },
                            onLogoutClick = {
                                navController.navigate(Screen.Login.route) {
                                    popUpTo(0) { inclusive = true }
                                }
                            },
                            onEditProfileClick = {
                                navController.navigate(Screen.EditProfile.route)
                            },
                            onOptionClick = { route ->
                                navController.navigate(route)
                            }
                        )
                    }
                    composable(Screen.EditProfile.route) {
                        EditProfileScreen(
                            onBackClick = { navController.popBackStack() },
                            onSaveClick = {
                                // In a real app, update user data
                                navController.popBackStack()
                            }
                        )
                    }
                    composable(Screen.Orders.route) {
                        CommonProfileDetailScreen("My Orders", onBackClick = { navController.popBackStack() })
                    }
                    composable(Screen.Favorites.route) {
                        CommonProfileDetailScreen("Favorites", onBackClick = { navController.popBackStack() })
                    }
                    composable(Screen.Addresses.route) {
                        CommonProfileDetailScreen(
                            title = "Addresses",
                            onBackClick = { navController.popBackStack() },
                            onEditAddressClick = { addressType ->
                                navController.navigate(Screen.EditAddress.createRoute(addressType))
                            }
                        )
                    }
                    composable(Screen.EditAddress.route) { backStackEntry ->
                        val addressType = backStackEntry.arguments?.getString("addressType")
                        EditAddressScreen(
                            addressType = addressType,
                            onBackClick = { navController.popBackStack() },
                            onSaveClick = {
                                // Logic to save the updated address
                                navController.popBackStack()
                            }
                        )
                    }
                    composable(Screen.Payments.route) {
                        CommonProfileDetailScreen("Payments", onBackClick = { navController.popBackStack() })
                    }
                    composable(Screen.Ratings.route) {
                        CommonProfileDetailScreen("Ratings", onBackClick = { navController.popBackStack() })
                    }
                    composable(Screen.Help.route) {
                        CommonProfileDetailScreen("Help", onBackClick = { navController.popBackStack() })
                    }
                }
            }
        }
    }
}