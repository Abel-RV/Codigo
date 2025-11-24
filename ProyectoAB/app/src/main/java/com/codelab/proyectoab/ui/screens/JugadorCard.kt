package com.codelab.proyectoab.ui.screens

import Jugador
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.nio.file.WatchEvent

@Composable
fun jugadorCard(jugador: Jugador){
    var isExpanded by remember { mutableStateOf(false) }

    Card(modifier =
        Modifier.fillMaxWidth()
            .clickable{isExpanded=!isExpanded}
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row {

            }
        }
    }
}