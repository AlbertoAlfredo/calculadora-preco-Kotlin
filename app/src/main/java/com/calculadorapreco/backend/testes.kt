package com.calculadorapreco.backend

import androidx.compose.runtime.mutableStateListOf

object DadosTeste {
    val listaVazia = mutableStateListOf<Produto>()

    val produtosFicticios = mutableListOf(
        Produto(
            nome = "Bolo de Cenoura",
            descricao = "Bolo fofinho com cobertura de chocolate",
            rendimento = 12, // 12 fatias
            margemLucro = 100, // 100% de lucro
            ingredientes = listOf(
                Ingrediente(id = 1, "Farinha de Trigo", "Peso", 550, 1.0, "kg", 300.0, "g"),
                Ingrediente(id= 2,"Açúcar", "Peso", 480, 1.0, "kg", 250.0, "g"),
                Ingrediente(id = 3,"Óleo de Soja", "Volume", 750, 900.0, "ml", 150.0, "ml"),
                Ingrediente(id = 4, "Ovos", "Unidade", 1800, 30.0, "un", 3.0, "un")
            )
        ),
        Produto(
            nome = "Brigadeiro Gourmet",
            descricao = "Caixa com docinhos tradicionais",
            rendimento = 30, // 30 unidades
            margemLucro = 150, // 150% de lucro
            ingredientes = listOf(
                Ingrediente(id = 1, "Leite Condensado", "Peso", 650, 395.0, "g", 395.0, "g"),
                Ingrediente(id = 2,"Creme de Leite", "Peso", 350, 200.0, "g", 100.0, "g"),
                Ingrediente(id = 3,"Chocolate em Pó", "Peso", 1800, 500.0, "g", 50.0, "g")
            )
        )
    )
}