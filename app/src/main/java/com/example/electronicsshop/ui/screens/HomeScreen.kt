package com.example.electronicsshop.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.electronicsshop.data.model.Product
import com.example.electronicsshop.ui.components.ProductCard
import com.example.electronicsshop.viewmodel.ProductViewModel

@Composable
fun HomeScreen(productViewModel: ProductViewModel, onProductClick: (String) -> Unit, onAddToCart: (Product) -> Unit) {
    val products by productViewModel.filteredProducts.collectAsStateWithLifecycle()
    val categories by productViewModel.categories.collectAsStateWithLifecycle()
    val query by productViewModel.searchQuery.collectAsStateWithLifecycle()
    val selected by productViewModel.selectedCategory.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Shop electronics", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        OutlinedTextField(value = query, onValueChange = { productViewModel.searchQuery.value = it }, modifier = Modifier.fillMaxWidth(), leadingIcon = { Icon(Icons.Default.Search, null) }, label = { Text("Search phones, laptops, accessories") }, singleLine = true)
        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categories.forEach { category -> FilterChip(selected = selected == category, onClick = { productViewModel.selectedCategory.value = category }, label = { Text(category) }) }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(products, key = { it.id }) { product -> ProductCard(product = product, onClick = { onProductClick(product.id) }, onAddToCart = { onAddToCart(product) }) }
        }
    }
}
