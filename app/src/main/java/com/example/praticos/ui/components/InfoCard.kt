package com.example.praticos.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun InfoCard(nomeCom:String,nomeBre:String, categoria:String){
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
        ) {
            Text(
                text = nomeCom,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = nomeBre,
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = categoria,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Preview (showBackground = true)
@Composable
fun PreviewInfoCard(){
    InfoCard(
        nomeCom = "Sigma",
        nomeBre = "Dale",
        categoria = "Kotlin",

    )
}