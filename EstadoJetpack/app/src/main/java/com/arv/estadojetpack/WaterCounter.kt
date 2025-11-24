package com.arv.estadojetpack

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WaterCounter(modifier: Modifier= Modifier){
    Column(modifier= modifier.padding(55.dp)) {
        var contar by rememberSaveable { mutableStateOf(0) }
        if(contar>0){
            /*var showTask by remember { mutableStateOf(true) }
           if(showTask){
               WellnessTaskItem(
                   onClose = {showTask=false},
                   taskName = "¿Has caminado tus 15 minutos diarios?"
               )
           }*/
            Text("Te has bebido $contar vasos de agua")
        }
        Row(Modifier.padding(top=8.dp)) {
            Button(onClick = {},Modifier.padding(top = 8.dp), enabled = contar<10) {
                Text("Añadir")
            }
            Button(onClick = {contar=0},
                Modifier.padding(start = 8.dp)) {
                Text("Clear water count")
            }
        }
    }
}

@Composable
fun StatelessCounter(contar: Int, onIncrement: () -> Unit, modifier: Modifier = Modifier){
    Column(modifier=modifier.padding(55.dp)) {
        if(contar>0){
            Text("Te has bebido $contar vasos de agua")
        }
        Button(onClick = onIncrement,
            Modifier.padding(top = 8.dp),
            enabled = contar<10) {
            Text("Añadir")
        }
    }
}

@Composable
fun AnotherStatelessCounter(contar: Int, onIncrement: () -> Unit, modifier: Modifier = Modifier){
    Column(modifier=modifier.padding(55.dp)) {
        if(contar>0){
            Text("Te has bebido $contar vasos de agua")
        }
        Button(onClick = onIncrement,
            Modifier.padding(top = 8.dp),
            enabled = contar<10) {
            Text("Añadir Zumo")
        }
    }
}

@Composable
fun StatefulCounter(modifier: Modifier= Modifier){
    var contar by rememberSaveable { mutableStateOf(0) }
    StatelessCounter(contar,{contar++})
    AnotherStatelessCounter(contar,{contar*=2})

}