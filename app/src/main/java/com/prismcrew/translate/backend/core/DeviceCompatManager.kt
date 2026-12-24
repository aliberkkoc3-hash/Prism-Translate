package com.prismcrew.translate.backend.core

import android.os.Build

object DeviceCompatManager {
    val sdkVersion: Int = Build.VERSION.SDK_INT
    val androidRelease: String = Build.VERSION.RELEASE

    // Android 8.0 (API 26) ve üzeri -> Adaptif ikon ve modern bildirim kanalları
    val supportsAdaptiveIcons: Boolean = sdkVersion >= Build.VERSION_CODES.O

    // Android 10 (API 29) ve üzeri -> Tam hareketli gezinme (Gesture Navigation)
    val supportsGestureNav: Boolean = sdkVersion >= Build.VERSION_CODES.Q

    // Android 12 (API 31) ve üzeri -> Gelişmiş RenderEffect ve modern sistem geçişleri
    val supportsHighEndEffects: Boolean = sdkVersion >= Build.VERSION_CODES.S

    // Android 13 (API 33) ve üzeri -> Sistem otomatik "Kopyalandı" penceresi gösterir
    val hasSystemClipboardPopup: Boolean = sdkVersion >= Build.VERSION_CODES.TIRAMISU

    fun getDeviceProfileSummary(): String {
        val tier = when {
            sdkVersion >= Build.VERSION_CODES.TIRAMISU -> "MODERN CORE"
            sdkVersion >= Build.VERSION_CODES.Q -> "STANDARD CORE"
            else -> "LEGACY LITE"
        }
        return "Android $androidRelease (API $sdkVersion) • $tier"
    }
}
