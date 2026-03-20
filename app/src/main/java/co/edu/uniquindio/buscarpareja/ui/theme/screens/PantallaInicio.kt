package co.edu.uniquindio.buscarpareja.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Pantalla de inicio del juego
 * Muestra las instrucciones y permite ingresar el nombre del jugador
 */
@Composable
fun PantallaInicio(
    onIniciarJuego: (String) -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var mostrarError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título del juego
        Text(
            text = "🎮 Buscar Parejas",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Descripción del juego
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "¿Cómo jugar?",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "• Encuentra todas las parejas de cartas\n" +
                            "• Voltea dos cartas por turno\n" +
                            "• Si coinciden, permanecen descubiertas\n" +
                            "• Si no coinciden, se ocultan de nuevo\n" +
                            "• ¡Completa el tablero en el menor número de movimientos!",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    lineHeight = 24.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Campo de texto para el nombre
        OutlinedTextField(
            value = nombre,
            onValueChange = {
                nombre = it
                mostrarError = false
            },
            label = { Text("Ingresa tu nombre") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = mostrarError,
            supportingText = {
                if (mostrarError) {
                    Text("Por favor ingresa tu nombre")
                }
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botón para iniciar el juego
        Button(
            onClick = {
                if (nombre.isNotBlank()) {
                    onIniciarJuego(nombre.trim())
                } else {
                    mostrarError = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "Iniciar Juego",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
