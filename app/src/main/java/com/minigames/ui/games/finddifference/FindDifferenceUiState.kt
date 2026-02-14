package com.minigames.ui.games.finddifference

data class FindDifferenceUiState(
    val phase: Phase = Phase.PLAYING,
    val currentRound: Int = 1,
    val totalRounds: Int = 5,
    val score: Int = 0,
    val items: List<CellItem> = emptyList(),
    val differentIndex: Int = -1,
    val message: String? = null
) {
    enum class Phase {
        PLAYING,
        RESULT
    }
}

data class CellItem(
    val index: Int,
    val isDifferent: Boolean,
    val colorId: Int
)
