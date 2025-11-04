package com.example.ecomarketspa.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// ------------------ MODELOS ------------------
data class ProductResponse(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String
)

data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginResponse(
    val token: String
)

// ------------------ INTERFAZ DE API ------------------
interface ApiService {

    // Productos (GET)
    @GET("products")
    suspend fun getProducts(): List<ProductResponse>

    // Login (POST) → FakeStore API soporta POST /auth/login
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    // Perfil de usuario (simulado)
    @GET("users/1")
    suspend fun getProfile(): Map<String, Any>

    companion object {
        private const val BASE_URL = "https://fakestoreapi.com/"

        fun create(): ApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService::class.java)
        }
    }
}
