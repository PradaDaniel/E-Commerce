package com.example.consumindoapi.network

import com.example.consumindoapi.model.PradaCatalogResponse
import retrofit2.http.GET

interface PradaStoreApi {
    @GET("products")
    suspend fun fetchPradaCatalog(): PradaCatalogResponse
}
