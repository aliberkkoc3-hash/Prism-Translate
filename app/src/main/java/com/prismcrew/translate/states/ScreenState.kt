package com.prismcrew.translate.states

sealed class ScreenState {
    object Loading : ScreenState()
    object Translate : ScreenState()
}
