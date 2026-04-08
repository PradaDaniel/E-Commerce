package com.example.consumindoapi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.consumindoapi.model.AtigoPrada
import com.example.consumindoapi.network.PradaNetworkClient
import com.example.consumindoapi.network.PradaStoreApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PradaStoreState(
    val artigos: List<AtigoPrada> = emptyList(),
    val isCarregando: Boolean = false,
    val mensagemErro: String? = null
)

class PradaCatalogViewModel : ViewModel() {

    private val pradaApi: PradaStoreApi = PradaNetworkClient.pradaApi

    private val _estadoLoja = MutableStateFlow(PradaStoreState())
    val estadoLoja: StateFlow<PradaStoreState> = _estadoLoja.asStateFlow()

    init {
        atualizarLoja()
    }

    fun atualizarLoja() {
        viewModelScope.launch {
            _estadoLoja.value = _estadoLoja.value.copy(isCarregando = true, mensagemErro = null)

            try {
                val response = pradaApi.fetchPradaCatalog()
                _estadoLoja.value = PradaStoreState(artigos = response.listaDeItens)
            } catch (e: Exception) {
                _estadoLoja.value =
                    PradaStoreState(mensagemErro = e.message ?: "Erro ao carregar catálogo da Prada")
            }
        }
    }
}
