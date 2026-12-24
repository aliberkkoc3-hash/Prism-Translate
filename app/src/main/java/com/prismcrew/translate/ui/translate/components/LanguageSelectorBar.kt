package com.prismcrew.translate.ui.translate.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prismcrew.translate.backend.LanguageOption

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageSelectorBar(
    sourceLang: LanguageOption,
    targetLang: LanguageOption,
    languages: List<LanguageOption>,
    seasonColors: List<Color> = PrismColors.PrismSpectrum,
    accentColor: Color = PrismColors.Cyan,
    onSourceSelect: (LanguageOption) -> Unit,
    onTargetSelect: (LanguageOption) -> Unit,
    onSwap: () -> Unit
) {
    var selectingForSource by remember { mutableStateOf<Boolean?>(null) }
    var swapAngle by remember { mutableFloatStateOf(0f) }

    val animatedAngle by animateFloatAsState(
        targetValue = swapAngle,
        animationSpec = tween(380),
        label = "swap_anim"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(PrismColors.CardSurface)
            .border(1.dp, PrismColors.BorderSubtle, RoundedCornerShape(22.dp))
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        LanguagePill(
            lang = sourceLang,
            onClick = { selectingForSource = true },
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(PrismColors.CardElevated)
                .border(
                    width = 1.2.dp,
                    brush = Brush.linearGradient(seasonColors),
                    shape = CircleShape
                )
                .clickable {
                    swapAngle += 180f
                    onSwap()
                },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.SwapHoriz,
                contentDescription = "Dilleri Değiştir",
                tint = accentColor,
                modifier = Modifier
                    .size(22.dp)
                    .rotate(animatedAngle)
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        LanguagePill(
            lang = targetLang,
            onClick = { selectingForSource = false },
            modifier = Modifier.weight(1f)
        )
    }

    selectingForSource?.let { isSource ->
        val currentSelected = if (isSource) sourceLang else targetLang
        ModalBottomSheet(
            onDismissRequest = { selectingForSource = null },
            containerColor = PrismColors.CardSurface,
            dragHandle = { BottomSheetDefaults.DragHandle(color = PrismColors.TextMuted) }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
            ) {
                Text(
                    text = if (isSource) "KAYNAK DİL SEÇİN" else "HEDEF DİL SEÇİN",
                    color = accentColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn(
                    modifier = Modifier.heightIn(max = 360.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(languages) { item ->
                        val isSelected = item.code == currentSelected.code
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (isSelected) accentColor.copy(alpha = 0.16f)
                                    else PrismColors.CardElevated.copy(alpha = 0.6f)
                                )
                                .border(
                                    width = 1.dp,
                                    color = if (isSelected) accentColor.copy(alpha = 0.55f) else Color.Transparent,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .clickable {
                                    if (isSource) onSourceSelect(item) else onTargetSelect(item)
                                    selectingForSource = null
                                }
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(text = item.flag, fontSize = 20.sp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = item.name,
                                    color = if (isSelected) PrismColors.TextPrimary else PrismColors.TextSecondary,
                                    fontSize = 15.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                )
                            }
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = null,
                                    tint = accentColor,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun LanguagePill(
    lang: LanguageOption,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(PrismColors.CardElevated.copy(alpha = 0.7f))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(text = lang.flag, fontSize = 18.sp)
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = lang.name,
            color = PrismColors.TextPrimary,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
        Spacer(modifier = Modifier.width(4.dp))
        Icon(
            imageVector = Icons.Rounded.KeyboardArrowDown,
            contentDescription = null,
            tint = PrismColors.TextSecondary,
            modifier = Modifier.size(16.dp)
        )
    }
}
