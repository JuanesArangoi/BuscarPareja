package co.edu.uniquindio.buscarpareja.model

/**
 * Representa una carta en el juego de memoria
 * @property id Identificador único de la carta
 * @property valor Valor de la carta (para identificar parejas)
 * @property estaVolteada Indica si la carta está visible
 * @property estaEmparejada Indica si la carta ya encontró su pareja
 */
data class Carta(
    val id: Int,
    val imagenRes: Int,
    val estaVolteada: Boolean = false,
    val estaEmparejada: Boolean = false
)