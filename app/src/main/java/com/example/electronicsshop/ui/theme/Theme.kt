package com.example.electronicsshop.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ShopColors = lightColorScheme(
    primary = Color(0xFF0F766E),
    secondary = Color(0xFFF59E0B),
    tertiary = Color(0xFF2563EB),
    background = Color(0xFFF8FAFC),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color(0xFF1F2937)
)

@Composable
fun ElectronicsShopTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = ShopColors, typography = MaterialTheme.typography, content = content)
}
