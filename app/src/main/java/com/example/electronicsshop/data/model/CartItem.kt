package com.example.electronicsshop.data.model

data class CartItem(
    val product: Product = Product(),
    val quantity: Int = 1
) {
    val lineTotal: Double get() = product.price * quantity
}
