package com.example.ecomarketspa.data.repository

import com.example.ecomarketspa.data.remote.ApiService
import com.example.ecomarketspa.data.remote.LoginRequest

class AuthRepository(
    private val api: ApiService = ApiService.create()
) {
    suspend fun login(username: String, password: String) =
        api.login(LoginRequest(username, password))

    suspend fun getProfile() = api.getProfile()
}
