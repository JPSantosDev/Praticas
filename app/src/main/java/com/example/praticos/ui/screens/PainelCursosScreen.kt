package com.example.praticos.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.praticos.ui.components.CabecalhoRow
import com.example.praticos.ui.components.Formulario
import com.example.praticos.ui.components.InfoCard
import com.example.praticos.ui.model.Curso

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PainelCursosScreen(
){
    var campo1 by remember { mutableStateOf("") }
    var campo2 by remember { mutableStateOf("") }
    var campo3 by remember { mutableStateOf("") }
    val cursos = remember { mutableStateListOf<Curso>() }
    var mostrarPopup by remember { mutableStateOf(false) }

    val botaoAtivado = (campo1.isNotBlank() && campo2.isNotBlank())

    Scaffold() { innerPadding->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxWidth()
        ) {
            Formulario(
                textValue1 = campo1,
                textValue2 = campo2,
                textValue3 = campo3,
                onConfirmar = {if(campo1.isBlank() || campo2.isBlank() || campo3.isBlank()) mostrarPopup = true},
                onLimpar = { campo1 = ""; campo2 = "" },
                mudarTexto1 = { campo1 = it },
                mudarTexto2 = { campo2 = it },
                mudarTexto3 = {campo3 = it}

            )
            CabecalhoRow(
                onCriar = {if(campo1.isBlank() || campo2.isBlank()) mostrarPopup = true else cursos.add(Curso(campo1,campo2,campo3)) }
            )
            Column() {
                if(mostrarPopup){
                    AlertDialog(
                        onDismissRequest = {mostrarPopup = false}
                    ){
                        Text("Coloque valores em todos os campos")
                    }
                }
                    cursos.forEach { curso ->
                        InfoCard(curso.nomeCompleto, curso.nomeBreve,curso.categoria)
                        Spacer(Modifier.height(20.dp))
                }
            }
        }
    }
}
