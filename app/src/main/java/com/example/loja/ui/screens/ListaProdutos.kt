package com.example.loja.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.loja.model.Produto
import com.example.loja.ui.components.ProdutoItem

@Composable
fun ListaProdutos(onProdutoClick: (Produto) -> Unit, onCarrinhoClick: () -> Unit) {
    val produtos = listOf(
        Produto("Camisa do Messi", "R$ 49,90", "camiseta_azul.png"),
        Produto("Boné nike", "R$ 29,90", "bone_preto.jpg"),
        Produto("Caneca Personalizada", "R$ 39,90", "caneca.png")
    )

    Column {
        Button(onClick = onCarrinhoClick, modifier = Modifier.padding(8.dp)) {
            Text("Ver Carrinho")
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(produtos) { produto ->
                ProdutoItem(produto, onClick = { onProdutoClick(produto) })
            }
        }
    }
}