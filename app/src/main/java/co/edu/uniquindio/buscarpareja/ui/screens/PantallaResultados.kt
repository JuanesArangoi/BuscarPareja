package co.edu.uniquindio.buscarpareja.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.uniquindio.buscarpareja.viewmodel.ResultadosViewModel

// Pantalla de resultados: Muestra el nombre del jugador y su puntaje final

@Composable
fun PantallaResultados(
    viewModel: ResultadosViewModel,
    nombre: String,
    movimientos: Int,
    onVolverAJugar: () -> Unit
) {
    // Establecer los resultados al entrar a la pantalla
    LaunchedEffect(Unit) {
        viewModel.establecerResultados(nombre, movimientos)
    }
    
    val nombreJugador = viewModel.nombreJugador
    val movimientosRealizados = viewModel.movimientos
    val calificacion = viewModel.calificacion
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título
        Text(
            text = "¡Juego Completado!",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Tarjeta con resultados
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Nombre del jugador
                Text(
                    text = "Jugador",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = nombreJugador,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Divider(color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.3f))
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Movimientos realizados
                Text(
                    text = "Movimientos realizados",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = movimientosRealizados.toString(),
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Calificación
                Text(
                    text = calificacion,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    textAlign = TextAlign.Center
                )
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Botón para volver a jugar
        Button(
            onClick = onVolverAJugar,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "Volver a Jugar",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
