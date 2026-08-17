package br.edu.ifsp.scl.sc3047733.trucoscoreboardcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import br.edu.ifsp.scl.sc3047733.trucoscoreboardcompose.ui.theme.TrucoScoreBoardComposeTheme
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TrucoScoreBoardComposeTheme {
                Placar()
            }
        }
    }
}

@Composable
fun Placar() {

    var mostrarAlerta by remember { mutableStateOf(false) }
    var mensagemAlerta by remember { mutableStateOf("") }

    var pontosTimeA by remember { mutableIntStateOf(0) }
    var pontosTimeB by remember { mutableIntStateOf(0) }

    val nomeTimeA = "Time A"
    val nomeTimeB = "Time B"

    fun determinaVencedor(time: String) {
        mensagemAlerta = "$time venceu!"
        mostrarAlerta = true
    }

    fun maoDeOnze(time: String) {
        mensagemAlerta = "$time está na mão de onze!"
        mostrarAlerta = true
    }

    fun zeraValores() {
        pontosTimeA = 0
        pontosTimeB = 0
    }

    fun verificaPontuacaoA() {
        if (pontosTimeA >= 12) {
            determinaVencedor(nomeTimeA)
            zeraValores()
        } else if (pontosTimeA == 11) {
            maoDeOnze(nomeTimeA)
        }
    }

    fun verificaPontuacaoB() {
        if (pontosTimeB >= 12) {
            determinaVencedor(nomeTimeB)
            zeraValores()
        } else if (pontosTimeB == 11) {
            maoDeOnze(nomeTimeB)
        }
    }

    fun incrementaTimeA(incremento: Int) {
        pontosTimeA += incremento
        verificaPontuacaoA()
    }

    fun incrementaTimeB(incremento: Int) {
        pontosTimeB += incremento
        verificaPontuacaoB()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Text("Truco Score Board",
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 50.dp), fontSize = 30.sp
            )

            Row(
                modifier = Modifier.align(Alignment.Center),
                horizontalArrangement = Arrangement.spacedBy(40.dp)
            ) {
                PlacarTime(
                    nome = nomeTimeA,
                    pontos = pontosTimeA,
                    onIncrementar = { incremento ->
                        incrementaTimeA(incremento)
                    }
                )

                PlacarTime(
                    nome = nomeTimeB,
                    pontos = pontosTimeB,
                    onIncrementar = { incremento ->
                        incrementaTimeB(incremento)
                    }
                )
            }

            Button(
                onClick = {
                    zeraValores()
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 8.dp)
            ) {
                Text(
                    "Reiniciar partida",
                    fontSize = 20.sp
                )
            }
        }

    }


    if (mostrarAlerta) {
        Alerta(
            mensagem = mensagemAlerta,
            onDismiss = {
                mostrarAlerta = false
            }
        )
    }
}

@Composable
fun PlacarTime(
    nome: String,
    pontos: Int,
    onIncrementar: (Int) -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = nome,
            fontSize = 28.sp
        )

        Text(
            text = "$pontos",
            fontSize = 48.sp
        )

        Button(
            onClick = { onIncrementar(1) },
            modifier = Modifier
                .padding(8.dp)
                .size(width = 120.dp, height = 60.dp)
        ) {
            Text(
                text = "+1",
                fontSize = 20.sp
            )
        }

        Button(
            onClick = { onIncrementar(3) },
            modifier = Modifier
                .padding(8.dp)
                .size(width = 120.dp, height = 60.dp)
        ) {
            Text(
                text = "+3",
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun Alerta(
    mensagem: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("TrucoScoreBoard")
        },
        text = {
            Text(mensagem, fontSize = 18.sp)
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("OK")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TrucoScoreBoardComposeTheme {
        Placar()
    }
}