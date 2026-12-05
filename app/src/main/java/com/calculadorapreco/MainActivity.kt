package com.calculadorapreco

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.calculadorapreco.ui.base.ContainerBase
import com.calculadorapreco.ui.theme.CalculadoraDePreçoTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraDePreçoTheme {
                //###################

                ContainerBase(
                    titulo = "Calculadora de Preço",
                    conteudo = {
                        Text("Em breve")
                    }
                )

                //###################
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun CalculadoraPreview() {
    CalculadoraDePreçoTheme {
        //###################

        ContainerBase(
            titulo = "Calculadora de Preço",

            conteudo = {
                //botaoFlutuante = { AddProduto(onClick = {}) },
                Text(
                    "Meus Produtos",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("Cadastre seus produtos e descubra o custo real de cada um")
                Button(onClick = {}, Modifier
                    .padding(all = 10.dp)
                    .fillMaxWidth()
                ) {
                    Text("Novo Produto")
                }
                ElevatedCard {
                    Column(
                        Modifier
                            .padding(15.dp)
                            .fillMaxWidth()
                    ) {
                        Text("Nenhum produto cadastrado",
                            fontWeight = FontWeight.Bold)
                        Text("Comece cadastrando um produto e os ingredientes usados nele. A gente soma tudo e mostra o preço de custo final.")
                    }
                }
            }
        )

        //###################
    }
}





