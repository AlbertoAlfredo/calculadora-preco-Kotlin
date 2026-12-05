package com.calculadorapreco.backend

import kotlin.math.roundToInt

data class Produto(
    var nome: String,
    var descricao: String,
    var rendimento: Int,
    var margemLucro: Int,

    )

data class Ingrediente(
    var nome: String,
    val medida: String,
    val embalagemPreco: Int,
    val embalagemQtd: Float,
    val embalagemTipoMedida: String,
    val qtdUsada: Float,
    val qtdUsadaTipo: String
)
val tiposMedida: List<String> = listOf("Peso", "Volume", "Unidade")

fun tipoMedida(tipo: String): List<String> {
    val embalagemTipoMedida: List<String>
    when (tipo) {
        "Peso" -> {
            embalagemTipoMedida = listOf("kg", "g")
            return embalagemTipoMedida
        }
        "Volume" -> {
            embalagemTipoMedida = listOf("L", "ml")
            return embalagemTipoMedida
        }
        else -> {
            embalagemTipoMedida = listOf("un")
            return embalagemTipoMedida
        }
    }
}

fun calcularCustoIngrediente(ingrediente: Ingrediente): Int{
    val embalagemQtdNormalizada = if(ingrediente.embalagemTipoMedida == "kg" || ingrediente.embalagemTipoMedida == "L") ingrediente.embalagemQtd * 1000f else ingrediente.embalagemQtd

    val qtdUsadaNormalizada = if(ingrediente.qtdUsadaTipo == "kg" || ingrediente.qtdUsadaTipo == "L") ingrediente.qtdUsada * 1000f else ingrediente.qtdUsada

    if (embalagemQtdNormalizada == 0f) return 0
    val custoUnidade = ingrediente.embalagemPreco / embalagemQtdNormalizada
    val custoTotal = custoUnidade * qtdUsadaNormalizada
    return custoTotal.roundToInt()
}

fun calculoCustoReceita( lista: List<Ingrediente>): Int {
    var total = 0
    for (item in lista){
        total += calcularCustoIngrediente(item)
    }
    return total
}