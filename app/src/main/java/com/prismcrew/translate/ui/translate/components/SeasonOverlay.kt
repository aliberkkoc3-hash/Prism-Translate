package com.prismcrew.translate.ui.translate.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prismcrew.translate.backend.core.SeasonConfig
import com.prismcrew.translate.backend.core.SeasonManager
import com.prismcrew.translate.backend.core.SeasonType

@Composable
fun SeasonBannerAndControls(
    season: SeasonConfig,
    onCycleSeason: () -> Unit
) {
    var muted by remember { mutableStateOf(SeasonManager.isMusicMuted) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Sezon Rozeti (Dokunulunca temalar arasında test geçişi de yapılabilir)
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(14.dp))
                .background(Brush.horizontalGradient(season.badgeColors))
                .border(1.dp, Color.White.copy(alpha = 0.25f), RoundedCornerShape(14.dp))
                .clickable { onCycleSeason() }
                .padding(horizontal = 12.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (season.type == SeasonType.DEFAULT) "✨ PRISM CREW STANDARD EDITION" else season.badgeText,
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.8.sp,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }

        // Arka Plan Müziği (freakyMenu) Aç/Kapat Butonu
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(PrismColors.CardSurface)
                .border(1.dp, season.glowColor.copy(alpha = 0.5f), CircleShape)
                .clickable { muted = SeasonManager.toggleMute() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (muted) Icons.AutoMirrored.Rounded.VolumeOff else Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = "Müzik Aç/Kapat",
                tint = if (muted) PrismColors.TextMuted else season.glowColor,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun SeasonFloatingParticles(season: SeasonConfig) {
    if (season.particles.isEmpty()) return

    val infiniteTransition = rememberInfiniteTransition(label = "season_particles")
    val fallProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "particle_fall"
    )

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val widthDp = maxWidth
        val heightDp = maxHeight
        val slots = listOf(0.1f, 0.28f, 0.5f, 0.72f, 0.88f)

        slots.forEachIndexed { index, xRatio ->
            val emoji = season.particles[index % season.particles.size]
            val offsetProgress = (fallProgress + index * 0.22f) % 1f
            val yPos = heightDp * offsetProgress
            val xPos = widthDp * xRatio

            Text(
                text = emoji,
                fontSize = 18.sp,
                modifier = Modifier
                    .offset(x = xPos, y = yPos)
                    .alpha(0.32f)
            )
        }
    }
}
