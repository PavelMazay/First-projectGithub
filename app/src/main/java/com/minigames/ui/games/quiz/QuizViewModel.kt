package com.minigames.ui.games.quiz

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.minigames.data.quiz.QuizDataSource
import com.minigames.domain.model.QuizCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

private const val QUESTIONS_COUNT = 15

class QuizViewModel(application: Application) : AndroidViewModel(application) {

    private val _state = MutableStateFlow(QuizUiState(phase = QuizUiState.QuizPhase.CATEGORY_SELECTION))
    val state: StateFlow<QuizUiState> = _state.asStateFlow()

    fun onCategorySelected(category: QuizCategory) {
        startQuiz(category)
    }

    fun onAnswerSelected(index: Int) {
        val current = _state.value
        if (current.selectedIndex != null) return
        val question = current.currentQuestion ?: return
        val isCorrect = index == question.correctIndex
        val record = QuizAnswerRecord(
            questionText = question.question,
            options = question.options,
            correctIndex = question.correctIndex,
            selectedIndex = index
        )
        _state.update {
            it.copy(
                selectedIndex = index,
                showResult = true,
                score = it.score + if (isCorrect) 1 else 0,
                answerHistory = it.answerHistory + record
            )
        }
    }

    fun onNextQuestion() {
        val current = _state.value
        if (current.currentIndex + 1 >= current.questions.size) {
            _state.update {
                it.copy(phase = QuizUiState.QuizPhase.RESULT)
            }
        } else {
            _state.update {
                it.copy(
                    currentIndex = it.currentIndex + 1,
                    selectedIndex = null,
                    showResult = false
                )
            }
        }
    }

    fun playAgain() {
        _state.value = QuizUiState(phase = QuizUiState.QuizPhase.CATEGORY_SELECTION)
    }

    private fun startQuiz(category: QuizCategory) {
        val questions = QuizDataSource.getQuestions(getApplication(), category, QUESTIONS_COUNT)
        _state.value = QuizUiState(
            phase = QuizUiState.QuizPhase.PLAYING,
            selectedCategory = category,
            questions = questions,
            currentIndex = 0,
            score = 0,
            selectedIndex = null,
            showResult = false,
            answerHistory = emptyList()
        )
    }
}
