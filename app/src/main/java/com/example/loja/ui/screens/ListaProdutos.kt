package com.example.loja.ui.screens

// Importações para layout e componentes do Compose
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

// Tela que exibe a lista de produtos disponíveis
@Composable
fun ListaProdutos(onProdutoClick: (Produto) -> Unit, onCarrinhoClick: () -> Unit) {
    // Lista estática de produtos para demonstração
    val produtos = listOf(
        Produto("Camisa do Messi", "R$ 249,99", "camiseta_azul.png"),
        Produto("Boné Nike", "R$ 129,99", "bone_preto.jpg"),
        Produto("Caneca Personalizada", "R$ 39,99", "caneca.png")
    )

    // Coluna principal da tela
    Column {
        // Botão para navegar até a tela do carrinho
        Button(
            onClick = onCarrinhoClick, 
            modifier = Modifier.padding(8.dp) // Espaçamento externo de 8dp
        ) {
            Text("Ver Carrinho") // Texto exibido no botão
        }
        
        // Lista rolável eficiente (LazyColumn)
        LazyColumn(
            modifier = Modifier.fillMaxSize(), // Ocupa todo o espaço restante
            contentPadding = PaddingValues(16.dp), // Espaçamento nas bordas da lista
            verticalArrangement = Arrangement.spacedBy(12.dp) // Espaço entre os itens da lista
        ) {
            // Itera sobre a lista de produtos e cria um ProdutoItem para cada um
            items(produtos) { produto ->
                // Chama o componente ProdutoItem passando o produto e a ação de clique
                ProdutoItem(produto, onClick = { onProdutoClick(produto) })
            }
        }
    }
}