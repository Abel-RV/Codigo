package com.example.tarjetacontacto

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat.Style
import com.example.tarjetacontacto.ui.theme.TarjetaContactoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TarjetaContactoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Abel","615182538",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String,telefono:String, modifier: Modifier = Modifier) {
   Column(modifier=modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
       ImagenPerfil()
       Spacer(modifier=Modifier.height(16.dp))
       Text(
           text = name,
           style = MaterialTheme.typography.headlineMedium,
           modifier = modifier
       )
       Spacer(modifier=Modifier.height(8.dp))
       Text(
           text = telefono,
           style = MaterialTheme.typography.headlineMedium,
           modifier = modifier
       )
       Spacer(modifier=Modifier.height(8.dp))
       Text(
           text =telefono,
           modifier = modifier
       )
       Spacer(modifier=Modifier.height(24.dp))
       Row(modifier = Modifier.fillMaxSize(), horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceEvenly){
           Button(
               onClick = {Toast.makeText(LocalContext.current,"mNEJSAE",Toast.LENGTH_SHORT).show()}
           ) {
               Text("Llamar")
           }
       }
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
    TarjetaContactoTheme {
        Greeting("Abel","615182538")
    }
}