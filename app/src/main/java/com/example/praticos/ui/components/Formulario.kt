package com.example.praticos.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun Formulario(
    textValue1: String,
    textValue2: String,
    textValue3: String,
    onConfirmar: () -> Unit,
    onLimpar: () -> Unit,
    mudarTexto1: (String) -> Unit,
    mudarTexto2: (String) -> Unit,
    mudarTexto3: (String) -> Unit
){
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = textValue1,
            onValueChange = mudarTexto1,
            label = { Text("Nome Completo") }
        )
        OutlinedTextField(
            value = textValue2,
            onValueChange = mudarTexto2,
            label = { Text("Nome Breve") }
        )

        OutlinedTextField(
            value = textValue3,
            onValueChange = mudarTexto3,
            label = { Text("Email") }
        )
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                modifier = Modifier.weight(0.5f),
                onClick = onConfirmar
            ) { Text("Confirmar")}
            Button(
                modifier = Modifier.weight(0.5f),
                onClick = onLimpar
            ) { Text("Limpar") }
        }
        InfoCard(
            nomeCom = textValue1,
            nomeBre = textValue2,
            categoria = textValue3
        )
    }
}

@Preview (showBackground = true)
@Composable
fun PreviewFormulario(){
    Formulario(
        textValue1 = "Curso de Desenvolvimento",
        textValue2 = "DS",
        textValue3 = "sim@gmail.com",
        onConfirmar = {},
        onLimpar = {},
        mudarTexto1 = {},
        mudarTexto2 = {},
        mudarTexto3 = {}
    )
}