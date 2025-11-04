@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.ecomarketspa.ui.screens.product

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment   // 👈 AGREGA ESTA LÍNEA
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.ecomarketspa.data.remote.ApiService
import kotlinx.coroutines.launch


@Composable
fun ProductListScreen(navController: NavController) {
    val api = remember { ApiService.create() }
    val scope = rememberCoroutineScope()

    var products by remember { mutableStateOf<List<com.example.ecomarketspa.data.remote.ProductResponse>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        scope.launch {
            try {
                products = api.getProducts()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                isLoading = false
            }
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Productos (API)") }) }
    ) { padding ->
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
            ) {
                items(products) { product ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable {
                                navController.navigate("productDetail/${product.id}")
                            }
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(product.title, style = MaterialTheme.typography.titleMedium)
                            Text("Precio: $${product.price}")
                        }
                    }
                }
            }
        }
    }
}
