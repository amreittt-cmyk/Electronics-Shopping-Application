package com.example.electronicsshop.data

import com.example.electronicsshop.data.model.Product

object SampleProducts {
    val products = listOf(
        Product("phone_pixel_9", "Pixel 9 Pro", "Phones", "Flagship Android phone with a bright OLED display and powerful AI camera tools.", "https://images.unsplash.com/photo-1598327105666-5b89351aff97?w=900", 999.0, 20),
        Product("phone_galaxy_s25", "Galaxy S25 Ultra", "Phones", "Premium phone with stylus support, fast performance, and long zoom photography.", "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=900", 1199.0, 15),
        Product("laptop_zenbook_14", "ZenBook 14 OLED", "Laptops", "Thin productivity laptop with OLED display, all-day battery, and fast SSD storage.", "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=900", 1299.0, 12),
        Product("laptop_macbook_air", "MacBook Air 13", "Laptops", "Silent, lightweight laptop for students, creators, and everyday work.", "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=900", 1099.0, 10),
        Product("buds_noise_free", "NoiseFree Buds", "Accessories", "Wireless earbuds with active noise cancellation and compact charging case.", "https://images.unsplash.com/photo-1606220588913-b3aacb4d2f46?w=900", 149.0, 45),
        Product("watch_fit_plus", "FitPlus Smartwatch", "Accessories", "Fitness tracking, notifications, sleep reports, and seven-day battery life.", "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=900", 229.0, 30)
    )
}
