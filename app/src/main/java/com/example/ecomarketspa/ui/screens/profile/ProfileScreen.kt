@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.ecomarketspa.ui.screens.profile

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.ecomarketspa.viewmodel.AuthViewModel

@Composable
fun ProfileScreen(navController: NavController, viewModel: AuthViewModel) {
    val user = viewModel.currentUser

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Perfil del Usuario") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Bienvenido, ${user?.name ?: "Usuario"}",
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(Modifier.height(8.dp))
            Text("Correo: ${user?.email ?: "No disponible"}")

            Spacer(Modifier.height(24.dp))
            Button(onClick = {
                viewModel.logout()
                navController.navigate("login") {
                    popUpTo("profile") { inclusive = true }
                }
            }) {
                Text("Cerrar sesión")
            }
        }
    }
}
