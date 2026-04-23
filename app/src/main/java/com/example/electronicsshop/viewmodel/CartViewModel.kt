package com.example.electronicsshop.viewmodel

import androidx.lifecycle.ViewModel
import com.example.electronicsshop.data.model.CartItem
import com.example.electronicsshop.data.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Local cart state is kept in memory with StateFlow for instant Compose updates.
class CartViewModel : ViewModel() {
    private val _items = MutableStateFlow<List<CartItem>>(emptyList())
    val items: StateFlow<List<CartItem>> = _items.asStateFlow()
    val total: Double get() = _items.value.sumOf { it.lineTotal }

    fun add(product: Product) {
        _items.update { current ->
            val existing = current.firstOrNull { it.product.id == product.id }
            if (existing == null) current + CartItem(product) else current.map { if (it.product.id == product.id) it.copy(quantity = it.quantity + 1) else it }
        }
    }

    fun updateQuantity(productId: String, quantity: Int) {
        _items.update { current -> current.map { if (it.product.id == productId) it.copy(quantity = quantity.coerceAtLeast(1)) else it } }
    }

    fun remove(productId: String) { _items.update { current -> current.filterNot { it.product.id == productId } } }
    fun clear() { _items.value = emptyList() }
}

