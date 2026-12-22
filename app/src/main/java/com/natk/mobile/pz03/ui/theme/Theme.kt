package com.natk.mobile.pz03.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val GitColors = darkColorScheme(
    primary = GitGreen,
    onPrimary = GitOnGreen,
    secondary = GitBlue,
    background = GitBackground,
    onBackground = GitOnSurface,
    surface = GitSurface,
    onSurface = GitOnSurface,
    surfaceVariant = GitSurfaceVariant,
    onSurfaceVariant = GitMuted,
    outline = GitOutline,
)

@Composable
fun Pz03Theme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = GitColors, typography = AppTypography, content = content)
}
