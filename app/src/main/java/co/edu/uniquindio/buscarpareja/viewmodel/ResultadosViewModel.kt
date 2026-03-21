package co.edu.uniquindio.buscarpareja.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

// ViewModel para la pantalla de resultados: Gestiona el estado de los resultados del juego

class ResultadosViewModel : ViewModel() {
    
    var nombreJugador by mutableStateOf("")
        private set
    
    var movimientos by mutableStateOf(0)
        private set
    
    var calificacion by mutableStateOf("")
        private set

    // Establece los resultados del juego
    fun establecerResultados(nombre: String, numeroMovimientos: Int) {
        nombreJugador = nombre
        movimientos = numeroMovimientos
        calificacion = calcularCalificacion(numeroMovimientos)
    }

    // Calcula la calificación basada en el número de movimientos
    private fun calcularCalificacion(movimientos: Int): String {
        return when {
            movimientos <= 12 -> "¡Excelente! 🥳"
            movimientos <= 16 -> "¡Muy bien!😼"
            movimientos <= 20 -> "¡Bien hecho! 👍"
            else -> "¡Sigue practicando! 😭"
        }
    }
}
