package com.minigames.data.emoji

import com.minigames.domain.model.EmojiTask

object EmojiDataSource {

    private val allTasks = listOf(
        EmojiTask("🍎➕🍎", "два яблока", listOf("два яблока", "яблоки", "яблоко", "фрукты")),
        EmojiTask("🐕➕🐕", "две собаки", listOf("собаки", "две собаки", "пёс", "животные")),
        EmojiTask("☀️➕🌧️", "погода", listOf("погода", "дождь и солнце", "природа", "день")),
        EmojiTask("❤️➕💔", "любовь", listOf("любовь", "сердце", "чувства", "разбитое сердце")),
        EmojiTask("📱➕💻", "гаджеты", listOf("телефон и компьютер", "гаджеты", "техника", "электроника")),
        EmojiTask("🍕➕🍟", "еда", listOf("еда", "фастфуд", "пицца и картошка", "обед")),
        EmojiTask("⚽➕🏀", "спорт", listOf("мячи", "спорт", "игры", "футбол и баскетбол"))
    )

    fun getTasks(count: Int): List<EmojiTask> =
        allTasks.shuffled().take(count).map { task ->
            val options = task.options.shuffled()
            val correctIndex = options.indexOfFirst {
                it.equals(task.correctAnswer, ignoreCase = true)
            }.coerceAtLeast(0)
            task.copy(options = options, correctIndex = correctIndex)
        }
}
