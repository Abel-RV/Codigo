// DetailScreen.kt
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun DetailScreen(name: String) { // Por ahora sin parámetros
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center // Centrado del contenido
    ) {
        Text(
            text = "¡Hola, $name!", // Texto temporal
            style = MaterialTheme.typography.headlineMedium
        )
    }
}
