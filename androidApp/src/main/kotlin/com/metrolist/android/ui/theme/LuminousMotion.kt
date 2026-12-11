/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.android.ui.theme

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer

data class LuminousMotion(
    val morphBurst: SpringSpec<Float>,
    val liquidSettle: SpringSpec<Float>,
    val tactilePressScale: Float,
    val tactilePress: SpringSpec<Float>,
    val spatialTransition: SpringSpec<Float>,
    val orbAutoCollapseDelayMs: Long,
    val orbBreathingCycleMs: Int,
)

val LUMINOUS =
    LuminousMotion(
        morphBurst = spring(dampingRatio = 0.76f, stiffness = 440f),
        liquidSettle = spring(dampingRatio = 0.82f, stiffness = 380f),
        tactilePressScale = 0.94f,
        tactilePress = spring(dampingRatio = 0.80f, stiffness = 600f),
        spatialTransition = spring(dampingRatio = 0.80f, stiffness = 350f),
        orbAutoCollapseDelayMs = 1000L,
        orbBreathingCycleMs = 2600,
    )

val LocalLuminousMotion = staticCompositionLocalOf { LUMINOUS }

@Composable
fun Modifier.luminousTactilePress(isPressed: Boolean): Modifier {
    val motion = LocalLuminousMotion.current
    val scale by
        animateFloatAsState(
            targetValue = if (isPressed) motion.tactilePressScale else 1f,
            animationSpec = motion.tactilePress,
            label = "luminousTactilePress",
        )
    return graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}

@Composable
fun Modifier.luminousOrbBreathing(isPlaying: Boolean): Modifier {
    if (!isPlaying) {
        return graphicsLayer {
            scaleX = 1f
            scaleY = 1f
        }
    }

    val motion = LocalLuminousMotion.current
    val transition = rememberInfiniteTransition(label = "luminousOrbBreathing")
    val scale by
        transition.animateFloat(
            initialValue = 1f,
            targetValue = 1.04f,
            animationSpec =
                infiniteRepeatable(
                    animation = tween(durationMillis = motion.orbBreathingCycleMs / 2),
                    repeatMode = RepeatMode.Reverse,
                ),
            label = "luminousOrbBreathingScale",
        )
    return graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}
