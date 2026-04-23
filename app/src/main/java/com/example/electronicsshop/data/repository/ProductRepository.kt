package com.example.electronicsshop.data.repository

import com.example.electronicsshop.data.SampleProducts
import com.example.electronicsshop.data.model.Product
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

// Repository hides Firestore reads/writes and provides sample data when Firestore is empty.
class ProductRepository @Inject constructor(private val firestore: FirebaseFirestore) {
    private val productsRef = firestore.collection("products")

    fun observeProducts(): Flow<List<Product>> = callbackFlow {
        val registration = productsRef.addSnapshotListener { snapshot, error ->
            if (error != null) {
                trySend(SampleProducts.products)
                return@addSnapshotListener
            }
            val products = snapshot?.documents
                ?.mapNotNull { document -> document.toObject(Product::class.java)?.copy(id = document.id) }
                .orEmpty()
            trySend(products.ifEmpty { SampleProducts.products })
        }
        awaitClose { registration.remove() }
    }

    suspend fun upsertProduct(product: Product) {
        val id = product.id.ifBlank { productsRef.document().id }
        productsRef.document(id).set(product.copy(id = id)).await()
    }

    suspend fun deleteProduct(productId: String) = productsRef.document(productId).delete().await()

    suspend fun seedProducts() {
        SampleProducts.products.forEach { product -> productsRef.document(product.id).set(product).await() }
    }
}

