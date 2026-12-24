package com.prismcrew.translate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.prismcrew.translate.backend.core.AppNavigator
import com.prismcrew.translate.backend.core.CrashHandler
import com.prismcrew.translate.backend.core.SeasonManager
import com.prismcrew.translate.ui.theme.PrismTranslateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        CrashHandler.install(this)
        SeasonManager.startBackgroundMusic(this)

        setContent {
            PrismTranslateTheme {
                AppNavigator()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        SeasonManager.startBackgroundMusic(this)
    }

    override fun onPause() {
        super.onPause()
        SeasonManager.pauseMusic()
    }

    override fun onDestroy() {
        super.onDestroy()
        if (isFinishing) {
            SeasonManager.release()
        }
    }
}
