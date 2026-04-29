package com.example.loja.ui.components

// Importações necessárias para processar imagens e layout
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

// Composable que desenha um item individual na lista de produtos
@Composable
fun ProdutoItem(produto: Produto, onClick: () -> Unit = {}) {
    // Obtém o contexto atual do Android
    val context = LocalContext.current
    // Acessa o gerenciador de assets para abrir arquivos de imagem
    val assetManager = context.assets
    // Tenta carregar a imagem do asset e converter para um formato que o Compose entende
    val imageBitmap: ImageBitmap? = try {
        // Abre o fluxo de dados do arquivo de imagem
        val inputStream: InputStream = assetManager.open(produto.imagemAsset)
        // Decodifica o fluxo em um Bitmap do Android
        val bitmap = BitmapFactory.decodeStream(inputStream)
        // Converte o Bitmap em ImageBitmap para uso no Compose
        bitmap?.asImageBitmap()
    } catch (e: Exception) {
        // Se der erro (arquivo não existe), retorna nulo
        null
    }

    // Linha que contém a imagem e as informações do produto
    Row(
        modifier = Modifier
            .fillMaxWidth()            // Ocupa toda a largura disponível
            .clickable { onClick() }    // Torna o item clicável para navegar
            .padding(8.dp),            // Espaçamento interno de 8dp
        horizontalArrangement = Arrangement.spacedBy(16.dp) // Espaço de 16dp entre imagem e texto
    ) {
        // Se a imagem foi carregada com sucesso, exibe-a
        imageBitmap?.let {
            Image(
                bitmap = it,
                contentDescription = produto.nome, // Descrição para acessibilidade
                modifier = Modifier.size(80.dp)   // Define o tamanho da imagem como 80x80dp
            )
        }
        // Coluna para organizar o nome e o preço verticalmente
        Column {
            // Exibe o nome do produto com estilo de título médio
            Text(text = produto.nome, style = MaterialTheme.typography.titleMedium)
            // Exibe o preço do produto com estilo de corpo médio
            Text(text = produto.preco, style = MaterialTheme.typography.bodyMedium)
        }
    }
}