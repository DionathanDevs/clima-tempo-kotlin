package com.example.meua

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color


@Composable
fun TelaDeConfiguracoes() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Configurações",
            fontSize = 24.sp,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )


        OpcaoDeConfiguracao(
            icone = Icons.Default.DarkMode,
            titulo = "Modo Escuro",
            descricao = "Ativar o tema escuro do aplicativo"
        )

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        OpcaoDeConfiguracao(
            icone = Icons.Default.Notifications,
            titulo = "Notificações",
            descricao = "Receber alertas de clima"
        )

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        OpcaoDeConfiguracao(
            icone = Icons.Default.Translate,
            titulo = "Idioma",
            descricao = "Português (Brasil)"
        )
    }
}


@Composable
fun OpcaoDeConfiguracao(icone: ImageVector, titulo: String, descricao: String) {

    var isChecked by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icone,
            contentDescription = null,
            modifier = Modifier.size(32.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = titulo, style = MaterialTheme.typography.bodyLarge)
            Text(text = descricao, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }
        Switch(
            checked = isChecked,
            onCheckedChange = { isChecked = it }
        )
    }
}



@Preview(showBackground = true)
@Composable
fun TelaDeConfiguracoesPreview() {

    TelaDeConfiguracoes()
}