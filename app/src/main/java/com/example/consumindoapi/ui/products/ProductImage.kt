package com.example.consumindoapi.ui.products

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun ProductImage(imageUrl: String?, title: String) {
    AsyncImage(
        model = imageUrl,
        contentDescription = title,
        modifier = Modifier
            .width(110.dp)
            .height(180.dp)
            .padding(bottom = 4.dp),
        contentScale = ContentScale.Crop
    )
}

