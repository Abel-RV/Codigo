package com.example.composebasics

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composebasics.ui.theme.ComposeBasicsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeBasicsTheme {
                // Greeting("Antonio Martinez") Bloque 1
                /* Bloque 2 TarjetaPerfil(
                    nombre = "María González",
                    cargo = "Jefa de proyecto"
                )
                TarjetaContacto(nombre="Antonio Martínez",
                    telefono="+34 616 44 31 20")

                 */
                /* Bloque 3
                TarjetaProducto(
                    nombre = "Auriculares Bluetooth",
                    precio = "49,99 €"
                )

                 */
                // Bloque 4 CounterApp()

                MessageCard(Message(author = "Antonio", body = "Probamos varias previews"))

            }
        }
    }
}

// Bloque 5
data class Message(val author: String, val body: String)

@Composable
fun MessageCard(message: Message) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        modifier = Modifier.padding(8.dp)
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            // Avatar simulado
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Column {
                Text(
                    text = message.author,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = message.body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/* Bloque 4
@Composable
fun CounterApp() {
    var contador by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Contador: $contador", fontSize = 24.sp)

        Spacer(Modifier.height(16.dp))

        Button(onClick = { contador++ }) {
            Text("Sumar")
        }

        Button(onClick = { if (contador > 0) contador-- }, enabled =
            contador > 0) {
            Text("Restar")
        }
    }
}
@Composable
fun CounterMejorado() {
    var contador by remember { mutableStateOf(0) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        color = Color(0xFFF5F5F5)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Texto del contador con color dinámico
            Text(
                text = "Contador: $contador",
                fontSize = 32.sp,
                color = if (contador % 2 == 0) Color.Black else Color.Red
            )

            Spacer(Modifier.height(16.dp))

            // Mensaje especial al llegar a 10
            if (contador == 10) {
                Text(
                    text = "¡Has llegado a 10!",
                    fontSize = 24.sp,
                    color = Color.Green
                )
                Spacer(Modifier.height(16.dp))
            }

            // Botones de control
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = { contador++ }) {
                    Text("Sumar")
                }

                Button(
                    onClick = { if (contador > 0) contador-- },
                    enabled = contador > 0
                ) {
                    Text("Restar")
                }

                Button(onClick = { contador = 0 }) {
                    Text("Reiniciar")
                }
            }
        }
    }
}*/
/* Bloque 3
// Tarea bloque 3
@Composable
fun TarjetaProducto(
    nombre: String,
    precio: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(Color.White, RoundedCornerShape(12.dp))
            .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Columna con información del producto
        Column(
            modifier = Modifier.weight(1f)
        ) {
            // Nombre del producto (texto grande)
            Text(
                text = nombre,
                fontSize = 20.sp,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Precio (texto más pequeño)
            Text(
                text = precio,
                fontSize = 16.sp,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Botón "Añadir al carrito" empujado a la derecha
        Button(
            onClick = { println("Añadido al carrito: $nombre") },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue,
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Añadir al carrito")
        }
    }
}
*/
/* Ejemplo Bloque 3
@Composable
fun TarjetaUsuario(usuario: Usuario) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(Color.White, MaterialTheme.shapes.medium)
            .border(1.dp, Color.Gray, MaterialTheme.shapes.medium)
            .clip(MaterialTheme.shapes.medium),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(R.drawable.imagen),
            contentDescription = null,
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .border(2.dp, MaterialTheme.colorScheme.primary,
                    CircleShape)
        )

        Spacer(Modifier.width(12.dp))

        Column {
            Text(
                text = usuario.nombre,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Última conexión: ${usuario.hora}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.weight(1f)) // Empuja hacia la izquierda

        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Enviar mensaje",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .size(36.dp)
                .clickable { /* Abrir chat */ }
        )
    }
}

data class Usuario (val nombre: String, val hora: String)

*/


/* Bloque 2
@Composable
fun TarjetaContacto(
    nombre: String,
    telefono: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. Foto de perfil circular
        Image(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = "Foto de perfil de $nombre",
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 2. Nombre
        Text(
            text = nombre,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 3. Número de teléfono
        Text(
            text = telefono,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 4. Fila de botones
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { println("Llamando a $telefono") },
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            ) {
                Text("Llamar")
            }

            Button(
                onClick = { println("Enviando SMS a $telefono") },
                modifier = Modifier.weight(1f).padding(start = 8.dp)
            ) {
                Text("Enviar SMS")
            }
        }
    }
}

@Composable
fun TarjetaPerfil(nombre: String, cargo: String) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.profile_picture),
            contentDescription = null,
            modifier = Modifier.size(80.dp).clip(CircleShape)
        )
        Spacer(Modifier.height(8.dp))
        Text(text = nombre, style =
            MaterialTheme.typography.titleMedium)
        Text(text = cargo, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun BotoneraHorizontal() {
    Row {
        Button(onClick = { /* ... */ }) { Text("Aceptar") }
        Spacer(modifier = Modifier.width(8.dp))
        Button(onClick = { /* ... */ }) { Text("Cancelar") }
    }
}

