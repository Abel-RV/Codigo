// Navigation.kt
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun MyAppNavigation() {
    val navController = rememberNavController() // Creamos el NavController

    NavHost(
        navController = navController,
        startDestination = Screen.MainScreen.route // Definimos la pantalla inicial
    ) {
        // Ruta para la pantalla principal
        composable(
            route = Screen.MainScreen.route
        ) {
            // Llamamos al composable que representa la pantalla principal
            MainScreen(navController)
        }
        // DetalleScreen se añadirá en el siguiente paso
        // Ruta para la pantalla detailed con argumento
        composable(
            route = Screen.DetailScreen.route, // Usamos la ruta definida
            // Definimos la lista de argumentos esperados
            arguments = listOf(
                navArgument("name") { // El nombre del argumento debe coincidir
                    type = androidx.navigation.NavType.StringType // Tipo del argumento
                    // nullable = true // Opcional: Si el argumento puede ser nulo
                    // defaultValue = "Anónimo" // Opcional: Valor por defecto
                }
            )
        ) { navBackStackEntry -> // Recibimos el backStackEntry
            // Extraemos el argumento 'name' del backStackEntry
            val name = navBackStackEntry.arguments?.getString("name") ?: "Anónimo"
            // Llamamos al composable de detalle pasando el argumento
            DetailScreen(name = name) // Pasamos el nombre
        }

    }
}
