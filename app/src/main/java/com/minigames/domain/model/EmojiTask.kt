package com.minigames.domain.model

data class EmojiTask(
    val emoji: String,
    val correctAnswer: String,
    val options: List<String>,
    val correctIndex: Int = 0
)
