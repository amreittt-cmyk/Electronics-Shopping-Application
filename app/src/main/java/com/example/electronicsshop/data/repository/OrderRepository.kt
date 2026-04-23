package com.example.electronicsshop.data.repository

import com.example.electronicsshop.data.model.CartItem
import com.example.electronicsshop.data.model.Order
import com.example.electronicsshop.data.model.OrderItem
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

// Repository converts cart items into Firestore order documents and streams order history.
class OrderRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val authRepository: AuthRepository
) {
    private val ordersRef = firestore.collection("orders")

    suspend fun placeOrder(cartItems: List<CartItem>, address: String, phone: String) {
        val uid = authRepository.userId() ?: error("You must be logged in to place an order.")
        val id = ordersRef.document().id
        val order = Order(
            id = id,
            userId = uid,
            userEmail = authRepository.userEmail(),
            items = cartItems.map { item -> OrderItem(item.product.id, item.product.name, item.product.price, item.quantity) },
            total = cartItems.sumOf { it.lineTotal },
            shippingAddress = address.trim(),
            phone = phone.trim()
        )
        ordersRef.document(id).set(order).await()
    }

    fun observeOrders(): Flow<List<Order>> = callbackFlow {
        val uid = authRepository.userId()
        if (uid == null) {
            trySend(emptyList())
            close()
            return@callbackFlow
        }
        val registration = ordersRef.whereEqualTo("userId", uid)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val orders = snapshot?.documents
                    ?.mapNotNull { document -> document.toObject(Order::class.java)?.copy(id = document.id) }
                    .orEmpty()
                trySend(orders)
            }
        awaitClose { registration.remove() }
    }
}

