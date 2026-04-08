package com.example.consumindoapi.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.consumindoapi.ui.products.ProductDetailScreen
import com.example.consumindoapi.ui.products.ProductsScreen
import com.example.consumindoapi.viewmodel.ProductViewModel

@Composable
fun ProductNavigation() {
    val productViewModel: ProductViewModel = viewModel()
    val uiState by productViewModel.uiState.collectAsState()
    
    var selectedProductId by remember { mutableStateOf<Int?>(null) }
    
    val selectedProduct = uiState.products.find { it.id == selectedProductId }

    if (selectedProduct != null) {
        ProductDetailScreen(
            product = selectedProduct,
            onBackClick = { selectedProductId = null }
        )
    } else {
        ProductsScreen(
            uiState = uiState,
            onRetry = { productViewModel.load() },
            onProductClick = { productId ->
                selectedProductId = productId
            }
        )
    }
}

