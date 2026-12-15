package com.example.componentkit_villarosa.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme

// Replace these with your Material Theme Builder export.
val primaryLight = Color(0xFF3A5BA9)
val onPrimaryLight = Color(0xFFFFFFFF)
val primaryContainerLight = Color(0xFFDAE2FF)

val secondaryLight = Color(0xFF4A4A4A)
val onSecondaryLight = Color(0xFFFFFFFF)
val secondaryContainerLight = Color(0xFFE8E8E8)

val tertiaryLight = Color(0xFF7A55D0)
val onTertiaryLight = Color(0xFFFFFFFF)
val tertiaryContainerLight = Color(0xFFE3D9FF)

val surfaceLight = Color(0xFFFBFBFC)
val onSurfaceLight = Color(0xFF1B1B1F)
val surfaceVariantLight = Color(0xFFE7E0EC)
val onSurfaceVariantLight = Color(0xFF49454F)

val primaryDark = Color(0xFFB1C5FF)
val onPrimaryDark = Color(0xFF001E5B)
val primaryContainerDark = Color(0xFF2A447F)

val secondaryDark = Color(0xFFB9B9B9)
val onSecondaryDark = Color(0xFF333036)
val secondaryContainerDark = Color(0xFF4A474D)

val tertiaryDark = Color(0xFFD0BCFF)
val onTertiaryDark = Color(0xFF3F1E8B)
val tertiaryContainerDark = Color(0xFF58398C)

val surfaceDark = Color(0xFF1B1B1F)
val onSurfaceDark = Color(0xFFE6E1EA)
val surfaceVariantDark = Color(0xFF49454F)
val onSurfaceVariantDark = Color(0xFFCAC4D0)

val LightColors = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
)

val DarkColors = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
)