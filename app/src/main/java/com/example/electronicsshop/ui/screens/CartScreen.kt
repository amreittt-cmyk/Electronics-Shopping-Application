package com.example.electronicsshop.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.electronicsshop.utils.asCurrency
import com.example.electronicsshop.viewmodel.CartViewModel

@Composable
fun CartScreen(cartViewModel: CartViewModel, onCheckout: () -> Unit) {
    val items by cartViewModel.items.collectAsStateWithLifecycle()
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Your cart", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        if (items.isEmpty()) {
            Text("Your cart is empty.")
        } else {
            LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(items, key = { it.product.id }) { item ->
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.product.name, fontWeight = FontWeight.SemiBold)
                                Text(item.lineTotal.asCurrency(), color = MaterialTheme.colorScheme.primary)
                            }
                            IconButton(onClick = { cartViewModel.updateQuantity(item.product.id, item.quantity - 1) }) { Icon(Icons.Default.Remove, "Decrease") }
                            Text(item.quantity.toString())
                            IconButton(onClick = { cartViewModel.updateQuantity(item.product.id, item.quantity + 1) }) { Icon(Icons.Default.Add, "Increase") }
                            IconButton(onClick = { cartViewModel.remove(item.product.id) }) { Icon(Icons.Default.Delete, "Remove") }
                        }
                        HorizontalDivider()
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("Total", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.weight(1f))
                Text(cartViewModel.total.asCurrency(), style = MaterialTheme.typography.titleLarge)
            }
            Button(onClick = onCheckout, modifier = Modifier.fillMaxWidth()) { Text("Checkout") }
        }
    }
}
