package com.prismcrew.translate.backend.core

import android.content.Context
import android.media.MediaPlayer
import androidx.compose.ui.graphics.Color
import com.prismcrew.translate.R
import java.util.Calendar

enum class SeasonType {
    DEFAULT, NEWYEAR, HALLOWEEN, SUMMER
}

data class SeasonConfig(
    val type: SeasonType,
    val badgeText: String,
    val badgeColors: List<Color>,
    val particles: List<String>,
    val glowColor: Color,
    val accentColor: Color
)

object SeasonManager {
    private var mediaPlayer: MediaPlayer? = null
    var isMusicMuted: Boolean = false
        private set

    // Web projesindeki seasonConfigs birebir uyarlaması
    private val configs = mapOf(
        SeasonType.NEWYEAR to SeasonConfig(
            type = SeasonType.NEWYEAR,
            badgeText = "🎄 WEEK 5: NEW YEAR SPECIAL — PRISM CREW ❄️",
            badgeColors = listOf(Color(0xFFD90429), Color(0xFF2B9348)),
            particles = listOf("❄", "❅", "✨"),
            glowColor = Color(0xFF00FFFF),
            accentColor = Color(0xFF00FFFF)
        ),
        SeasonType.HALLOWEEN to SeasonConfig(
            type = SeasonType.HALLOWEEN,
            badgeText = "🎃 WEEK 2: SPOOKY MONTH — PRISM CREW 👻",
            badgeColors = listOf(Color(0xFFFF6D00), Color(0xFF7B2CBF)),
            particles = listOf("🎃", "👻", "🦇"),
            glowColor = Color(0xFFFF6D00),
            accentColor = Color(0xFFFF6D00)
        ),
        SeasonType.SUMMER to SeasonConfig(
            type = SeasonType.SUMMER,
            badgeText = "☀️ SUMMER FUNKIN' — PRISM CREW 🌴",
            badgeColors = listOf(Color(0xFFFF007F), Color(0xFFFFBE0B)),
            particles = listOf("☀️", "🌴", "✨"),
            glowColor = Color(0xFFFFBE0B),
            accentColor = Color(0xFFFFBE0B)
        ),
        SeasonType.DEFAULT to SeasonConfig(
            type = SeasonType.DEFAULT,
            badgeText = "",
            badgeColors = listOf(Color(0xFF00E5FF), Color(0xFF7C4DFF)),
            particles = emptyList(),
            glowColor = Color(0xFF7C4DFF),
            accentColor = Color(0xFF00E5FF)
        )
    )

    // Tarihe veya zorunlu seçime (forcedTheme) göre aktif sezonu belirler
    fun getActiveSeason(forcedTheme: SeasonType? = null): SeasonConfig {
        if (forcedTheme != null) {
            return configs[forcedTheme] ?: configs[SeasonType.DEFAULT]!!
        }

        val cal = Calendar.getInstance()
        val month = cal.get(Calendar.MONTH) // 0 = Ocak, 5 = Haziran, 9 = Ekim, 11 = Aralık
        val day = cal.get(Calendar.DAY_OF_MONTH)

        val activeType = when {
            (month == Calendar.DECEMBER && day >= 30) || (month == Calendar.JANUARY && day <= 5) -> SeasonType.NEWYEAR
            (month == Calendar.OCTOBER && day >= 25) || (month == Calendar.NOVEMBER && day <= 2) -> SeasonType.HALLOWEEN
            (month == Calendar.JUNE && day >= 15) || month == Calendar.JULY || month == Calendar.AUGUST -> SeasonType.SUMMER
            else -> SeasonType.DEFAULT
        }

        return configs[activeType]!!
    }

    // Arka Plan Müziği (freaky_menu.ogg) Başlatma
    fun startBackgroundMusic(context: Context) {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(context.applicationContext, R.raw.freaky_menu)?.apply {
                isLooping = true
                setVolume(0.35f, 0.35f)
            }
        }
        if (!isMusicMuted && mediaPlayer?.isPlaying == false) {
            mediaPlayer?.start()
        }
    }

    fun pauseMusic() {
        if (mediaPlayer?.isPlaying == true) {
            mediaPlayer?.pause()
        }
    }

    fun toggleMute(): Boolean {
        isMusicMuted = !isMusicMuted
        if (isMusicMuted) {
            mediaPlayer?.pause()
        } else {
            mediaPlayer?.start()
        }
        return isMusicMuted
    }

    fun release() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
