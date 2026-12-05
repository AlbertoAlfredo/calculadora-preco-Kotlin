package com.calculadorapreco.backend

object DadosTeste {
    val listaVazia = mutableListOf<Produto>()

    val produtosFicticios = mutableListOf(
        Produto(
            nome = "Bolo de Cenoura",
            descricao = "Bolo fofinho com cobertura de chocolate",
            rendimento = 12, // 12 fatias
            margemLucro = 100, // 100% de lucro
            ingredientes = listOf(
                Ingrediente("Farinha de Trigo", "Peso", 550, 1f, "kg", 300f, "g"),
                Ingrediente("Açúcar", "Peso", 480, 1f, "kg", 250f, "g"),
                Ingrediente("Óleo de Soja", "Volume", 750, 900f, "ml", 150f, "ml"),
                Ingrediente("Ovos", "Unidade", 1800, 30f, "un", 3f, "un")
            )
        ),
        Produto(
            nome = "Brigadeiro Gourmet",
            descricao = "Caixa com docinhos tradicionais",
            rendimento = 30, // 30 unidades
            margemLucro = 150, // 150% de lucro
            ingredientes = listOf(
                Ingrediente("Leite Condensado", "Peso", 650, 395f, "g", 395f, "g"),
                Ingrediente("Creme de Leite", "Peso", 350, 200f, "g", 100f, "g"),
                Ingrediente("Chocolate em Pó", "Peso", 1800, 500f, "g", 50f, "g")
            )
        )
    )
}