package com.prismcrew.translate.backend.core

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.runtime.*
import com.prismcrew.translate.states.ScreenState
import com.prismcrew.translate.ui.LoadingScreen
import com.prismcrew.translate.ui.TranslateScreen

@Composable
fun AppNavigator() {
    var currentScreen by remember { mutableStateOf<ScreenState>(ScreenState.Loading) }
    var measuredPing by remember { mutableStateOf("") }

    Crossfade(
        targetState = currentScreen,
        animationSpec = tween(500),
        label = "app_navigator_transition"
    ) { screen ->
        when (screen) {
            is ScreenState.Loading -> {
                LoadingScreen(
                    onLoadingFinished = { ping ->
                        measuredPing = ping
                        currentScreen = ScreenState.Translate
                    }
                )
            }
            is ScreenState.Translate -> {
                TranslateScreen(initialPing = measuredPing)
            }
        }
    }
}
