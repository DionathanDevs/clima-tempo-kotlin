package com.example.meua

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


data class PrevisaoPorHora(
    val hora: String,
    val icone: ImageVector,
    val temperatura: Int
)

data class PrevisaoDiaria(
    val dia: String,
    val icone: ImageVector,
    val tempMax: Int,
    val tempMin: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color(0xFF1E2A32)
            ) {
                TelaDePrevisao()
            }
        }
    }
}

@Composable
fun TelaDePrevisao() {

    val previsaoHoras = listOf(
        PrevisaoPorHora("14:00", Icons.Default.WbSunny, 25),
        PrevisaoPorHora("15:00", Icons.Default.WbSunny, 24),
        PrevisaoPorHora("16:00", Icons.Default.Cloud, 23),
        PrevisaoPorHora("17:00", Icons.Default.Cloud, 22),
        PrevisaoPorHora("18:00", Icons.Default.Cloud, 20)
    )

    val previsaoDias = listOf(
        PrevisaoDiaria("Hoje", Icons.Default.WbSunny, 28, 15),
        PrevisaoDiaria("Amanhã", Icons.Default.Cloud, 22, 14),
        PrevisaoDiaria("Sexta", Icons.Default.WbSunny, 29, 17),
        PrevisaoDiaria("Sábado", Icons.Default.WbSunny, 30, 18),
        PrevisaoDiaria("Domingo", Icons.Default.Cloud, 25, 16)
    )


    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item { ClimaAtualCard() }
        item { Spacer(modifier = Modifier.height(24.dp)) }
        item { PrevisaoProximasHoras(previsaoHoras) }
        item { Spacer(modifier = Modifier.height(24.dp)) }
        item { PrevisaoProximosDias(previsaoDias) }
    }
}

@Composable
fun ClimaAtualCard() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Ícone de localização",
                tint = Color.White,
                modifier = Modifier.size(20.dp) // <- Usando .dp
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = "Curitiba, PR", color = Color.White, fontSize = 20.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Icon(
            imageVector = Icons.Default.WbSunny,
            contentDescription = "Ícone do tempo atual",
            tint = Color(0xFFFFC107),
            modifier = Modifier.size(80.dp) // <- Usando .dp
        )
        Text(text = "25°", color = Color.White, fontSize = 80.sp, fontWeight = FontWeight.Bold)
        Text(text = "Ensolarado", color = Color.White, fontSize = 22.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text(text = "Máx: 28°", color = Color.White, fontSize = 16.sp)
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = "Mín: 15°", color = Color.White, fontSize = 16.sp)
        }
    }
}


@Composable
fun PrevisaoProximasHoras(previsoes: List<PrevisaoPorHora>) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Previsão por hora",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        LazyRow {
            items(previsoes) { previsao ->
                PrevisaoHoraItem(previsao)
            }
        }
    }
}


@Composable
fun PrevisaoHoraItem(previsao: PrevisaoPorHora) {
    Card(
        modifier = Modifier.padding(end = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = previsao.hora, color = Color.White, fontWeight = FontWeight.Bold)
            Icon(
                imageVector = previsao.icone,
                contentDescription = null,
                tint = Color(0xFFFFC107),

                modifier = Modifier.size(32.dp)
            )
            Text(text = "${previsao.temperatura}°", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}


@Composable
fun PrevisaoProximosDias(previsoes: List<PrevisaoDiaria>) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.1f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Próximos 5 dias",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            previsoes.forEach { previsao ->
                PrevisaoDiaItem(previsao)
            }
        }
    }
}

@Composable
fun PrevisaoDiaItem(previsao: PrevisaoDiaria) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = previsao.dia, color = Color.White, modifier = Modifier.weight(1f))
        Icon(
            imageVector = previsao.icone,
            contentDescription = null,
            tint = Color(0xFFFFC107),
            modifier = Modifier.size(32.dp) // <- Usando .dp
        )
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.End) {
            Text(text = "${previsao.tempMax}°", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "${previsao.tempMin}°", color = Color.Gray)
        }
    }
}