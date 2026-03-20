package co.edu.uniquindio.buscarpareja.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.uniquindio.buscarpareja.model.Carta
import co.edu.uniquindio.buscarpareja.viewmodel.JuegoViewModel

/**
 * Pantalla principal del juego
 * Muestra el tablero 4x4 con las cartas y la información del juego
 */
@Composable
fun PantallaJuego(
    viewModel: JuegoViewModel,
    onJuegoTerminado: () -> Unit
) {
    // Observar el estado del juego
    val cartas = viewModel.cartas
    val movimientos = viewModel.movimientos
    val parejasEncontradas = viewModel.parejasEncontradas
    val juegoTerminado = viewModel.juegoTerminado

    // Navegar a resultados cuando el juego termina
    LaunchedEffect(juegoTerminado) {
        if (juegoTerminado) {
            onJuegoTerminado()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Encabezado con información del juego
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // Movimientos
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Movimientos",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = movimientos.toString(),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }

                // Parejas encontradas
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Parejas",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "$parejasEncontradas / 8",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tablero de juego 4x4
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(cartas) { carta ->
                CartaItem(
                    carta = carta,
                    onClick = { viewModel.voltearCarta(carta) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botón para reiniciar
        OutlinedButton(
            onClick = { viewModel.reiniciarJuego() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reiniciar Juego")
        }
    }
}

/**
 * Componente que representa una carta individual
 */
@Composable
fun CartaItem(
    carta: Carta,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .aspectRatio(1f)
            .padding(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = when {
                carta.estaEmparejada -> MaterialTheme.colorScheme.tertiaryContainer
                carta.estaVolteada -> MaterialTheme.colorScheme.secondaryContainer
                else -> MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(
            width = 2.dp,
            color = when {
                carta.estaEmparejada -> MaterialTheme.colorScheme.tertiary
                carta.estaVolteada -> MaterialTheme.colorScheme.secondary
                else -> MaterialTheme.colorScheme.outline
            }
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (carta.estaVolteada || carta.estaEmparejada) 0.dp else 4.dp
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (carta.estaVolteada || carta.estaEmparejada) carta.valor else "?",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}