package com.example.electronicsshop.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.electronicsshop.ui.components.LoadingButton
import com.example.electronicsshop.utils.UiState
import com.example.electronicsshop.utils.asCurrency
import com.example.electronicsshop.viewmodel.CartViewModel
import com.example.electronicsshop.viewmodel.OrderViewModel

@Composable
fun CheckoutScreen(cartViewModel: CartViewModel, orderViewModel: OrderViewModel, onOrderComplete: () -> Unit) {
    val items by cartViewModel.items.collectAsStateWithLifecycle()
    val checkoutState by orderViewModel.checkoutState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    var address by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    val isLoading = checkoutState is UiState.Loading

    LaunchedEffect(checkoutState) {
        if (checkoutState is UiState.Error) {
            snackbarHostState.showSnackbar((checkoutState as UiState.Error).message)
            orderViewModel.clearMessage()
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Checkout", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Order total: ${items.sumOf { it.lineTotal }.asCurrency()}", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(value = address, onValueChange = { address = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Shipping address") })
        OutlinedTextField(value = phone, onValueChange = { phone = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Phone number") }, singleLine = true)
        LoadingButton(text = "Confirm Order", loading = isLoading, modifier = Modifier.fillMaxWidth(), onClick = {
            orderViewModel.placeOrder(items, address, phone) {
                cartViewModel.clear()
                onOrderComplete()
            }
        })
    }
    SnackbarHost(hostState = snackbarHostState)
}
