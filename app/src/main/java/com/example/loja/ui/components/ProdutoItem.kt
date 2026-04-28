package com.example.loja.ui.components

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.loja.model.Produto
import java.io.InputStream

@Composable
fun ProdutoItem(produto: Produto, onClick: () -> Unit = {}) {
    val context = LocalContext.current
    val assetManager = context.assets
    val imageBitmap: ImageBitmap? = try {
        val inputStream: InputStream = assetManager.open(produto.imagemAsset)
        val bitmap = BitmapFactory.decodeStream(inputStream)
        bitmap?.asImageBitmap()
    } catch (e: Exception) {
        null
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        imageBitmap?.let {
            Image(
                bitmap = it,
                contentDescription = produto.nome,
                modifier = Modifier.size(80.dp)
            )
        }
        Column {
            Text(text = produto.nome, style = MaterialTheme.typography.titleMedium)
            Text(text = produto.preco, style = MaterialTheme.typography.bodyMedium)
        }
    }
}