@Composable
fun EtiquetaConBadge() {
    Box {
        Image(
            painter = painterResource(R.drawable.imagen),
            contentDescription = "Foto de fondo"
        )
        Text(
            text = "Nuevo",
            color = Color.White,
            modifier = Modifier.align(Alignment.TopEnd)
                .background(Color.Red, CircleShape)
                .padding(4.dp)
        )
    }
}

@Composable
fun PerfilConAcciones() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Fila: Imagen + Nombre
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = null,
                modifier = Modifier.size(50.dp).clip(CircleShape)
            )
            Spacer(Modifier.width(16.dp))
            Text(text = "Ana García", style =
                MaterialTheme.typography.titleMedium)
        }

        // Fila de botones
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { /* Seguir */ }) { Text("Seguir") }
            OutlinedButton(onClick = { /* Mensaje */ }) {
                Text("Mensaje") }
        }
    }
} */

 
/* Bloque 1
@Composable
fun ImagenPerfil() {
    Image(
        painter = painterResource(R.drawable.profile_picture),
        contentDescription = "Foto de perfil",
        modifier = Modifier.size(60.dp).clip(CircleShape)
    )
}

@Composable
fun BotonSimple() {
    Button(
        onClick = {
            println("¡Botón pulsado!")
        },
        modifier = Modifier.padding(8.dp)
    ) {
        Text("Haz clic aquí")
    }
}

@Composable
fun Greeting(name: String) {
    Column( // 4. Color de fondo
        modifier = Modifier
            .background(Color.LightGray)
            .padding(16.dp)
    ) {
        Text(text = "Hola, $name!", fontSize = 20.sp)
        Spacer(modifier = Modifier.height(8.dp)) // 3.- Espacio
        Text(text = "Bienvenido a Jetpack Compose.")
        Spacer(modifier = Modifier.height(8.dp))
        // 2. Mensaje
        Text(
            text = "Estoy aprendiendo Jetpack Compose",
            fontSize = 18.sp
        )
    }
}*/

/*@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeBasicsTheme {
        //Greeting("Antonio Martinez")
        Column {
            /* Ejemplo Bloque 3 TarjetaUsuario(Usuario("Antonio Martínez", "10:15:00")) */
            /*TarjetaContacto(nombre="Antonio Martínez",
                telefono="+34 616 44 31 20")
            TarjetaPerfil(
                nombre = "María González",
                cargo = "Jefa de proyecto"
            )
            BotoneraHorizontal()
            EtiquetaConBadge()
            PerfilConAcciones() */
        }
    }
}*/
/* Bloque 3
@Preview(showBackground = true)
@Composable
fun TarjetaProductoPreview() {
    TarjetaProducto(
        nombre = "Auriculares Bluetooth",
        precio = "49,99 €"
    )
}*/

/* Bloque 4 @Preview(showBackground = true)
@Composable
fun CounterPreview() {
    CounterMejorado()

}*/

// Preview en modo claro
@Preview(
    name = "Light Mode",
    showBackground = true,
    device = Devices.PIXEL_4
)
@Composable
fun MessageCardLightPreview() {
    ComposeBasicsTheme(darkTheme = false) {
        MessageCard(
            Message(
                "Ana García",
                "¡Hola! ¿Cómo estás? Me encanta Jetpack Compose"
            )
        )
    }
}

// Preview en modo oscuro
@Preview(
    name = "Dark Mode",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    device = Devices.PIXEL_4
)
@Composable
fun MessageCardDarkPreview() {
    ComposeBasicsTheme(darkTheme = true) {
        MessageCard(
            Message(
                "Ana García",
                "¡Hola! ¿Cómo estás? Me encanta Jetpack Compose"
            )
        )
    }
}

// Preview con dispositivo diferente y texto largo
@Preview(
    name = "Tablet - Texto largo",
    showBackground = true,
    device = Devices.PIXEL_C
)
@Composable
fun MessageCardTabletPreview() {
    ComposeBasicsTheme {
        MessageCard(
            Message(
                "Luis Martínez",
                "Este es un mensaje mucho más largo para probar cómo se adapta el componente cuando el texto ocupa varias líneas. Es importante verificar que el diseño se mantiene legible y bien estructurado."
            )
        )
    }
}