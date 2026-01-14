package id.antasari.p5datasave_230104040224.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = KevaGreen,
    secondary = KevaBlue,
    tertiary = KevaTeal
)

private val DarkColors = darkColorScheme(
    primary = KevaGreen,
    secondary = KevaBlue,
    tertiary = KevaTeal
)

@Composable
fun KevaTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        typography = KevaTypography,
        shapes = KevaShapes,
        content = content
    )
}
