package com.codelab.basicstatecodelab

import ProfileScreen
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.codelab.basicstatecodelab.ui.theme.BasicStateCodelabTheme

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon

import androidx.compose.material.icons.Icons
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.w3c.dom.Text

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BasicStateCodelabTheme {
                val navController = rememberNavController()
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = "wellness"){
                        // Ruta "wellness" -> Muestra WellnessScreen
                        composable("wellness") { WellnessScreen(navController = navController) }

                        // Ruta "profile" -> Muestra ProfileScreen
                        composable("profile") { ProfileScreen(navController = navController) }

                    }

                }
            }
        }
    }
}








/*
fun WaterCounter(modifier: Modifier = Modifier) {

    Column(modifier = modifier.padding(16.dp)) {
        var count by remember{mutableStateOf(0)}
        if (count > 0){
            var showTask:Boolean by remember {mutableStateOf(true) }
            if (showTask){
                WellnessTaskItem(
                    onClose = {showTask = false},
                    taskName = "Has dado hoy tu paseo de 15 minutos?"
                )
            }
            Text(
                text = "Has bebido ${count} vasos de agua"
            )
        }

        Row {
            Button(onClick = { count++ }, Modifier.padding(top = 16.dp), enabled = count <= 10) {
                Text("Uno más")
            }
            Button(onClick = {count = 0}, Modifier.padding(start = 8.dp).padding(top = 16.dp)){
                Text("Borrar cuenta de vasos")
            }
        }
    }
}

@Composable
fun WellnessTaskItem(
    taskName: String,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
){
    Row(modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ){
        Text(modifier = Modifier
            .weight(1f)
            .padding(start = 16.dp),
            text = taskName
            )
        IconButton(onClick = onClose) {
            Icon(Icons.Filled.Close, contentDescription = "Close")
        }
    }
}
*/

@Preview(showBackground = true)
@Composable
fun WaterCounterPreview() {
    BasicStateCodelabTheme {
        WellnessScreen()
    }
}