package com.example.consumindoapi.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object PradaNetworkClient {
    private const val PRADA_API_HOST = "https://dummyjson.com/"

    private val comunicadorRest: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(PRADA_API_HOST)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val pradaApi: PradaStoreApi by lazy {
        comunicadorRest.create(PradaStoreApi::class.java)
    }
}
