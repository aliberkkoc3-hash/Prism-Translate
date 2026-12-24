package com.prismcrew.translate.ui

import android.content.Intent
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prismcrew.translate.backend.TranslateBackend
import com.prismcrew.translate.backend.core.SeasonManager
import com.prismcrew.translate.backend.core.SeasonType
import com.prismcrew.translate.ui.translate.components.*
import kotlinx.coroutines.launch
import java.util.Locale

@Composable
fun TranslateScreen(initialPing: String = "") {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val coroutineScope = rememberCoroutineScope()

    var sourceLang by remember { mutableStateOf(TranslateBackend.supportedLanguages[1]) }
    var targetLang by remember { mutableStateOf(TranslateBackend.supportedLanguages[0]) }
    var inputText by remember { mutableStateOf("") }
    var translatedText by remember { mutableStateOf("") }
    var execTime by remember { mutableStateOf("") }
    var pingMs by remember { mutableStateOf(initialPing) }
    var isLoading by remember { mutableStateOf(false) }
    var showCredits by remember { mutableStateOf(false) }

    var forcedSeason by remember { mutableStateOf<SeasonType?>(null) }
    val activeSeason = remember(forcedSeason) { SeasonManager.getActiveSeason(forcedSeason) }

    LaunchedEffect(Unit) {
        if (pingMs.isEmpty()) {
            TranslateBackend.pingServer().onSuccess { ms ->
                pingMs = "${ms}ms"
            }
        }
    }

    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    DisposableEffect(context) {
        val engine = TextToSpeech(context) { _ -> }
        tts = engine
        onDispose {
            engine.stop()
            engine.shutdown()
        }
    }

    fun performTranslation() {
        val clean = inputText.trim()
        if (clean.isEmpty()) {
            translatedText = ""
            execTime = ""
            return
        }
        if (sourceLang.code == targetLang.code) {
            translatedText = clean
            return
        }
        coroutineScope.launch {
            isLoading = true
            val result = TranslateBackend.translateText(
                text = clean,
                sourceLang = sourceLang.code,
                targetLang = targetLang.code
            )
            result.onSuccess { res ->
                translatedText = res.translation
                execTime = "${res.elapsedSeconds}s"
            }
            result.onFailure {
                Toast.makeText(context, "Bağlantı hatası oluştu", Toast.LENGTH_SHORT).show()
            }
            isLoading = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PrismColors.DeepBg)
    ) {
        PrismAmbientBackground(
            glowColor = activeSeason.glowColor,
            secondaryGlow = activeSeason.badgeColors.first()
        )
        SeasonFloatingParticles(season = activeSeason)
                Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 18.dp, vertical = 12.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            PrismHeaderHud(
                isTranslating = isLoading,
                execTime = execTime,
                pingMs = pingMs
            )

            SeasonBannerAndControls(
                season = activeSeason,
                onCycleSeason = {
                    forcedSeason = when (activeSeason.type) {
                        SeasonType.DEFAULT -> SeasonType.NEWYEAR
                        SeasonType.NEWYEAR -> SeasonType.HALLOWEEN
                        SeasonType.HALLOWEEN -> SeasonType.SUMMER
                        SeasonType.SUMMER -> SeasonType.DEFAULT
                    }
                }
            )

            LanguageSelectorBar(
                sourceLang = sourceLang,
                targetLang = targetLang,
                languages = TranslateBackend.supportedLanguages,
                seasonColors = activeSeason.badgeColors,
                accentColor = activeSeason.accentColor,
                onSourceSelect = { sourceLang = it },
                onTargetSelect = {
                    targetLang = it
                    if (inputText.isNotBlank()) performTranslation()
                },
                onSwap = {
                    val temp = sourceLang
                    sourceLang = targetLang
                    targetLang = temp
                    if (translatedText.isNotBlank()) {
                        inputText = translatedText.take(2000)
                        performTranslation()
                    }
                }
            )

            SourceInputCard(
                sourceLang = sourceLang,
                inputText = inputText,
                isLoading = isLoading,
                seasonColors = activeSeason.badgeColors,
                accentColor = activeSeason.accentColor,
                onInputChange = { inputText = it },
                onPasteClick = {
                    clipboardManager.getText()?.text?.let {
                        inputText = it.take(2000)
                        performTranslation()
                    }
                },
                onClearClick = {
                    inputText = ""
                    translatedText = ""
                    execTime = ""
                },
                onTranslateClick = { performTranslation() }
            )

            TargetOutputCard(
                targetLang = targetLang,
                translatedText = translatedText,
                isLoading = isLoading,
                seasonColors = activeSeason.badgeColors,
                accentColor = activeSeason.accentColor,
                onSpeakClick = {
                    if (translatedText.isNotBlank()) {
                        tts?.language = Locale.forLanguageTag(targetLang.code)
                        tts?.speak(translatedText, TextToSpeech.QUEUE_FLUSH, null, null)
                    }
                },
                onCopyClick = {
                    if (translatedText.isNotBlank()) {
                        clipboardManager.setText(AnnotatedString(translatedText))
                        Toast.makeText(context, "✓ Panoya kopyalandı", Toast.LENGTH_SHORT).show()
                    }
                },
                onShareClick = {
                    if (translatedText.isNotBlank()) {
                        val sendIntent = Intent().apply {
                            action = Intent.ACTION_SEND
                            putExtra(Intent.EXTRA_TEXT, translatedText)
                            type = "text/plain"
                        }
                        context.startActivity(Intent.createChooser(sendIntent, "Çeviriyi Paylaş"))
                    }
                }
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "⭐ Coded With Love and Respect 💜",
                color = PrismColors.TextMuted,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.2.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { showCredits = true }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }

        if (showCredits) {
            CreditsBottomSheet(
                seasonColors = activeSeason.badgeColors,
                accentColor = activeSeason.accentColor,
                onDismiss = { showCredits = false }
            )
        }
    }
}
