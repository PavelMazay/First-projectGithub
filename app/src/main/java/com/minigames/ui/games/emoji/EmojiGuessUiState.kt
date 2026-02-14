package com.minigames.ui.games.emoji

import com.minigames.domain.model.EmojiTask

data class EmojiGuessUiState(
    val phase: EmojiPhase = EmojiPhase.PLAYING,
    val tasks: List<EmojiTask> = emptyList(),
    val currentIndex: Int = 0,
    val score: Int = 0,
    val selectedIndex: Int? = null
) {
    enum class EmojiPhase {
        PLAYING,
        RESULT
    }

    val currentTask: EmojiTask?
        get() = tasks.getOrNull(currentIndex)
}
