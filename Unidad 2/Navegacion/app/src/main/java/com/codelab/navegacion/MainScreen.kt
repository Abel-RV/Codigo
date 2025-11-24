import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun MainScreen(navController: NavController) {
    var text by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 50.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(36.dp)) // Espacio entre el campo y el botón

        OutlinedTextField(
            value = text,
            onValueChange = { newText -> text = newText },
            label = { Text("Ingresa tu nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp)) // Espacio entre el campo y el botón

        Button(
            onClick = {
                // Navega a la ruta de detalle pasando el nombre como argumento
                // Construimos la ruta manualmente: "detail_screen/{nombre_ingresado}"
                navController.navigate("detail_screen/$text")
                // Si usáramos la función de ayuda Screen.DetailScreen.withArgs(text.text),
                // sería: navController.navigate(Screen.DetailScreen.withArgs(text.text))
            },
            modifier = Modifier.align(Alignment.End) // Alineado a la derecha
        ) {
            Text("Ir a Detalle")
        }


        Text("Hola, $text")
    }
}
