package com.minigames.data.quiz

import android.content.Context
import androidx.core.os.ConfigurationCompat
import com.minigames.R
import com.minigames.domain.model.QuizCategory
import com.minigames.domain.model.QuizQuestion
import java.util.Locale

object QuizDataSource {

    private const val ASSET_QUIZ_DIR = "quiz"
    private val FALLBACK_LOCALES = listOf("en", "ru")

    private fun parseQuestion(raw: String, separator: String): QuizQuestion? {
        val parts = raw.split(separator)
        if (parts.size != 6) return null
        val correctIndex = parts[5].toIntOrNull()?.coerceIn(0, 3) ?: return null
        return QuizQuestion(
            question = parts[0].trim(),
            options = listOf(parts[1], parts[2], parts[3], parts[4]).map { it.trim() },
            correctIndex = correctIndex
        )
    }

    private fun loadFromAssets(context: Context, category: QuizCategory): List<QuizQuestion>? {
        val fileName = "${getLanguage(context)}_${if (category == QuizCategory.SCHOOL) "school" else "games"}.txt"
        val localesToTry = listOf(getLanguage(context)) + FALLBACK_LOCALES
        for (lang in localesToTry.distinct()) {
            val name = "${lang}_${if (category == QuizCategory.SCHOOL) "school" else "games"}.txt"
            try {
                context.assets.open("$ASSET_QUIZ_DIR/$name").use { input ->
                    val lines = input.bufferedReader().readLines().map { it.trim() }.filter { it.isNotEmpty() }
                    val questions = lines.mapNotNull { parseQuestion(it, "\t") }
                    if (questions.isNotEmpty()) return questions
                }
            } catch (_: Exception) { /* try next locale */ }
        }
        return null
    }

    private fun getLanguage(context: Context): String =
        ConfigurationCompat.getLocales(context.resources.configuration)[0]?.language ?: "ru"

    fun getQuestions(context: Context, category: QuizCategory, count: Int): List<QuizQuestion> {
        loadFromAssets(context, category)?.let { list ->
            return list.shuffled().take(count)
        }
        val arrayId = when (category) {
            QuizCategory.SCHOOL -> R.array.quiz_school
            QuizCategory.GAMES -> R.array.quiz_games
        }
        val rawList = context.resources.getStringArray(arrayId).toList()
        return rawList.mapNotNull { parseQuestion(it, "\\t") }.shuffled().take(count)
    }
}
