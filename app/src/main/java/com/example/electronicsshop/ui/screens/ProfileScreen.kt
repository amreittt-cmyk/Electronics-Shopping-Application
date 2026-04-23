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
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.electronicsshop.utils.asCurrency
import com.example.electronicsshop.utils.asDate
import com.example.electronicsshop.viewmodel.AuthViewModel
import com.example.electronicsshop.viewmodel.OrderViewModel

@Composable
fun ProfileScreen(authViewModel: AuthViewModel, orderViewModel: OrderViewModel, onAdminClick: () -> Unit) {
    val user by authViewModel.user.collectAsStateWithLifecycle()
    val orders by orderViewModel.orders.collectAsStateWithLifecycle()
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Profile", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(user?.email.orEmpty(), style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = onAdminClick) { Icon(Icons.Default.AdminPanelSettings, null); Text("Admin") }
            Button(onClick = { authViewModel.logout() }) { Icon(Icons.Default.Logout, null); Text("Logout") }
        }
        HorizontalDivider()
        Text("Order history", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
        if (orders.isEmpty()) {
            Text("No orders yet.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(orders, key = { it.id }) { order ->
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(order.createdAt.asDate(), fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.weight(1f))
                            Text(order.total.asCurrency(), color = MaterialTheme.colorScheme.primary)
                        }
                        Text("${order.items.size} item(s) - ${order.status}")
                    }
                }
            }
        }
    }
}
