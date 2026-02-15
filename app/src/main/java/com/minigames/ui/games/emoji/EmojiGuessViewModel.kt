package com.minigames.ui.games.emoji

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.minigames.data.emoji.EmojiDataSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

private const val TASKS_COUNT = 5

class EmojiGuessViewModel(application: Application) : AndroidViewModel(application) {

    private val _state = MutableStateFlow(EmojiGuessUiState())
    val state: StateFlow<EmojiGuessUiState> = _state.asStateFlow()

    init {
        startGame()
    }

    fun onAnswerSelected(index: Int) {
        val current = _state.value
        val task = current.currentTask ?: return
        val options = task.options
        if (index < 0 || index >= options.size) return
        val isCorrect = index == task.correctIndex
        _state.update {
            it.copy(
                selectedIndex = index,
                score = it.score + if (isCorrect) 1 else 0
            )
        }
    }

    fun onNext() {
        val current = _state.value
        if (current.currentIndex + 1 >= current.tasks.size) {
            _state.update { it.copy(phase = EmojiGuessUiState.EmojiPhase.RESULT) }
        } else {
            _state.update {
                it.copy(
                    currentIndex = it.currentIndex + 1,
                    selectedIndex = null
                )
            }
        }
    }

    fun playAgain() {
        startGame()
    }

    private fun startGame() {
        val tasks = EmojiDataSource.getTasks(getApplication(), TASKS_COUNT)
        _state.value = EmojiGuessUiState(
            phase = EmojiGuessUiState.EmojiPhase.PLAYING,
            tasks = tasks,
            currentIndex = 0,
            score = 0,
            selectedIndex = null
        )
    }
}
