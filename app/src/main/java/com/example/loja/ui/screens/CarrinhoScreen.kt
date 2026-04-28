package com.example.loja.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.loja.model.Produto
import com.example.loja.ui.components.ProdutoItem

@Composable
fun CarrinhoScreen(
    carrinho: List<Produto>,
    onBackClick: () -> Unit,
    onRemoveClick: (Produto) -> Unit,
    onClearClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = onBackClick) {
                Text("Voltar para Início")
            }
            
            if (carrinho.isNotEmpty()) {
                Button(
                    onClick = onClearClick,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Limpar Carrinho")
                }
            }
        }

        Text("Seu Carrinho", style = MaterialTheme.typography.headlineMedium)
        
        if (carrinho.isEmpty()) {
            Text("Carrinho vazio")
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(carrinho) { produto ->
                    Column {
                        ProdutoItem(produto, onClick = {})
                        Button(
                            onClick = { onRemoveClick(produto) },
                            modifier = Modifier.align(Alignment.End),
                            colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                        ) {
                            Text("Remover")
                        }
                    }
                }
            }
        }
    }
}