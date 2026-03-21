package co.edu.uniquindio.buscarpareja.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = PurplePrimary,
    secondary = PinkAccent,
    tertiary = DarkPurple,
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.White,
    onSecondary = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = PurplePrimary,
    secondary = PinkAccent,
    tertiary = DarkPink,
    background = PinkLight,
    surface = Color.White,
    primaryContainer = PurpleLight,
    onPrimaryContainer = DarkPurple,
    secondaryContainer = PinkLight,
    onSecondaryContainer = DarkPink,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = DarkPurple,
    onSurface = DarkPurple
)

@Composable
fun BuscarParejaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Deshabilitamos dynamicColor para que use nuestra paleta personalizada
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
