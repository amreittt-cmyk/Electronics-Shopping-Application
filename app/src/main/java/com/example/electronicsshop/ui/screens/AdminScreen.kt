package com.example.electronicsshop.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.electronicsshop.data.model.Product
import com.example.electronicsshop.utils.asCurrency
import com.example.electronicsshop.viewmodel.ProductViewModel

@Composable
fun AdminScreen(productViewModel: ProductViewModel) {
    val products by productViewModel.filteredProducts.collectAsStateWithLifecycle()
    var name by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Phones") }
    var price by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Admin products", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        OutlinedTextField(name, { name = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Name") })
        OutlinedTextField(category, { category = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Category") })
        OutlinedTextField(price, { price = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Price") })
        OutlinedTextField(description, { description = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Description") })
        OutlinedTextField(imageUrl, { imageUrl = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Image URL") })
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                productViewModel.saveProduct(Product(name = name, category = category, description = description, imageUrl = imageUrl, price = price.toDoubleOrNull() ?: 0.0, stock = 10))
                name = ""; price = ""; description = ""; imageUrl = ""
            }) { Icon(Icons.Default.Save, null); Text("Save") }
            OutlinedButton(onClick = { productViewModel.seedProducts() }) { Text("Seed sample data") }
        }
        HorizontalDivider()
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(products, key = { it.id }) { product ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(product.name, fontWeight = FontWeight.SemiBold)
                        Text("${product.category} - ${product.price.asCurrency()}")
                    }
                    IconButton(onClick = { productViewModel.deleteProduct(product.id) }) { Icon(Icons.Default.Delete, "Delete product") }
                }
            }
        }
    }
}
