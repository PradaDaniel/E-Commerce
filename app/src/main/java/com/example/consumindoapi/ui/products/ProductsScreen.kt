package com.example.consumindoapi.ui.products

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.consumindoapi.viewmodel.PradaStoreState

@Composable
fun ProductsScreen(
    estadoDaLoja: PradaStoreState,
    onRetry: () -> Unit,
    onProductClick: (Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    when {
        estadoDaLoja.isCarregando -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                Text(
                    text = "Carregando catálogo Prada...",
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }

        estadoDaLoja.mensagemErro != null -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = estadoDaLoja.mensagemErro)
                Button(onClick = onRetry, modifier = Modifier.padding(top = 12.dp)) {
                    Text(text = "Tentar novamente")
                }
            }
        }

        else -> {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentPadding = PaddingValues(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(estadoDaLoja.artigos, key = { it.identificadorPrada }) { artigo ->
                    ProductCard(
                        artigoPrada = artigo,
                        onClick = { onProductClick(artigo.identificadorPrada) }
                    )
                }
            }
        }
    }
}
