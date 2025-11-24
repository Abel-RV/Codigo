// Screen.kt
// Usamos una sealed class para definir los destinos de navegación
sealed class Screen(val route: String) {
    // Cada objeto representa una pantalla con su ruta específica
    object MainScreen : Screen("main_screen")
    object DetailScreen : Screen("detail_screen/{name}") // Ruta con un argumento {name}
}
