package co.edu.uniquindio.buscarpareja.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.uniquindio.buscarpareja.R
import co.edu.uniquindio.buscarpareja.model.Carta
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// ViewModel que gestiona el estado del juego de memoria

class JuegoViewModel : ViewModel() {
    
    // Estado del juego
    var cartas by mutableStateOf(listOf<Carta>())
        private set
    
    var movimientos by mutableStateOf(0)
        private set
    
    var parejasEncontradas by mutableStateOf(0)
        private set
    
    var juegoTerminado by mutableStateOf(false)
        private set
    
    var puedeVoltear by mutableStateOf(true)
        private set
    
    // Identificadores de recursos de imagen para las cartas (8 parejas)
    private val imagenes = listOf(
        R.drawable.cait,
        R.drawable.g,
        R.drawable.lux,
        R.drawable.miss,
        R.drawable.happy,
        R.drawable.sera,
        R.drawable.s,
        R.drawable.r
    )
    
    // Inicializa el juego creando y mezclando las cartas
    fun inicializarJuego() {
        // Crear parejas de cartas
        val listaCartas = mutableListOf<Carta>()
        imagenes.forEachIndexed { index, imagenRes ->
            // Crear dos cartas con la misma imagen
            // Usamos el index como parte del ID para asegurar unicidad
            listaCartas.add(Carta(id = index * 2, imagenRes = imagenRes))
            listaCartas.add(Carta(id = index * 2 + 1, imagenRes = imagenRes))
        }
        
        // Mezclar las cartas aleatoriamente
        cartas = listaCartas.shuffled()
        movimientos = 0
        parejasEncontradas = 0
        juegoTerminado = false
        puedeVoltear = true
    }
    
    // Maneja el evento de voltear una carta
    fun voltearCarta(carta: Carta) {
        // Validaciones: no voltear si ya está volteada, emparejada, o si no se puede voltear
        if (!puedeVoltear || carta.estaVolteada || carta.estaEmparejada) {
            return
        }
        
        // Obtener cartas actualmente volteadas (sin emparejar)
        val cartasVolteadas = cartas.filter { it.estaVolteada && !it.estaEmparejada }
        
        // Si ya hay 2 cartas volteadas, no permitir voltear más
        if (cartasVolteadas.size >= 2) {
            return
        }
        
        // Voltear la carta seleccionada
        cartas = cartas.map {
            if (it.id == carta.id) it.copy(estaVolteada = true)
            else it
        }
        
        // Verificar si ahora hay 2 cartas volteadas
        val nuevasCartasVolteadas = cartas.filter { it.estaVolteada && !it.estaEmparejada }
        
        if (nuevasCartasVolteadas.size == 2) {
            movimientos++
            puedeVoltear = false
            
            // Verificar si las cartas son pareja (comparando el recurso de imagen)
            viewModelScope.launch {
                delay(1000) // Esperar 1 segundo para que el jugador vea las cartas
                
                if (nuevasCartasVolteadas[0].imagenRes == nuevasCartasVolteadas[1].imagenRes) {
                    // Son pareja: marcarlas como emparejadas
                    cartas = cartas.map {
                        if (it.id == nuevasCartasVolteadas[0].id || it.id == nuevasCartasVolteadas[1].id) {
                            it.copy(estaEmparejada = true)
                        } else it
                    }
                    parejasEncontradas++
                    
                    // Verificar si el juego terminó
                    if (parejasEncontradas == 8) {
                        juegoTerminado = true
                    }
                } else {
                    // No son pareja: voltearlas de nuevo
                    cartas = cartas.map {
                        if (it.id == nuevasCartasVolteadas[0].id || it.id == nuevasCartasVolteadas[1].id) {
                            it.copy(estaVolteada = false)
                        } else it
                    }
                }
                
                puedeVoltear = true
            }
        }
    }
    
    // Reinicia el juego
    fun reiniciarJuego() {
        inicializarJuego()
    }
}
