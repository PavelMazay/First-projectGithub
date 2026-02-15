package com.minigames.ui.home

import com.minigames.R

data class GameItem(
    val id: String,
    val titleResId: Int,
    val descriptionResId: Int,
    val route: String
)

data class HomeUiState(
    val games: List<GameItem> = listOf(
        GameItem(
            id = "find_difference",
            titleResId = R.string.game_find_difference_title,
            descriptionResId = R.string.game_find_difference_description,
            route = "find_difference"
        ),
        GameItem(
            id = "quiz",
            titleResId = R.string.game_quiz_title,
            descriptionResId = R.string.game_quiz_description,
            route = "quiz"
        ),
        GameItem(
            id = "emoji",
            titleResId = R.string.game_emoji_title,
            descriptionResId = R.string.game_emoji_description,
            route = "emoji_guess"
        )
    )
)
