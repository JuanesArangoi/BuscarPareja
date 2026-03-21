package co.edu.uniquindio.buscarpareja.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {
    var nombre by mutableStateOf("")
        private set

    fun onNombreChange(nuevoNombre: String) {
        nombre = nuevoNombre
    }

    fun isNombreValido(): Boolean {
        return nombre.isNotBlank()
    }
}