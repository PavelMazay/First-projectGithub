package com.minigames.ui.home

data class GameItem(
    val id: String,
    val title: String,
    val description: String,
    val route: String
)

data class HomeUiState(
    val games: List<GameItem> = listOf(
        GameItem(
            id = "find_difference",
            title = "Найди отличия",
            description = "Найди отличающийся элемент среди одинаковых",
            route = "find_difference"
        ),
        GameItem(
            id = "quiz",
            title = "Викторина",
            description = "Ответь на 5 вопросов",
            route = "quiz"
        ),
        GameItem(
            id = "emoji",
            title = "Угадай по эмодзи",
            description = "Угадай слово по комбинации эмодзи",
            route = "emoji_guess"
        )
    )
)
