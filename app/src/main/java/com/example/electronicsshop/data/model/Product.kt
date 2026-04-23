package com.example.electronicsshop.data.model

data class Product(
    val id: String = "",
    val name: String = "",
    val category: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val price: Double = 0.0,
    val stock: Int = 0
)
