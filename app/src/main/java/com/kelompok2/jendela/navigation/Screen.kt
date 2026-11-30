package com.kelompok2.jendela.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object DelaAiChat : Screen("dela_ai_chat")
}
