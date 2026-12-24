package com.prismcrew.translate.ui.translate.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prismcrew.translate.backend.LanguageOption

@Composable
fun SourceInputCard(
    sourceLang: LanguageOption,
    inputText: String,
    isLoading: Boolean,
    seasonColors: List<Color> = PrismColors.PrismSpectrum,
    accentColor: Color = PrismColors.Cyan,
    onInputChange: (String) -> Unit,
    onPasteClick: () -> Unit,
    onClearClick: () -> Unit,
    onTranslateClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(PrismColors.CardSurface)
            .border(1.dp, PrismColors.BorderSubtle, RoundedCornerShape(24.dp))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = sourceLang.flag, fontSize = 14.sp)
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = sourceLang.name.uppercase(),
                    color = PrismColors.TextSecondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.2.sp
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                ActionIconBadge(
                    icon = Icons.Rounded.ContentPaste,
                    tint = PrismColors.TextSecondary,
                    onClick = onPasteClick
                )
                AnimatedVisibility(visible = inputText.isNotEmpty()) {
                    ActionIconBadge(
                        icon = Icons.Rounded.Close,
                        tint = PrismColors.Pink,
                        onClick = onClearClick
                    )
                }
            }
        }

        TextField(
            value = inputText,
            onValueChange = { if (it.length <= 2000) onInputChange(it) },
            placeholder = {
                Text(
                    text = "Çevirmek istediğiniz metni buraya yazın veya yapıştırın...",
                    color = PrismColors.TextMuted,
                    fontSize = 15.sp
                )
            },
            textStyle = TextStyle(
                color = PrismColors.TextPrimary,
                fontSize = 17.sp,
                lineHeight = 25.sp
            ),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = accentColor
            ),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 120.dp, max = 190.dp)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${inputText.length} / 2000",
                color = if (inputText.length > 1850) PrismColors.Pink else PrismColors.TextMuted,
                fontSize = 11.sp
            )

            val enabled = inputText.isNotBlank() && !isLoading
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        if (enabled) Brush.horizontalGradient(seasonColors)
                        else Brush.horizontalGradient(listOf(PrismColors.CardElevated, PrismColors.CardElevated))
                    )
                    .clickable(enabled = enabled) { onTranslateClick() }
                    .padding(horizontal = 22.dp, vertical = 11.dp),
                contentAlignment = Alignment.Center
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = Color.White,
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(18.dp)
                    )
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = if (enabled) Color.White else PrismColors.TextMuted,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Çevir",
                            color = if (enabled) Color.White else PrismColors.TextMuted,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}
@Composable
fun TargetOutputCard(
    targetLang: LanguageOption,
    translatedText: String,
    isLoading: Boolean,
    seasonColors: List<Color> = PrismColors.PrismSpectrum,
    accentColor: Color = PrismColors.Cyan,
    onSpeakClick: () -> Unit,
    onCopyClick: () -> Unit,
    onShareClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "border_flow")
    val borderAlpha by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.85f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600),
            repeatMode = RepeatMode.Reverse
        ),
        label = "border_alpha"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(PrismColors.CardSurface)
            .border(
                width = 1.2.dp,
                brush = Brush.linearGradient(
                    colors = seasonColors.map {
                        it.copy(alpha = if (translatedText.isNotEmpty()) borderAlpha else 0.35f)
                    }
                ),
                shape = RoundedCornerShape(24.dp)
            )
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = targetLang.flag, fontSize = 14.sp)
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = targetLang.name.uppercase(),
                    color = accentColor,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.2.sp
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                ActionIconBadge(
                    icon = Icons.AutoMirrored.Rounded.VolumeUp,
                    tint = accentColor,
                    onClick = onSpeakClick
                )
                ActionIconBadge(
                    icon = Icons.Rounded.ContentCopy,
                    tint = PrismColors.TextPrimary,
                    onClick = onCopyClick
                )
                ActionIconBadge(
                    icon = Icons.Rounded.Share,
                    tint = seasonColors.last(),
                    onClick = onShareClick
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (isLoading) {
            LinearProgressIndicator(
                color = accentColor,
                trackColor = PrismColors.CardElevated,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        Text(
            text = when {
                isLoading -> "Prizma nöral motoru çeviriyor..."
                translatedText.isEmpty() -> "Çeviri sonucu burada görünecek..."
                else -> translatedText
            },
            color = if (translatedText.isEmpty() || isLoading) PrismColors.TextMuted else PrismColors.TextPrimary,
            fontSize = 18.sp,
            lineHeight = 27.sp,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 120.dp)
        )
    }
}

@Composable
private fun ActionIconBadge(
    icon: ImageVector,
    tint: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(PrismColors.CardElevated)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(17.dp)
        )
    }
}
