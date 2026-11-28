package com.example.cookbookapp.ui.theme

import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Define o esquema de cores claras usando as cores que criámos no ficheiro Color.kt.
private val LightColorScheme = lightColorScheme(
    primary = PrimaryGreen,
    onPrimary = OnPrimary,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = OnPrimaryContainer,
    background = BackgroundLight,
    onBackground = OnBackground,
    surface = SurfaceLight,
    onSurface = OnSurface,
    error = ErrorColor
)

/**
 * O tema principal da nossa aplicação CookBook.
 * Este Composable "veste" toda a aplicação com as nossas cores e estilos de texto.
 */
@SuppressLint("NewApi") // Anotação para resolver o aviso de compatibilidade de API.
@Composable
fun CookBookAppTheme(
    content: @Composable () -> Unit
) {
    // Usaremos apenas o tema claro para corresponder ao design original.
    val colorScheme = LightColorScheme

    // Este bloco de código muda a cor da barra de estado do sistema (no topo do ecrã).
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Define a cor de fundo da barra de estado para corresponder ao fundo da app.
            window.statusBarColor = colorScheme.background.toArgb()
            // Garante que os ícones da barra de estado (horas, bateria, etc.) fiquem escuros para serem legíveis.
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    // Aplica o tema Material com as nossas personalizações.
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Usa a tipografia definida em Type.kt
        content = content
    )
}