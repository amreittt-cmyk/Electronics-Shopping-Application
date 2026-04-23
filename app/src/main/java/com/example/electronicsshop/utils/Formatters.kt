package com.example.electronicsshop.utils

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Double.asCurrency(): String = NumberFormat.getCurrencyInstance(Locale.US).format(this)
fun Long.asDate(): String = SimpleDateFormat("MMM dd, yyyy", Locale.US).format(Date(this))
