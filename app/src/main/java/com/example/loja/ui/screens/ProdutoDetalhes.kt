package com.example.loja.ui.screens

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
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
fun ProdutoDetalhes(
    nome: String, 
    preco: String, 
    imagemAsset: String, 
    onAddCarrinho: (Produto) -> Unit,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    val assetManager = context.assets
    val imageBitmap: ImageBitmap? = try {
        val inputStream: InputStream = assetManager.open(imagemAsset)
        val bitmap = BitmapFactory.decodeStream(inputStream)
        bitmap?.asImageBitmap()
    } catch (e: Exception) {
        null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(onClick = onBackClick) {
            Text("Voltar para Produtos")
        }

        imageBitmap?.let {
            Image(
                bitmap = it,
                contentDescription = nome,
                modifier = Modifier.size(200.dp)
            )
        }

        Text(text = nome, style = MaterialTheme.typography.headlineMedium)
        Text(text = preco, style = MaterialTheme.typography.titleMedium)
        Text(
            text = "Descrição: Produto de alta qualidade, ideal para sua lojinha!",
            style = MaterialTheme.typography.bodyMedium
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = { onAddCarrinho(Produto(nome, preco, imagemAsset)) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Adicionar ao Carrinho")
        }
    }
}