package com.example.ecomarketspa.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

// Modelo básico del usuario
data class User(
    val id: Int,
    val name: String,
    val email: String
)

class AuthViewModel : ViewModel() {

    // Usuario actual en sesión
    var currentUser by mutableStateOf<User?>(null)
        private set

    // Simula un inicio de sesión
    fun login(email: String, password: String): Boolean {
        // ⚠️ Compara texto exactamente igual (sensible a mayúsculas/minúsculas)
        return if (email.trim() == "admin" && password == "1234") {
            currentUser = User(1, "Administrador", email.trim())
            true
        } else {
            false
        }
    }

    // Cierra la sesión
    fun logout() {
        currentUser = null
    }
}
