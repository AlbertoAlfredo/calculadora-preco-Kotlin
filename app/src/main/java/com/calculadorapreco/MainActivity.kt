package com.calculadorapreco

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.calculadorapreco.ui.base.ContainerBase
import com.calculadorapreco.ui.theme.CalculadoraDePreçoTheme
import com.calculadorapreco.backend.dados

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
            corFundoTopBar = Color.White,
            corTituloTopBar = Color.Black,
            navigationIcon = {
                IconButton(
                    modifier = Modifier
                        .size(50.dp)
                    ,
                    shape = RoundedCornerShape(12.dp),
                    onClick = { /* Ação de navegação */ }

                ) {
                    Icon(modifier = Modifier
                        .fillMaxSize()
                        ,
                        painter = painterResource(id = R.drawable.icone),
                        contentDescription = "Ícone de Navegação",
                        tint = Color.Unspecified
                    )
                }
            },
            conteudo = {

                //botaoFlutuante = { AddProduto(onClick = {}) },
                Text(
                    "Meus Produtos",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("Cadastre seus produtos e descubra o custo real de cada um")

                ExtendedFloatingActionButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(15.dp)
                    ,
                    onClick = {}
                ) {
                    Icon(
                        painter = painterResource(id=R.drawable.baseline_add_24),
                        contentDescription = "Add"
                    )
                    Text("Adicionar produto")
                }

                Column() {
                    if (dados.isNotEmpty()) {
                        ElevatedCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 20.dp),
                            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 6.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(10.dp)
                            ) {
                                Text("Produtos Cadastrados")
                                Text(" " + dados.count(), fontSize = 40.sp)
                            }

                        }



                        ElevatedCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 20.dp),
                            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 6.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(10.dp)
                            ) {
                                Text("Bolo de Cenoura", fontSize = 20.sp)
                                Text("1 ingrediente")
                                HorizontalDivider(thickness = 1.dp, modifier = Modifier
                                    .padding(top = 10.dp, bottom = 10.dp )
                                )
                                Text("CUSTO TOTAL", fontSize = 15.sp)
                                Text("R$: ", fontSize = 20.sp)
                                Row() {

                                }
                            }

                        }
                    }
                }

                //###################################################################

                ElevatedCard(
                    modifier = Modifier
                    ,
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 6.dp)
                ) {
                    if(dados.isEmpty()){
                        Column(
                            Modifier
                                .padding(all = 30.dp)
                                .fillMaxWidth()
                        ) {

                            Column(modifier = Modifier
                                .fillMaxWidth()
                                ,
                            ) {
                                Image(
                                    modifier = Modifier
                                        .align(Alignment.CenterHorizontally)
                                        .clip(RoundedCornerShape(20.dp))
                                        .size(80.dp)
                                    ,

                                    painter = painterResource(
                                        id = R.drawable.pao),
                                    contentDescription = "Pão"
                                )
                            }
                            Text("Nenhum produto cadastrado",
                                modifier = Modifier
                                    .fillMaxWidth()
                                ,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text("Comece cadastrando um produto e os ingredientes usados nele. A gente soma tudo e mostra o preço de custo final.",
                                textAlign = TextAlign.Center)


                        }
                    }
                }
            }
        )

        //###################
    }
}



