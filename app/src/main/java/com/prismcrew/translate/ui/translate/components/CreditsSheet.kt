package com.prismcrew.translate.ui.translate.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prismcrew.translate.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreditsBottomSheet(
    seasonColors: List<Color>,
    accentColor: Color,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val repoUrl = listOf("https://github", "com/aliberkkoc3-hash/Prism-Translate").joinToString(".")

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = PrismColors.CardSurface,
        dragHandle = { BottomSheetDefaults.DragHandle(color = PrismColors.TextMuted) }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_logo_vector),
                contentDescription = "Prism Crew",
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.5.dp, Brush.linearGradient(seasonColors), RoundedCornerShape(16.dp))
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "PRISM CREW STÜDYO",
                color = PrismColors.TextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp
            )
            Text(
                text = "Prism Translate v1.0 • Android Sürümü",
                color = accentColor,
                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            CreditItemCard(
                icon = Icons.Rounded.Code,
                title = "Geliştirici & Arayüz Tasarımı",
                subtitle = "BFAli • Prism Crew",
                accentColor = accentColor
            )

            Spacer(modifier = Modifier.height(10.dp))

            CreditItemCard(
                icon = Icons.Rounded.SmartToy,
                title = "Nöral Çeviri Motoru",
                subtitle = "Groq LPU • OpenAI GPT-OSS-120B",
                accentColor = seasonColors.last()
            )

            Spacer(modifier = Modifier.height(10.dp))

            CreditItemCard(
                icon = Icons.Rounded.MusicNote,
                title = "Ses & Tipografi",
                subtitle = "Kawai Sprite (FNF) • Pixelify Sans",
                accentColor = PrismColors.Emerald
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(Brush.horizontalGradient(seasonColors))
                    .clickable {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(repoUrl))
                        context.startActivity(intent)
                    }
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Rounded.OpenInNew, null, tint = Color.White, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "GitHub Deposunu Görüntüle",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "⭐ Coded With Love and Respect 💜",
                color = PrismColors.TextMuted,
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(22.dp))
        }
    }
}

@Composable
private fun CreditItemCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    accentColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(PrismColors.CardElevated.copy(alpha = 0.75f))
            .border(1.dp, PrismColors.BorderSubtle, RoundedCornerShape(16.dp))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(accentColor.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = accentColor, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(text = title, color = PrismColors.TextSecondary, fontSize = 11.sp)
            Text(text = subtitle, color = PrismColors.TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
    }
}
