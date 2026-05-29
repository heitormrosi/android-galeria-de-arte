package dev.hmr.galeriadearte

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.hmr.galeriadearte.ui.theme.GaleriaDeArteTheme

class MainActivity : ComponentActivity() {

    private val obras = listOf(
        Obra(
            "Ciência e Arte",
            "Heitor",
            2026,
            R.drawable.ciencia_e_arte
        ),
        Obra(
            "A Resistência",
            "Heitor",
            2026,
            R.drawable.a_resistencia
        ),
        Obra(
            "Poloni Verstappen",
            "Lorran?",
            2026,
            R.drawable.poloni
        ),
        Obra(
            "Some Daqui",
            "Heitor",
            2026,
            R.drawable.some_daqui
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GaleriaDeArte(obras = obras)
        }
    }
}

data class Obra(
    val nome: String,
    val autor: String,
    val ano: Int,
    @DrawableRes
    val imagem: Int
)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GaleriaDeArte(
    modifier: Modifier = Modifier,
    obras: List<Obra> = listOf(
        Obra(
            "Obra de Arte",
            "Autor",
            0,
            R.drawable.ic_launcher_background
        )
    )
) {
    var obraAtual by remember { mutableIntStateOf(1) }
    val obra = obras[obraAtual - 1]

    val scrollState = rememberScrollState()

    GaleriaDeArteTheme {
        Scaffold { innerPadding ->

            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp)
                    .verticalScroll(scrollState),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically)

            ) {
                Informacoes(
                    nome = obra.nome,
                    autor = obra.autor,
                    ano = obra.ano
                )
                ObraDeArte(
                    imagem = obra.imagem
                )
                PreviousNextButtons(
                    onBefore = {
                        if (obraAtual <= 1) {
                            obraAtual = obras.size
                        } else {
                            obraAtual--
                        }

                    },
                    onNext = {
                        if (obraAtual >= obras.size) {
                            obraAtual = 1
                        } else {
                            obraAtual++
                        }
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Informacoes(
    modifier: Modifier = Modifier,
    nome: String = "Obra de Arte",
    autor: String = "Autor",
    ano: Int = 0
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Text(
            nome,
            fontSize = 36.sp,
            fontWeight = FontWeight.Thin
        )
        Text(
            "$autor ($ano)",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ObraDeArte(
    modifier: Modifier = Modifier,
    @DrawableRes imagem: Int = R.drawable.ic_launcher_background
) {
    Surface(
        shadowElevation = 16.dp,
        tonalElevation = 2.dp,
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1f)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            Image(
                painterResource(imagem),
                contentDescription = null,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviousNextButtons(
    modifier: Modifier = Modifier,
    onBefore: () -> Unit = {},
    onNext: () -> Unit = {}
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier
            .height(64.dp)
            .fillMaxWidth()
    ) {
        Button(
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            onClick = onBefore
        ) {
            Text("Anterior")
        }
        Button(
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            onClick = onNext
        ) {
            Text("Próximo")
        }
    }
}