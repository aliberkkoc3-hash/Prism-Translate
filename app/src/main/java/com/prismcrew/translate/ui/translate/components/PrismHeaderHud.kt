package com.prismcrew.translate.ui.translate.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prismcrew.translate.R
import com.prismcrew.translate.backend.core.DeviceCompatManager

@Composable
fun PrismHeaderHud(
    isTranslating: Boolean,
    execTime: String,
    pingMs: String
) {
    val infiniteTransition = rememberInfiniteTransition(label = "hud_pulse")
    val dotAlpha by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse
        ),
        label = "dot_alpha"
    )

    val statusColor = if (isTranslating) PrismColors.Cyan else PrismColors.Emerald

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(PrismColors.CardSurface.copy(alpha = 0.85f))
            .border(1.dp, PrismColors.BorderSubtle, RoundedCornerShape(20.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.ic_logo_vector),
                contentDescription = "Prism Translate Logo",
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .border(1.dp, PrismColors.BorderSubtle, RoundedCornerShape(10.dp))
            )
                        Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = "PRISM TRANSLATE",
                    color = PrismColors.TextPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp
                )
                Text(
                    text = DeviceCompatManager.getDeviceProfileSummary(),
                    color = PrismColors.TextSecondary,
                    fontSize = 9.sp,
                    letterSpacing = 0.8.sp
                )
            }
        }

        Row(
            modifier = Modifier
                .clip(CircleShape)
                .background(statusColor.copy(alpha = 0.12f))
                .border(1.dp, statusColor.copy(alpha = 0.4f), CircleShape)
                .padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(statusColor.copy(alpha = dotAlpha))
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = when {
                    isTranslating -> "İŞLENİYOR"
                    execTime.isNotEmpty() -> execTime
                    pingMs.isNotEmpty() -> pingMs
                    else -> "HAZIR"
                },
                color = statusColor,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
