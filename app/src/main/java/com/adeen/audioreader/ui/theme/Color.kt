package com.adeen.audioreader.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme


/* ---------- Brand Blues ---------- */
val Blue50  = Color(0xFFEFF6FF)
val Blue100 = Color(0xFFDBEAFE)
val Blue300 = Color(0xFF93C5FD)
val Blue500 = Color(0xFF4B8CF3) // search bar, chips
val Blue600 = Color(0xFF2563EB) // accent buttons
val Blue700 = Color(0xFF1E63F5) // header background

/* ---------- Neutral Grays ---------- */
val Gray50  = Color(0xFFF9FAFB) // light surface
val Gray100 = Color(0xFFF3F4F6)
val Gray300 = Color(0xFFD1D5DB)
val Gray500 = Color(0xFF6B7280)
val Gray700 = Color(0xFF374151)
val Gray900 = Color(0xFF111827)

/* ---------- Pure ---------- */
val White = Color(0xFFFFFFFF)
val Black = Color(0xFF000000)

/* ---------- Semantic ---------- */
val Success = Color(0xFF22C55E)
val Error   = Color(0xFFEF4444)

val LightColors = lightColorScheme(
    /* Brand */
    primary = Blue700,
    secondary = Blue500,

    /* Backgrounds */
    background = White,
    surface = Gray50,

    /* Text */
    onPrimary = White,
    onSecondary = Black,
    onBackground = Gray500,
    onSurface = Gray900,

    /* Extras */
    error = Error,
    outline = Gray300
)

val DarkColors = darkColorScheme(
    /* Brand */
    primary = Blue300,
    secondary = Blue500,

    /* Backgrounds */
    background = Gray900,
    surface = Gray700,

    /* Text */
    onPrimary = Gray900,
    onSecondary = Gray900,
    onBackground = White,
    onSurface = White,

    /* Extras */
    error = Error,
    outline = Gray500
)
