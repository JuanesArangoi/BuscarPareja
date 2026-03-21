package co.edu.uniquindio.buscarpareja.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.uniquindio.buscarpareja.model.Carta
import co.edu.uniquindio.buscarpareja.viewmodel.JuegoViewModel


@Composable
fun PantallaJuego(
    viewModel: JuegoViewModel,
    nombreJugador: String,
    onJuegoTerminado: (Int) -> Unit
) {
    // Inicializar el juego al entrar a la pantalla
    LaunchedEffect(Unit) {
        viewModel.inicializarJuego()
    }
    
    // Observar el estado del juego
    val cartas = viewModel.cartas
    val movimientos = viewModel.movimientos
    val parejasEncontradas = viewModel.parejasEncontradas
    val juegoTerminado = viewModel.juegoTerminado
    
    // Navegar a resultados cuando el juego termina
    LaunchedEffect(juegoTerminado) {
        if (juegoTerminado) {
            onJuegoTerminado(movimientos)
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center // Centra el contenido verticalmente
    ) {
        // Encabezado con información del juego
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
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
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Tablero de juego 4x4
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight() // Evita que ocupe todo el espacio si no es necesario
        ) {
            items(cartas) { carta ->
                CartaItem(
                    carta = carta,
                    onClick = { viewModel.voltearCarta(carta) }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Botón para reiniciar
        OutlinedButton(
            onClick = { viewModel.reiniciarJuego() },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
        ) {
            Text(
                "Reiniciar Juego",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

// Componente que representa una carta individual
@Composable
fun CartaItem(
    carta: Carta,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .aspectRatio(1f)
            .padding(2.dp),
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
            if (carta.estaVolteada || carta.estaEmparejada) {
                Image(
                    painter = painterResource(id = carta.imagenRes),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    contentScale = ContentScale.Fit
                )
            } else {
                Text(
                    text = "?",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
