package com.example.loja.ui.screens

// Importações para tratamento de imagem, layout e interface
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

// Tela que exibe as informações detalhadas de um produto selecionado
@Composable
fun ProdutoDetalhes(
    nome: String,          // Nome do produto recebido via navegação
    preco: String,         // Preço do produto recebido via navegação
    imagemAsset: String,   // Caminho da imagem recebido via navegação
    onAddCarrinho: (Produto) -> Unit, // Função callback para adicionar ao carrinho
    onBackClick: () -> Unit // Função callback para voltar à tela anterior
) {
    // Contexto e gerenciador de assets para carregar a imagem do produto
    val context = LocalContext.current
    val assetManager = context.assets
    // Tenta carregar e converter a imagem do produto
    val imageBitmap: ImageBitmap? = try {
        val inputStream: InputStream = assetManager.open(imagemAsset)
        val bitmap = BitmapFactory.decodeStream(inputStream)
        bitmap?.asImageBitmap()
    } catch (e: Exception) {
        null // Retorna nulo se o arquivo de imagem não for encontrado
    }

    // Organização vertical de todos os elementos da tela
    Column(
        modifier = Modifier
            .fillMaxSize()       // Ocupa toda a tela
            .padding(16.dp),    // Adiciona margem de 16dp em volta
        verticalArrangement = Arrangement.spacedBy(16.dp) // Espaço entre os elementos
    ) {
        // Botão posicionado no topo para voltar à lista de produtos
        Button(onClick = onBackClick) {
            Text("Voltar para Produtos")
        }

        // Se a imagem existir, exibe-a em tamanho maior (200dp)
        imageBitmap?.let {
            Image(
                bitmap = it,
                contentDescription = nome,
                modifier = Modifier.size(200.dp)
            )
        }

        // Exibe o nome do produto com destaque (headlineMedium)
        Text(text = nome, style = MaterialTheme.typography.headlineMedium)
        // Exibe o preço do produto com estilo de título médio
        Text(text = preco, style = MaterialTheme.typography.titleMedium)
        // Descrição fixa do produto
        Text(
            text = "Descrição: Produto de alta qualidade, ideal para sua lojinha!",
            style = MaterialTheme.typography.bodyMedium
        )
        
        // Espaçador flexível para empurrar o botão para baixo ou criar respiro
        Spacer(modifier = Modifier.height(24.dp))
        
        // Botão principal para adicionar o item atual à lista do carrinho
        Button(
            onClick = { onAddCarrinho(Produto(nome, preco, imagemAsset)) },
            modifier = Modifier.fillMaxWidth() // Botão ocupa toda a largura disponível
        ) {
            Text("Adicionar ao Carrinho")
        }
    }
}