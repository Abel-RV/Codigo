package com.example.pantallainteractiva

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import android.util.Size
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pantallainteractiva.ui.theme.PantallaInteractivaTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaInteractivaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Abel Ramírez Villarejo","615182538",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
data class Tarea(val id: Int, val titulo: String, val completada: Boolean)


@Composable
fun Greeting(name: String,telefono:String, modifier: Modifier = Modifier) {
    var contexto=LocalContext.current
   Column(modifier=modifier.background(Color.LightGray).fillMaxSize().padding(16.dp)) {
       ImagenPerfil()
       Text(text = "Hola $name", fontSize = 20.sp)
       Spacer(modifier = Modifier.height(8.dp))
       Text(
           text = telefono,
           style = MaterialTheme.typography.headlineMedium,
           modifier = modifier
       )
       Spacer(modifier = Modifier.height(8.dp))
       Text("Bienvenido a Jetpack Compose")
       Spacer(modifier = Modifier.height(8.dp))
       Text("Estoy aprendiendo Jetpack Compose")
       Spacer(modifier= Modifier.height(16.dp))
       Button(onClick ={
           Toast.makeText(contexto,"Llamando al numero $telefono",Toast.LENGTH_SHORT).show()
       }) {
           Text("Llamar")
       }
       Button(onClick ={
           Toast.makeText(contexto,"Mandando un SMS al numero $telefono",Toast.LENGTH_SHORT).show()
       }) {
           Text("Enviar SMS")
       }
       Text("--------------------------------------------")
       producto("Pelota",19.99,contexto)
       Text("--------------------------------------------")
       contador()
       Text("--------------------------------------------")
   }
}
@Composable
fun Mensaje(nombre:String,telefono:String,modifier: Modifier){
    ImagenPerfil()
    Text(text = "Hola $nombre", fontSize = 20.sp)
    Spacer(modifier = Modifier.height(8.dp))
    Text(
        text = telefono,
        style = MaterialTheme.typography.headlineMedium,
        modifier = modifier
    )
}
/*@Preview(showBackground = true)
@Preview(showBackground = true, name = "Modo oscuro", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun modoClaro(){
    Greeting("Abel","615182538")
}*/
@Composable
fun contador(){
    var contador by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Contador: $contador", fontSize = 24.sp)
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            contador++
        }) {
            Text("Sumar")
        }
        Button(onClick = { if (contador > 0) contador-- }, enabled =
            contador > 0) {
            Text("Restar")
        }
    }
}

@Composable
fun producto(nombre:String,precio: Double,contexto: Context){
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f).padding(8.dp)
        ) {
            Text(
                text = "Producto: $nombre",
                fontSize = 20.sp
            )
            Text(
                text = "Precio: $precio",
                fontSize = 15.sp
            )
        }
        Button(onClick = {
            Toast.makeText(contexto,"Pidiendo el producto $nombre",Toast.LENGTH_SHORT).show()
        }) { Text("Pedir producto")}
    }


}

@Composable
fun ImagenPerfil(){
    Image(
        painter = painterResource(R.drawable.senior),
        contentDescription = "Si",
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape
            )
    )
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PantallaInteractivaTheme {
        Greeting("Abel Ramírez Villarejo","615182538")
    }
}