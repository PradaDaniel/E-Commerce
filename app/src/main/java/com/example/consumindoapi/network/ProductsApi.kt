package com.example.consumindoapi.network

import com.example.consumindoapi.model.ProductsResponse
import retrofit2.http.GET

interface ProductsApi {
    @GET("products")
    suspend fun getProducts(): ProductsResponse
}

