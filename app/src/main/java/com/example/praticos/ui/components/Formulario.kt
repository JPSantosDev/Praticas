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
    onConfirmar: () -> Unit,
    onLimpar: () -> Unit,
    mudarTexto1: (String) -> Unit,
    mudarTexto2: (String) -> Unit
){
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = textValue1,
            onValueChange = mudarTexto1,
            label = { Text("Nome") }
        )
        OutlinedTextField(
            value = textValue2,
            onValueChange = mudarTexto2,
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
    }
}

@Preview (showBackground = true)
@Composable
fun PreviewFormulario(){
    Formulario(
        textValue1 = "Jean",
        textValue2 = "sim@gmail.com",
        onConfirmar = {},
        onLimpar = {},
        mudarTexto1 = {},
        mudarTexto2 = {}
    )
}