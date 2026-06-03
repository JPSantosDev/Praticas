package com.example.praticos.ui.screens

import android.icu.text.IDNA
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.praticos.ui.components.CabecalhoColumn
import com.example.praticos.ui.components.CabecalhoColumn
import com.example.praticos.ui.components.Formulario
import com.example.praticos.ui.components.InfoCard
import java.text.Normalizer


@Composable
fun IdentificacaoCompetidorScreen(){

    var campo1 by remember() { mutableStateOf("") }
    var campo2 by remember() { mutableStateOf("") }
    var campo3 by remember() { mutableStateOf("") }
    val botaoAtivado = (campo1.isNotBlank() && campo2.isNotBlank())


    Scaffold() { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
        ) {
            CabecalhoColumn()

            Formulario(
                textValue1 = campo1,
                textValue2 = campo2,
                textValue3 = campo3,
                onConfirmar = {if(campo1.isBlank() || campo2.isBlank()){campo1 = "INSIRA UM VALOR NOS DOIS CAMPOS";campo2 = "INSIRA UM VALOR NOS DOIS CAMPOS"} },
                onLimpar = { campo1 = ""; campo2 = "" },
                mudarTexto1 = { campo1 = it },
                mudarTexto2 = { campo2 = it },
                mudarTexto3 = { campo3 = it }
            )
            InfoCard(
                nomeCom = "SIGMA",
                nomeBre = "SIM+",
                categoria = "Kotlin"
            )
        }
    }
}