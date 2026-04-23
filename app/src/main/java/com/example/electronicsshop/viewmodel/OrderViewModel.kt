package com.example.electronicsshop.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.electronicsshop.data.model.CartItem
import com.example.electronicsshop.data.model.Order
import com.example.electronicsshop.data.repository.OrderRepository
import com.example.electronicsshop.utils.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class OrderViewModel @Inject constructor(private val repository: OrderRepository) : ViewModel() {
    private val refreshKey = MutableStateFlow(0)
    val orders: StateFlow<List<Order>> = refreshKey.flatMapLatest { repository.observeOrders() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _checkoutState = MutableStateFlow<UiState<Unit>?>(null)
    val checkoutState: StateFlow<UiState<Unit>?> = _checkoutState.asStateFlow()

    fun placeOrder(items: List<CartItem>, address: String, phone: String, onSuccess: () -> Unit) {
        val validationError = when {
            items.isEmpty() -> "Your cart is empty."
            address.isBlank() -> "Enter a shipping address."
            phone.length < 7 -> "Enter a valid phone number."
            else -> null
        }
        if (validationError != null) {
            _checkoutState.value = UiState.Error(validationError)
            return
        }
        viewModelScope.launch {
            _checkoutState.value = UiState.Loading
            runCatching { repository.placeOrder(items, address, phone) }
                .onSuccess {
                    _checkoutState.value = UiState.Success(Unit)
                    refreshKey.value += 1
                    onSuccess()
                }
                .onFailure { error -> _checkoutState.value = UiState.Error(error.message ?: "Order failed.") }
        }
    }

    fun clearMessage() { _checkoutState.value = null }
}
