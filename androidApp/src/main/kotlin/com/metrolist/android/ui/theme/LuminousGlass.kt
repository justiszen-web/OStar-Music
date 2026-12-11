/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.android.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.HazeColorEffect
import dev.chrisbanes.haze.blur.hazeBlur
import dev.chrisbanes.haze.rememberHazeState

val LocalLuminousHazeState = staticCompositionLocalOf<HazeState?> { null }

@Composable
fun Modifier.luminousGlass(
    shape: Shape = RoundedCornerShape(24.dp),
    tint: Color = MaterialTheme.colorScheme.surface,
): Modifier {
    val hazeState = LocalLuminousHazeState.current
    val blurStyle =
        remember(tint) {
            HazeBlurStyle {
                blurRadius(20.dp)
                backgroundColor(tint.copy(alpha = 0.18f))
                colorEffects(
                    listOf(
                        HazeColorEffect.tint(tint.copy(alpha = 0.16f)),
                        HazeColorEffect.tint(Color.White.copy(alpha = 0.08f)),
                    ),
                )
            }
        }
    val layeredTint =
        remember(tint) {
            Brush.verticalGradient(
                listOf(
                    tint.copy(alpha = 0.62f),
                    tint.copy(alpha = 0.38f),
                    tint.copy(alpha = 0.54f),
                ),
            )
        }
    val specularRim =
        remember(tint) {
            Brush.linearGradient(
                listOf(
                    Color.White.copy(alpha = 0.64f),
                    Color.White.copy(alpha = 0.12f),
                    tint.copy(alpha = 0.28f),
                ),
            )
        }

    return this
        .clip(shape)
        .then(
            if (hazeState != null) {
                Modifier.hazeBlur(
                    input = HazeInput.Sources(hazeState),
                    style = blurStyle,
                )
            } else {
                Modifier
            },
        ).background(layeredTint, shape)
        .border(1.dp, specularRim, shape)
}

@Composable
fun rememberLuminousHazeState(): HazeState = rememberHazeState()
