package com.prismcrew.translate.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun PrismTranslateTheme(content: @Composable () -> Unit) {
    val context = LocalContext.current

    // assets/fonts/Pixelify.ttf dosyasından global font ailesi oluşturma
    val pixelifyFamily = remember {
        FontFamily(
            Font(assetManager = context.assets, path = "fonts/Pixelify.ttf", weight = FontWeight.Normal),
            Font(assetManager = context.assets, path = "fonts/Pixelify.ttf", weight = FontWeight.Medium),
            Font(assetManager = context.assets, path = "fonts/Pixelify.ttf", weight = FontWeight.SemiBold),
            Font(assetManager = context.assets, path = "fonts/Pixelify.ttf", weight = FontWeight.Bold),
            Font(assetManager = context.assets, path = "fonts/Pixelify.ttf", weight = FontWeight.ExtraBold)
        )
    }

    val pixelTypography = remember(pixelifyFamily) {
        Typography(
            displayLarge = TextStyle(fontFamily = pixelifyFamily, fontSize = 32.sp),
            displayMedium = TextStyle(fontFamily = pixelifyFamily, fontSize = 28.sp),
            displaySmall = TextStyle(fontFamily = pixelifyFamily, fontSize = 24.sp),
            headlineLarge = TextStyle(fontFamily = pixelifyFamily, fontSize = 22.sp),
            headlineMedium = TextStyle(fontFamily = pixelifyFamily, fontSize = 20.sp),
            headlineSmall = TextStyle(fontFamily = pixelifyFamily, fontSize = 18.sp),
            titleLarge = TextStyle(fontFamily = pixelifyFamily, fontSize = 18.sp),
            titleMedium = TextStyle(fontFamily = pixelifyFamily, fontSize = 16.sp),
            titleSmall = TextStyle(fontFamily = pixelifyFamily, fontSize = 14.sp),
            bodyLarge = TextStyle(fontFamily = pixelifyFamily, fontSize = 16.sp),
            bodyMedium = TextStyle(fontFamily = pixelifyFamily, fontSize = 14.sp),
            bodySmall = TextStyle(fontFamily = pixelifyFamily, fontSize = 12.sp),
            labelLarge = TextStyle(fontFamily = pixelifyFamily, fontSize = 14.sp),
            labelMedium = TextStyle(fontFamily = pixelifyFamily, fontSize = 12.sp),
            labelSmall = TextStyle(fontFamily = pixelifyFamily, fontSize = 10.sp)
        )
    }

    MaterialTheme(
        colorScheme = darkColorScheme(),
        typography = pixelTypography,
        content = content
    )
}
