package co.edu.uniquindio.buscarpareja

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import co.edu.uniquindio.buscarpareja.navigation.AppNavigation
import co.edu.uniquindio.buscarpareja.ui.theme.BuscarParejaTheme

// Actividad principal de la aplicación
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BuscarParejaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { _ ->
                    // Iniciar la navegación de la aplicación
                    AppNavigation()
                }
            }
        }
    }
}