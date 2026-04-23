package com.example.electronicsshop.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.electronicsshop.data.model.Product
import com.example.electronicsshop.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

// ViewModel combines products, search text, and category filters for the home screen.
@HiltViewModel
class ProductViewModel @Inject constructor(private val repository: ProductRepository) : ViewModel() {
    private val products = repository.observeProducts().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val searchQuery = MutableStateFlow("")
    val selectedCategory = MutableStateFlow("All")
    val errorMessage = MutableStateFlow<String?>(null)
    val isBusy = MutableStateFlow(false)

    val categories: StateFlow<List<String>> = combine(products, selectedCategory) { items, _ ->
        listOf("All") + items.map { it.category }.distinct().sorted()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), listOf("All"))

    val filteredProducts: StateFlow<List<Product>> = combine(products, searchQuery, selectedCategory) { items, query, category ->
        items.filter { product ->
            val matchesSearch = query.isBlank() || product.name.contains(query, true) || product.description.contains(query, true)
            val matchesCategory = category == "All" || product.category == category
            matchesSearch && matchesCategory
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun product(productId: String): Product? = products.value.firstOrNull { it.id == productId }
    fun seedProducts() = runAdminAction { repository.seedProducts() }
    fun saveProduct(product: Product) = runAdminAction { repository.upsertProduct(product) }
    fun deleteProduct(productId: String) = runAdminAction { repository.deleteProduct(productId) }

    private fun runAdminAction(block: suspend () -> Unit) {
        viewModelScope.launch {
            isBusy.value = true
            runCatching { block() }.onFailure { error -> errorMessage.value = error.message ?: "Something went wrong." }
            isBusy.value = false
        }
    }
}

