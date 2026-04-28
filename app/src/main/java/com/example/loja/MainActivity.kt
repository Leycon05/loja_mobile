package com.example.loja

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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LojaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LojaApp()
                }
            }
        }
    }
}

@Composable
fun LojaApp() {
    val navController = rememberNavController()
    val carrinho = remember { mutableStateListOf<Produto>() }

    NavHost(navController = navController, startDestination = "lista") {
        composable("lista") {
            ListaProdutos(
                onProdutoClick = { produto ->
                    navController.navigate("detalhes/${produto.nome}/${produto.preco}/${produto.imagemAsset}")
                },
                onCarrinhoClick = {
                    navController.navigate("carrinho")
                }
            )
        }
        
        composable("carrinho") {
            CarrinhoScreen(
                carrinho = carrinho,
                onBackClick = {
                    navController.navigate("lista") {
                        popUpTo("lista") { inclusive = true }
                    }
                },
                onRemoveClick = { produto ->
                    carrinho.remove(produto)
                },
                onClearClick = {
                    carrinho.clear()
                }
            )
        }
        
        composable(
            route = "detalhes/{nome}/{preco}/{imagemAsset}",
            arguments = listOf(
                navArgument("nome") { type = NavType.StringType },
                navArgument("preco") { type = NavType.StringType },
                navArgument("imagemAsset") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nome = backStackEntry.arguments?.getString("nome") ?: ""
            val preco = backStackEntry.arguments?.getString("preco") ?: ""
            val imagemAsset = backStackEntry.arguments?.getString("imagemAsset") ?: ""

            ProdutoDetalhes(
                nome = nome, 
                preco = preco, 
                imagemAsset = imagemAsset, 
                onAddCarrinho = { produto ->
                    carrinho.add(produto)
                    navController.navigate("carrinho")
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}