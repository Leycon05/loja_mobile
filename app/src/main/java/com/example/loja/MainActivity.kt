package com.example.loja

// Importações do Android e do Compose para atividade, layout, estados e navegação
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.loja.ui.screens.*
import com.example.loja.ui.theme.LojaTheme
import com.example.loja.model.Produto

// Classe principal que inicia o aplicativo Android
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Define o conteúdo da tela usando o Compose
        setContent {
            // Aplica o tema personalizado da loja em todo o app
            LojaTheme {
                // Superfície base que utiliza a cor de fundo do tema
                Surface(
                    modifier = Modifier.fillMaxSize(), // Ocupa a tela inteira
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Chama a função principal que gerencia as telas (LojaApp)
                    LojaApp()
                }
            }
        }
    }
}

// Função Composable que gerencia o estado global e a navegação entre as telas
@Composable
fun LojaApp() {
    // Cria um controlador de navegação para alternar entre as telas
    val navController = rememberNavController()
    // Cria uma lista de produtos (carrinho) que sobrevive a recomposições (remember)
    // Usamos mutableStateListOf para que o Compose perceba quando itens são adicionados/removidos
    val carrinho = remember { mutableStateListOf<Produto>() }

    // Define o Host de navegação e a tela inicial (startDestination = "lista")
    NavHost(navController = navController, startDestination = "lista") {

        // Definição da rota da tela de Listagem de Produtos
        composable("lista") {
            ListaProdutos(
                onProdutoClick = { produto ->
                    // Ao clicar em um produto, navega para a tela de detalhes passando os dados via URL
                    navController.navigate("detalhes/${produto.nome}/${produto.preco}/${produto.imagemAsset}")
                },
                onCarrinhoClick = {
                    // Navega para a tela do carrinho
                    navController.navigate("carrinho")
                }
            )
        }
        
        // Definição da rota da tela do Carrinho
        composable("carrinho") {
            CarrinhoScreen(
                carrinho = carrinho, // Passa a lista atual do carrinho
                onBackClick = {
                    // Volta para a tela de lista limpando o histórico para não acumular pilhas
                    navController.navigate("lista") {
                        popUpTo("lista") { inclusive = true }
                    }
                },
                onRemoveClick = { produto ->
                    // Remove um produto específico da lista do carrinho
                    carrinho.remove(produto)
                },
                onClearClick = {
                    // Limpa todos os itens do carrinho
                    carrinho.clear()
                }
            )
        }
        
        // Definição da rota de Detalhes do Produto com argumentos dinâmicos
        composable(
            route = "detalhes/{nome}/{preco}/{imagemAsset}",
            arguments = listOf(
                navArgument("nome") { type = NavType.StringType },
                navArgument("preco") { type = NavType.StringType },
                navArgument("imagemAsset") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            // Recupera os dados passados pela URL de navegação
            val nome = backStackEntry.arguments?.getString("nome") ?: ""
            val preco = backStackEntry.arguments?.getString("preco") ?: ""
            val imagemAsset = backStackEntry.arguments?.getString("imagemAsset") ?: ""

            // Exibe a tela de detalhes com os dados recuperados
            ProdutoDetalhes(
                nome = nome, 
                preco = preco, 
                imagemAsset = imagemAsset, 
                onAddCarrinho = { produto ->
                    // Adiciona o produto ao carrinho e vai para a tela do carrinho
                    carrinho.add(produto)
                    navController.navigate("carrinho")
                },
                onBackClick = {
                    // Volta para a tela anterior na pilha (Lista)
                    navController.popBackStack()
                }
            )
        }
    }
}