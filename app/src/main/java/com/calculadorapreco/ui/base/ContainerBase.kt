package com.calculadorapreco.ui.base

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * **ContainerBase**
 *
 * Componente base genérico e reutilizável para estrutura de telas no Jetpack Compose.
 *
 * Encapsula o [Scaffold] do Material 3, gerenciando automaticamente a área segura da tela
 * (safe area / insets), a barra superior ([TopAppBar]), o botão de ação flutuante
 * ([floatingActionButton]) e o container de conteúdo vertical ([Column]).
 *
 * ### Exemplo de uso simples:
 * ```kotlin
 * ContainerBase(
 *     titulo = "Minha Tela",
 *     conteudo = {
 *         Text("Conteúdo da tela aqui")
 *     }
 * )
 * ```
 *
 * ### Exemplo de uso completo (com botão flutuante e ações):
 * ```kotlin
 * ContainerBase(
 *     titulo = "Produtos",
 *     navigationIcon = {
 *         IconButton(onClick = { /* voltar */ }) {
 *             Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
 *         }
 *     },
 *     actions = {
 *         IconButton(onClick = { /* buscar */ }) {
 *             Icon(Icons.Default.Search, contentDescription = "Buscar")
 *         }
 *     },
 *     floatingActionButton = {
 *         FloatingActionButton(onClick = { /* adicionar */ }) {
 *             Icon(Icons.Default.Add, contentDescription = "Adicionar")
 *         }
 *     },
 *     conteudo = {
 *         Text("Lista de produtos...")
 *     }
 * )
 * ```
 *
 * @param modifier Modificador de layout aplicado ao [Scaffold] externo.
 * @param titulo Texto exibido na barra superior. Se deixado em branco (`""`), a barra superior não será renderizada.
 * @param navigationIcon Slot de composable para o ícone de navegação à esquerda da [TopAppBar] (ex: botão de voltar ou menu drawer).
 * @param actions Slot de composable para ações no lado direito da [TopAppBar] (ex: ícones de busca, atalhos, etc.).
 * @param floatingActionButton Slot de composable para o botão flutuante de ação (FAB) exibido no canto inferior direito.
 * @param paddingConteudo Espaçamento interno (margin/padding) aplicado ao redor do conteúdo da tela. Valor padrão: `16.dp`.
 * @param corFundoTopBar Cor de fundo da barra superior. Padrão: `MaterialTheme.colorScheme.primaryContainer`.
 * @param corTituloTopBar Cor do texto do título da barra superior. Padrão: `MaterialTheme.colorScheme.primary`.
 * @param conteudo Bloco composable com [ColumnScope] que define os elementos internos da tela dispostos verticalmente.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContainerBase(
    modifier: Modifier = Modifier,
    titulo: String = "",
    navigationIcon: @Composable () -> Unit = {},
    iconModifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    paddingConteudo: Dp = 16.dp,
    corFundoTopBar: Color = MaterialTheme.colorScheme.primaryContainer,
    corTituloTopBar: Color = MaterialTheme.colorScheme.primary,
    conteudo: @Composable ColumnScope.() -> Unit
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            if (titulo.isNotBlank()) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding() // Evita sobrepor a barra de status do sistema
                        .padding(all= 0.dp), // Margem externa para "flutuar"
                    //shape = RoundedCornerShape(100), // 50% cria formato de pílula (ou use 16.dp para cantos suaves)
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    shadowElevation = 6.dp // Altura da sombra
                ) {
                    TopAppBar(
                        title = { Text(text = titulo) },
                        navigationIcon = navigationIcon,
                        actions = actions,
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = corFundoTopBar,
                            titleContentColor = corTituloTopBar
                        )
                    )
                }

            }
        },
        floatingActionButton = floatingActionButton
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(paddingConteudo),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
            content = conteudo
        )
    }
}
