package co.edu.uniquindio.buscarpareja.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

// ViewModel para la pantalla de inicio: gestiona el nombre del jugador
class InicioViewModel : ViewModel() {
    
    var nombre by mutableStateOf("")
        private set
    
    var mostrarError by mutableStateOf(false)
        private set
    
    // Actualiza el nombre del jugador

    fun actualizarNombre(nuevoNombre: String) {
        nombre = nuevoNombre
        mostrarError = false
    }
    
    // Valida que el nombre no esté vacío
    fun validarNombre(): Boolean {
        return if (nombre.isNotBlank()) {
            true
        } else {
            mostrarError = true
            false
        }
    }
    
    // Obtiene el nombre limpio sin espacios extras
    fun obtenerNombre(): String {
        return nombre.trim()
    }
}
