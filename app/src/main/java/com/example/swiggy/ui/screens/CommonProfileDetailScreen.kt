package com.example.swiggy.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.swiggy.data.SampleData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonProfileDetailScreen(
    title: String,
    onBackClick: () -> Unit,
    onEditAddressClick: (String) -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Fastfood,
                            contentDescription = null,
                            tint = Color(0xFFE46D47),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "SWIGGY",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFFE46D47)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(title, style = MaterialTheme.typography.titleMedium)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            when (title) {
                "My Orders" -> OrdersList()
                "Favorites" -> FavoritesList()
                "Ratings" -> RatingsView()
                "Payments" -> PaymentsList()
                "Addresses" -> AddressesList(onEditAddressClick)
                "Help" -> HelpView()
                else -> Text("Details for $title will appear here.")
            }
        }
    }
}

@Composable
fun PaymentsList() {
    Column(modifier = Modifier.fillMaxSize()) {
        Text("Saved Payment Methods", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 8.dp))
        PaymentOptionItem(Icons.Default.CreditCard, "Visa **** 1234") {}
        PaymentOptionItem(Icons.Default.AccountBalanceWallet, "Paytm Wallet") {}
        
        Spacer(modifier = Modifier.height(16.dp))
        Text("Other Options", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 8.dp))
        PaymentOptionItem(Icons.Default.QrCode, "UPI Methods (GPay, PhonePe)") {}
        PaymentOptionItem(Icons.Default.Money, "Cash on Delivery") {}
        
        Spacer(modifier = Modifier.height(16.dp))
        PaymentOptionItem(Icons.Default.Add, "Add New Payment Method") {}
    }
}

@Composable
fun AddressesList(onEditAddressClick: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        AddressItemWithEdit(Icons.Default.Home, "Home", "H.No 123, Jubilee Hills, Hyderabad") {
            onEditAddressClick("Home")
        }
        AddressItemWithEdit(Icons.Default.Work, "Work", "Building 5, Mindspace, Madhapur") {
            onEditAddressClick("Work")
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE46D47))
        ) {
            Text("ADD NEW ADDRESS")
        }
    }
}

@Composable
fun AddressItemWithEdit(icon: ImageVector, title: String, address: String, onEditClick: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = Color.Gray)
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(address, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            TextButton(onClick = onEditClick) {
                Text("EDIT", color = Color(0xFFE46D47), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun HelpView() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(Icons.Default.SupportAgent, contentDescription = null, tint = Color(0xFFE46D47), modifier = Modifier.size(64.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text("How can we help you?", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(onClick = {}) { Text("Chat with us") }
        OutlinedButton(onClick = {}) { Text("FAQs") }
    }
}

@Composable
fun OrdersList() {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(SampleData.restaurants.take(2)) { restaurant ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(restaurant.name, fontWeight = FontWeight.Bold)
                        Text("Delivered on 12 Apr, 2024", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                        Text("₹450", fontWeight = FontWeight.Medium)
                    }
                    Button(onClick = { }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE46D47))) {
                        Text("REORDER", fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun FavoritesList() {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(SampleData.restaurants.take(1)) { restaurant ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(restaurant.name, fontWeight = FontWeight.Bold)
                    Text(restaurant.cuisines.joinToString(", "), color = Color.Gray)
                }
            }
        }
    }
}

@Composable
fun RatingsView() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFB300), modifier = Modifier.size(64.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text("Your Average Rating: 4.8", fontWeight = FontWeight.Bold)
        Text("Thank you for being a great customer!", color = Color.Gray)
    }
}