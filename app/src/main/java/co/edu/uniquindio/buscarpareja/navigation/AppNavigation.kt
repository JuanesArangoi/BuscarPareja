package co.edu.uniquindio.buscarpareja.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import co.edu.uniquindio.buscarpareja.ui.screens.PantallaInicio
import co.edu.uniquindio.buscarpareja.ui.screens.PantallaJuego
import co.edu.uniquindio.buscarpareja.ui.screens.PantallaResultados
import co.edu.uniquindio.buscarpareja.viewmodel.InicioViewModel
import co.edu.uniquindio.buscarpareja.viewmodel.JuegoViewModel
import co.edu.uniquindio.buscarpareja.viewmodel.ResultadosViewModel

// Rutas de navegación de la aplicación
sealed class Rutas(val ruta: String) {
    object Inicio : Rutas("inicio")
    object Juego : Rutas("juego/{nombre}") {
        fun crearRuta(nombre: String) = "juego/$nombre"
    }
    object Resultados : Rutas("resultados/{nombre}/{movimientos}") {
        fun crearRuta(nombre: String, movimientos: Int) = "resultados/$nombre/$movimientos"
    }
}

// Composable que gestiona la navegación de la aplicación

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Rutas.Inicio.ruta
    ) {
        // Pantalla de inicio
        composable(Rutas.Inicio.ruta) {
            val viewModel: InicioViewModel = viewModel()
            
            PantallaInicio(
                viewModel = viewModel,
                onIniciarJuego = { nombre ->
                    navController.navigate(Rutas.Juego.crearRuta(nombre))
                }
            )
        }
        
        // Pantalla de juego
        composable(
            route = Rutas.Juego.ruta,
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val viewModel: JuegoViewModel = viewModel()
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            
            PantallaJuego(
                viewModel = viewModel,
                nombreJugador = nombre,
                onJuegoTerminado = { movimientos ->
                    navController.navigate(Rutas.Resultados.crearRuta(nombre, movimientos)) {
                        popUpTo(Rutas.Inicio.ruta)
                    }
                }
            )
        }
        
        // Pantalla de resultados
        composable(
            route = Rutas.Resultados.ruta,
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("movimientos") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val viewModel: ResultadosViewModel = viewModel()
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            val movimientos = backStackEntry.arguments?.getInt("movimientos") ?: 0
            
            PantallaResultados(
                viewModel = viewModel,
                nombre = nombre,
                movimientos = movimientos,
                onVolverAJugar = {
                    navController.navigate(Rutas.Inicio.ruta) {
                        popUpTo(Rutas.Inicio.ruta) { inclusive = true }
                    }
                }
            )
        }
    }
}
