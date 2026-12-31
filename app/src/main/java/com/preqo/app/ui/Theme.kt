package com.preqo.app.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Navy = Color(0xFF14213D)
val Coral = Color(0xFFFF5A36)
val Cream = Color(0xFFFFF8F0)

private val colors = lightColorScheme(
    primary = Navy,
    onPrimary = Cream,
    background = Cream,
    onBackground = Navy,
    surface = Cream,
    onSurface = Navy,
    onSurfaceVariant = Color(0xFF4A5570),
)

@Composable
fun PreqoTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = colors, content = content)
}
