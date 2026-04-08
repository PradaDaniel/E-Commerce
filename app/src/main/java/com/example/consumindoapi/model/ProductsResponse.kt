package com.example.consumindoapi.model

import com.google.gson.annotations.SerializedName

data class PradaCatalogResponse(
    @SerializedName("products") val listaDeItens: List<AtigoPrada>
)
