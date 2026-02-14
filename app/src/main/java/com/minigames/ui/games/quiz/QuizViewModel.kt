package com.minigames.ui.games.quiz

import androidx.lifecycle.ViewModel
import com.minigames.data.quiz.QuizDataSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

private const val QUESTIONS_COUNT = 5

class QuizViewModel : ViewModel() {

    private val _state = MutableStateFlow(QuizUiState())
    val state: StateFlow<QuizUiState> = _state.asStateFlow()

    init {
        startQuiz()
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
        startQuiz()
    }

    private fun startQuiz() {
        val questions = QuizDataSource.getQuestions(QUESTIONS_COUNT)
        _state.value = QuizUiState(
            phase = QuizUiState.QuizPhase.PLAYING,
            questions = questions,
            currentIndex = 0,
            score = 0,
            selectedIndex = null,
            showResult = false,
            answerHistory = emptyList()
        )
    }
}
