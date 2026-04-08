package com.example.consumindoapi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.consumindoapi.model.Product
import com.example.consumindoapi.network.ApiClient
import com.example.consumindoapi.network.ProductsApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ProductUiState(
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class ProductViewModel : ViewModel() {

    private val productsApi: ProductsApi = ApiClient.productsApi

    private val _uiState = MutableStateFlow(ProductUiState())
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            try {
                val response = productsApi.getProducts()
                _uiState.value = ProductUiState(products = response.products)
            } catch (e: Exception) {
                _uiState.value =
                    ProductUiState(errorMessage = e.message ?: "Erro ao carregar produtos")
            }
        }
    }
}
