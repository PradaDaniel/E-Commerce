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
import com.example.consumindoapi.viewmodel.PradaCatalogViewModel

@Composable
fun ProductNavigation() {
    val pradaViewModel: PradaCatalogViewModel = viewModel()
    val estadoDaLoja by pradaViewModel.estadoLoja.collectAsState()
    
    var idArtigoSelecionado by remember { mutableStateOf<Int?>(null) }
    
    val artigoSelecionado = estadoDaLoja.artigos.find { it.identificadorPrada == idArtigoSelecionado }

    if (artigoSelecionado != null) {
        ProductDetailScreen(
            artigoPrada = artigoSelecionado,
            onBackClick = { idArtigoSelecionado = null }
        )
    } else {
        ProductsScreen(
            estadoDaLoja = estadoDaLoja,
            onRetry = { pradaViewModel.atualizarLoja() },
            onProductClick = { productId ->
                idArtigoSelecionado = productId
            }
        )
    }
}
