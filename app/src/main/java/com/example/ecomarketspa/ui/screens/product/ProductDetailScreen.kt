@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.ecomarketspa.ui.screens.product

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.ecomarketspa.data.model.Product

@Composable
fun ProductDetailScreen(navController: NavController, productId: Int) {
    // Ejemplo de producto obtenido por ID (aquí fijo, pero podría venir de ViewModel o backend)
    val product = remember(productId) {
        Product(
            id = productId,
            name = "Manzanas Orgánicas",
            price = 2.50,
            description = "Manzanas rojas cultivadas sin pesticidas. Ricas en fibra y antioxidantes."
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del producto") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = product.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text("Precio: $${product.price}", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(16.dp))
            Text(product.description)

            Spacer(Modifier.height(32.dp))
            Button(onClick = { navController.navigate("orders") }) {
                Text("Agregar al carrito")
            }
        }
    }
}
