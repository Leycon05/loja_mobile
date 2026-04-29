package com.example.loja.model

// Define a classe de dados que representa um produto no sistema
data class Produto(
    val nome: String,        // Nome do produto (ex: "Camiseta Azul")
    val preco: String,       // Preço formatado do produto (ex: "R$ 49,90")
    val imagemAsset: String  // Nome do arquivo da imagem dentro da pasta assets para ser carregado
)