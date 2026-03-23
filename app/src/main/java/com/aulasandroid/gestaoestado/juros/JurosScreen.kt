package com.aulasandroid.gestaoestado.juros

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.gestaoestado.components.CaixaDeEntrada
import com.aulasandroid.gestaoestado.components.CardResultado

@Composable
fun JurosScreen(
    modifier: Modifier = Modifier,
    jurosScreenViewModel: JurosScreenViewModel
) {
    val corApp = Color(136, 38, 199, 255)

//    var capital by remember {
//        mutableStateOf("")
//    }

    val capital by jurosScreenViewModel.capital.observeAsState("")

    val taxa by jurosScreenViewModel.taxa.observeAsState("")

    val tempo by jurosScreenViewModel.tempo.observeAsState("")

    val juros by jurosScreenViewModel.juros.observeAsState(0.0)

    val montante by jurosScreenViewModel.montante.observeAsState(0.0)

//    var montante by remember {
//        mutableDoubleStateOf(0.0)
//    }

    Column (
        modifier = modifier.fillMaxSize(),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .height(100.dp)
                    .background(color = corApp)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Calculadora Juros Simples",
                    fontSize = 24.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 32.dp)
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .offset(y = (-30).dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFF9F6F6)
                    ),
                    elevation = CardDefaults.cardElevation(4.dp),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                        ,
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Dados do investimento",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

//                        OutlinedTextField(
//                            value = capital,
//                            onValueChange = { capital = it },
//                            modifier = Modifier.fillMaxWidth(),
//                            label = { Text(text = "Valor investimento") },
//                            placeholder = { Text(text = "Quanto deseja investir?") },
//                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
//                        )

                        CaixaDeEntrada(
                            label = "Valor investimento",
                            placeholder = "Quanto deseja investir?",
                            keyboardType = KeyboardType.Decimal,
                            modifier = Modifier.fillMaxWidth(),
                            corApp = corApp,
                            value = capital,
                            atualizarValor = { jurosScreenViewModel.onCapitalChange(it) }
                        )

                        CaixaDeEntrada(
                            label = "Taxa de juros mensal",
                            placeholder = "Qual a taxa de juros mensal?",
                            keyboardType = KeyboardType.Decimal,
                            modifier = Modifier.fillMaxWidth(),
                            corApp = corApp,
                            value = taxa,
                            atualizarValor = { jurosScreenViewModel.onTaxaChange(it) }
                        )

                        CaixaDeEntrada(
                            label = "Período em meses",
                            placeholder = "Período em meses",
                            keyboardType = KeyboardType.Decimal,
                            modifier = Modifier.fillMaxWidth(),
                            corApp = corApp,
                            value = tempo,
                            atualizarValor = { jurosScreenViewModel.onTempoChange(it) }
                        )

                        Button(
                            onClick = {
//                                juros = calcularJuros(
//                                    capital = capital.toDouble(),
//                                    taxa = taxa.toDouble(),
//                                    tempo = tempo.toDouble()
//                                )
                                jurosScreenViewModel.calcularJurosInvestimento()

//                                montante = calcularMontante(
//                                    capital = capital.toDouble(),
//                                    juros = juros
//                                )
                                jurosScreenViewModel.calcularMontanteInvestimento()
                            },
                            modifier = Modifier.fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Text(
                                text = "CALCULAR",
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                CardResultado(juros = juros, montante = montante)

            }
        }
    }
}