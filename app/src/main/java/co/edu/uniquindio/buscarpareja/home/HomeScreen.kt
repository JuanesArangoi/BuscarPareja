package co.edu.uniquindio.buscarpareja.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    onStartGame: (String) -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Juego de Memoria",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Encuentra todas las parejas de cartas",
            style = MaterialTheme.typography.bodyMedium
        )

        OutlinedTextField(
            value = viewModel.nombre,
            onValueChange = {
                viewModel.onNombreChange(it)
            },
            label = { Text("Ingresa tu nombre") }
        )

        Button(
            onClick = {
                onStartGame(viewModel.nombre)
            },
            enabled = viewModel.isNombreValido()
        ) {
            Text("Iniciar juego")
        }
    }
}