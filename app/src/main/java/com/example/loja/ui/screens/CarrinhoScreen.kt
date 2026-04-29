package com.example.loja.ui.screens

// Importações para layout, botões, listas e temas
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

// Tela que exibe os itens que o usuário adicionou ao carrinho
@Composable
fun CarrinhoScreen(
    carrinho: List<Produto>,           // Lista de produtos no carrinho
    onBackClick: () -> Unit,           // Função para voltar à tela inicial
    onRemoveClick: (Produto) -> Unit,  // Função para remover um item específico
    onClearClick: () -> Unit           // Função para limpar todo o carrinho
) {
    // Coluna principal que organiza os elementos verticalmente
    Column(
        modifier = Modifier
            .fillMaxSize()    // Preenche toda a tela
            .padding(16.dp), // Margem externa de 16dp
        verticalArrangement = Arrangement.spacedBy(12.dp) // Espaço entre os elementos
    ) {
        // Linha horizontal para os botões de controle no topo
        Row(
            modifier = Modifier.fillMaxWidth(), // Ocupa toda a largura
            horizontalArrangement = Arrangement.SpaceBetween, // Botões nas extremidades
            verticalAlignment = Alignment.CenterVertically    // Alinhamento central vertical
        ) {
            // Botão para retornar à tela de listagem
            Button(onClick = onBackClick) {
                Text("Voltar para Início")
            }
            
            // Botão de "Limpar" só aparece se o carrinho tiver itens
            if (carrinho.isNotEmpty()) {
                Button(
                    onClick = onClearClick,
                    // Cor vermelha (error) para indicar ação de exclusão
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Limpar Carrinho")
                }
            }
        }

        // Título da tela
        Text("Seu Carrinho", style = MaterialTheme.typography.headlineMedium)
        
        // Verifica se o carrinho está vazio para exibir uma mensagem ou a lista
        if (carrinho.isEmpty()) {
            Text("Carrinho vazio")
        } else {
            // Lista rolável dos itens do carrinho
            LazyColumn(
                modifier = Modifier.weight(1f), // Ocupa o espaço disponível restante
                verticalArrangement = Arrangement.spacedBy(8.dp) // Espaço entre itens
            ) {
                // Itera sobre cada produto adicionado
                items(carrinho) { produto ->
                    Column {
                        // Reutiliza o componente de visualização do produto
                        ProdutoItem(produto, onClick = {})
                        // Botão individual para remover este produto específico
                        Button(
                            onClick = { onRemoveClick(produto) },
                            modifier = Modifier.align(Alignment.End), // Alinha à direita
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