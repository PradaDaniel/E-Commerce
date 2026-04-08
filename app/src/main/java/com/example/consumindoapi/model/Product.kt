package com.example.consumindoapi.model

import com.google.gson.annotations.SerializedName

data class AtigoPrada(
    @SerializedName("id") val identificadorPrada: Int,
    @SerializedName("title") val tituloPrada: String,
    @SerializedName("description") val detalhesPrada: String,
    @SerializedName("category") val secaoPrada: String,
    @SerializedName("price") val valorDaPeca: Double,
    @SerializedName("images") val fotosDaPeca: List<String>
)
