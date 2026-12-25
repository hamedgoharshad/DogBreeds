package com.hamed.common.presentation

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Light = lightColorScheme(
    primary = Color(0xFF4764FA),
    onPrimary = Color.White,
    secondary = Color(0xFF2F777B),
    background = Color.White,
    surface = Color(0xFFF5F7FF),
)

private val Dark = darkColorScheme(
    primary = Color(0xFF9EADFC),
    onPrimary = Color(0xFF25293F),
    secondary = Color(0xFF99E1E5),
)

@Composable
fun DogBreedsTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) Dark else Light, content = content)
}
