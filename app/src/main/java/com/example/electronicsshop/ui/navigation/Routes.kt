package com.example.electronicsshop.ui.navigation

object Routes {
    const val HOME = "home"
    const val CART = "cart"
    const val CHECKOUT = "checkout"
    const val PROFILE = "profile"
    const val ADMIN = "admin"
    const val DETAILS = "details/{productId}"
    fun details(productId: String) = "details/$productId"
}
