package com.example.ecomarketspa.data.remote

class ProductRepository(
    private val api: ApiService = ApiService.create()
) {
    suspend fun getAllProducts(): List<ProductResponse> {
        return api.getProducts()
    }
}
