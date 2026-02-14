package com.minigames

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.minigames.ui.theme.MiniGamesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        enableNonComposedClickableOptOut()
        setContent {
            MiniGamesTheme {
                MiniGamesApp()
            }
        }
    }

    /**
     * Обход краша "clickable only supports IndicationNodeFactory" в новых версиях Compose.
     * Включает флаг isNonComposedClickableEnabled до удаления в будущих релизах.
     */
    private fun enableNonComposedClickableOptOut() {
        try {
            val flagsClass = Class.forName("androidx.compose.foundation.ComposeFoundationFlags")
            val field = flagsClass.getDeclaredField("isNonComposedClickableEnabled")
            field.isAccessible = true
            field.setBoolean(null, true)
        } catch (_: Throwable) {
            // Флаг может отсутствовать в данной версии foundation — игнорируем
        }
    }
}
