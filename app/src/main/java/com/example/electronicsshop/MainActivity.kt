package com.example.electronicsshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.electronicsshop.ui.navigation.Routes
import com.example.electronicsshop.ui.screens.AdminScreen
import com.example.electronicsshop.ui.screens.AuthScreen
import com.example.electronicsshop.ui.screens.CartScreen
import com.example.electronicsshop.ui.screens.CheckoutScreen
import com.example.electronicsshop.ui.screens.HomeScreen
import com.example.electronicsshop.ui.screens.ProductDetailsScreen
import com.example.electronicsshop.ui.screens.ProfileScreen
import com.example.electronicsshop.ui.theme.ElectronicsShopTheme
import com.example.electronicsshop.viewmodel.AuthViewModel
import com.example.electronicsshop.viewmodel.CartViewModel
import com.example.electronicsshop.viewmodel.OrderViewModel
import com.example.electronicsshop.viewmodel.ProductViewModel
import dagger.hilt.android.AndroidEntryPoint

// Entry point switches between authentication and the shopping experience.
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ElectronicsShopTheme {
                val user by authViewModel.user.collectAsStateWithLifecycle()
                if (user == null) AuthScreen(authViewModel) else ShopApp(authViewModel)
            }
        }
    }
}

@Composable
private fun ShopApp(authViewModel: AuthViewModel) {
    val navController = rememberNavController()
    val productViewModel: ProductViewModel = hiltViewModel()
    val orderViewModel: OrderViewModel = hiltViewModel()
    val cartViewModel: CartViewModel = viewModel()
    val bottomRoutes = listOf(Routes.HOME, Routes.CART, Routes.PROFILE)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            if (currentDestination?.route in bottomRoutes) {
                NavigationBar {
                    bottomRoutes.forEach { route ->
                        val selected = currentDestination?.hierarchy?.any { it.route == route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = when (route) {
                                        Routes.CART -> Icons.Default.ShoppingCart
                                        Routes.PROFILE -> Icons.Default.Person
                                        else -> Icons.Default.Home
                                    },
                                    contentDescription = route
                                )
                            },
                            label = { Text(route.replaceFirstChar { it.uppercase() }) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(navController = navController, startDestination = Routes.HOME, modifier = Modifier.padding(padding)) {
            composable(Routes.HOME) {
                HomeScreen(productViewModel, onProductClick = { navController.navigate(Routes.details(it)) }, onAddToCart = { cartViewModel.add(it) })
            }
            composable(Routes.DETAILS) { entry ->
                val productId = entry.arguments?.getString("productId").orEmpty()
                ProductDetailsScreen(product = productViewModel.product(productId), onAddToCart = { cartViewModel.add(it) })
            }
            composable(Routes.CART) { CartScreen(cartViewModel, onCheckout = { navController.navigate(Routes.CHECKOUT) }) }
            composable(Routes.CHECKOUT) {
                CheckoutScreen(cartViewModel, orderViewModel, onOrderComplete = {
                    navController.navigate(Routes.PROFILE) { popUpTo(Routes.HOME) }
                })
            }
            composable(Routes.PROFILE) { ProfileScreen(authViewModel, orderViewModel, onAdminClick = { navController.navigate(Routes.ADMIN) }) }
            composable(Routes.ADMIN) { AdminScreen(productViewModel) }
        }
    }
}

