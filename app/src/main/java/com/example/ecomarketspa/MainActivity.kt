package com.example.ecomarketspa
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ecomarketspa.ui.screens.login.LoginScreen
import com.example.ecomarketspa.ui.screens.profile.ProfileScreen
import com.example.ecomarketspa.ui.screens.product.ProductListScreen
import com.example.ecomarketspa.ui.screens.category.CategoryScreen
import com.example.ecomarketspa.ui.screens.order.OrderListScreen
import com.example.ecomarketspa.ui.screens.payment.PaymentScreen
import com.example.ecomarketspa.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EcoMarketApp()
        }
    }
}

@Composable
fun EcoMarketApp() {
    val navController = rememberNavController()
    val viewModel = remember { AuthViewModel() }

    Scaffold(
        bottomBar = { BottomNavBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "login",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("login") { LoginScreen(navController, viewModel) }
            composable("profile") { ProfileScreen(navController, viewModel) }

            composable("products") { ProductListScreen(navController) }
            composable("categories") { CategoryScreen(navController) }
            composable("orders") { OrderListScreen(navController) }
            composable("payment") { PaymentScreen(navController) }
        }
    }
}

@Composable
fun BottomNavBar(navController: NavController) {
    val items = listOf(
        NavItem("products", "Productos", Icons.Default.ShoppingCart),
        NavItem("categories", "Categorías", Icons.Default.List),
        NavItem("orders", "Pedidos", Icons.Default.ShoppingBag),
        NavItem("payment", "Pagos", Icons.Default.Payment),
        NavItem("profile", "Perfil", Icons.Default.Person)
    )

    NavigationBar {
        val currentDestination = navController.currentBackStackEntryAsState().value?.destination?.route
        items.forEach { item ->
            NavigationBarItem(
                selected = currentDestination == item.route,
                onClick = { navController.navigate(item.route) },
                label = { Text(item.label) },
                icon = { Icon(item.icon, contentDescription = item.label) }
            )
        }
    }
}

data class NavItem(
    val route: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)
