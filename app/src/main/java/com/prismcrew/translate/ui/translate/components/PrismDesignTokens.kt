package com.prismcrew.translate.ui.translate.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.prismcrew.translate.backend.core.DeviceCompatManager

object PrismColors {
    val DeepBg = Color(0xFF06080D)
    val CardSurface = Color(0xFF0D111A)
    val CardElevated = Color(0xFF131926)
    val Cyan = Color(0xFF00E5FF)
    val Purple = Color(0xFF7C4DFF)
    val Pink = Color(0xFFFF2A85)
    val Emerald = Color(0xFF10B981)
    val TextPrimary = Color(0xFFF8FAFC)
    val TextSecondary = Color(0xFF94A3B8)
    val TextMuted = Color(0xFF475569)

    val PrismSpectrum = listOf(Cyan, Purple, Pink)
    val BorderSubtle = Color.White.copy(alpha = 0.08f)
}

@Composable
fun PrismAmbientBackground(
    glowColor: Color = PrismColors.Purple,
    secondaryGlow: Color = PrismColors.Pink
) {
    val glowShift = if (DeviceCompatManager.supportsHighEndEffects) {
        val infiniteTransition = rememberInfiniteTransition(label = "bg_ambient")
        val animatedShift by infiniteTransition.animateFloat(
            initialValue = 0.25f,
            targetValue = 0.75f,
            animationSpec = infiniteRepeatable(
                animation = tween(7000, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "glow_shift"
        )
        animatedShift
    } else {
        0.5f
    }

    Canvas(modifier = Modifier.fillMaxSize()) {
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    glowColor.copy(alpha = 0.22f),
                    secondaryGlow.copy(alpha = 0.08f),
                    Color.Transparent
                ),
                center = Offset(size.width * glowShift, size.height * 0.08f),
                radius = size.width * 0.85f
            ),
            radius = size.width * 0.85f,
            center = Offset(size.width * glowShift, size.height * 0.08f)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    secondaryGlow.copy(alpha = 0.11f),
                    Color.Transparent
                ),
                center = Offset(size.width * 0.9f, size.height * 0.88f),
                radius = size.width * 0.65f
            ),
            radius = size.width * 0.65f,
            center = Offset(size.width * 0.9f, size.height * 0.88f)
        )

        val step = 44.dp.toPx()
        val lineColor = Color.White.copy(alpha = 0.025f)
        var x = 0f
        while (x < size.width) {
            drawLine(lineColor, Offset(x, 0f), Offset(x, size.height), 1f)
            x += step
        }
        var y = 0f
        while (y < size.height) {
            drawLine(lineColor, Offset(0f, y), Offset(size.width, y), 1f)
            y += step
        }
    }
}
