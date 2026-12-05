package com.calculadorapreco.backend

import kotlin.math.roundToInt
import kotlin.reflect.KProperty

/**
 * Representa um produto produzido ou comercializado pelo usuário.
 *
 * @property nome Nome identificador do produto (ex: "Pão Caseiro").
 * @property descricao Descrição ou observações adicionais sobre o produto.
 * @property rendimento Quantidade de porções ou unidades produzidas por receita.
 * @property margemLucro Porcentagem da margem de lucro desejada sobre o custo de produção.
 */
data class Produto(
    var nome: String,
    var descricao: String,
    var rendimento: Int,
    var margemLucro: Int,
    var ingredientes: List<Ingrediente>
)

/**
 * Representa um ingrediente utilizado na preparação de uma receita.
 *
 * Armazena informações da embalagem comprada e a quantidade efetivamente usada na receita.
 *
 * @property nome Nome do ingrediente (ex: "Farinha de Trigo").
 * @property medida Categoria principal da medida ("Peso", "Volume" ou "Unidade").
 * @property embalagemPreco Preço pago pela embalagem inteira (em centavos ou valor monetário).
 * @property embalagemQtd Quantidade contida na embalagem comprada (ex: 1.0 ou 1000.0).
 * @property embalagemTipoMedida Unidade de medida da embalagem ("kg", "g", "L", "ml", "un").
 * @property qtdUsada Quantidade do ingrediente utilizada na receita.
 * @property qtdUsadaTipo Unidade de medida utilizada na receita ("kg", "g", "L", "ml", "un").
 */
data class Ingrediente(
    var nome: String,
    val medida: String,
    val embalagemPreco: Int,
    val embalagemQtd: Float,
    val embalagemTipoMedida: String,
    val qtdUsada: Float,
    val qtdUsadaTipo: String
)

/**
 * Lista das categorias principais de tipos de medida suportadas pela aplicação.
 */
val tiposMedida: List<String> = listOf("Peso", "Volume", "Unidade")

/**
 * Retorna a lista de unidades de medida disponíveis para uma determinada categoria de medida.
 *
 * @param tipo A categoria da medida ("Peso", "Volume" ou qualquer outra para "Unidade").
 * @return Lista com as unidades de medida correspondentes (ex: `["kg", "g"]` para `"Peso"`).
 */
fun tipoMedida(tipo: String): List<String> {
    return when (tipo) {
        "Peso" -> listOf("kg", "g")
        "Volume" -> listOf("L", "ml")
        else -> listOf("un")
    }
}

/**
 * Calcula o custo proporcional de um ingrediente na receita.
 *
 * Converte automaticamente unidades maiores ("kg" e "L") em unidades menores ("g" e "ml")
 * para garantir precisão no cálculo do custo em relação à quantidade utilizada.
 *
 * @param ingrediente O [Ingrediente] cujo custo proporcional será calculado.
 * @return Custo proporcional do ingrediente utilizado (arredondado para número inteiro).
 */
fun calcularCustoIngrediente(ingrediente: Ingrediente): Int {
    val embalagemQtdNormalizada = if (ingrediente.embalagemTipoMedida == "kg" || ingrediente.embalagemTipoMedida == "L") {
        ingrediente.embalagemQtd * 1000f
    } else {
        ingrediente.embalagemQtd
    }

    val qtdUsadaNormalizada = if (ingrediente.qtdUsadaTipo == "kg" || ingrediente.qtdUsadaTipo == "L") {
        ingrediente.qtdUsada * 1000f
    } else {
        ingrediente.qtdUsada
    }

    if (embalagemQtdNormalizada == 0f) return 0

    val custoUnidade = ingrediente.embalagemPreco / embalagemQtdNormalizada
    val custoTotal = custoUnidade * qtdUsadaNormalizada
    return custoTotal.roundToInt()
}

/**
 * Calcula o custo total de produção de uma receita somando o custo proporcional de todos os seus ingredientes.
 *
 * @param lista Lista de [Ingrediente] pertencentes à receita.
 * @return Soma total do custo de todos os ingredientes da receita.
 */
fun calculoCustoReceita(lista: List<Ingrediente>): Int {
    var total = 0
    for (item in lista) {
        total += calcularCustoIngrediente(item)
    }
    return total
}
