package com.minigames.ui.games.quiz

import com.minigames.domain.model.QuizCategory
import com.minigames.domain.model.QuizQuestion

/**
 * Запись ответа пользователя на один вопрос викторины (для вывода в результате).
 */
data class QuizAnswerRecord(
    val questionText: String,
    val options: List<String>,
    val correctIndex: Int,
    val selectedIndex: Int
) {
    val correctAnswerText: String get() = options.getOrNull(correctIndex).orEmpty()
    val selectedAnswerText: String get() = options.getOrNull(selectedIndex).orEmpty()
    val isCorrect: Boolean get() = selectedIndex == correctIndex
}

data class QuizUiState(
    val phase: QuizPhase = QuizPhase.CATEGORY_SELECTION,
    val selectedCategory: QuizCategory? = null,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val score: Int = 0,
    val selectedIndex: Int? = null,
    val showResult: Boolean = false,
    val answerHistory: List<QuizAnswerRecord> = emptyList()
) {
    enum class QuizPhase {
        CATEGORY_SELECTION,
        PLAYING,
        RESULT
    }

    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)

    val wrongAnswers: List<QuizAnswerRecord>
        get() = answerHistory.filter { !it.isCorrect }
}
