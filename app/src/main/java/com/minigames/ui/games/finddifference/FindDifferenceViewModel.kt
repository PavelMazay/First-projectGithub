package com.minigames.ui.games.finddifference

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

private const val TOTAL_ROUNDS = 5
private val CELL_COLORS = listOf(
    0xFF6650a4.toInt(),
    0xFF625b71.toInt(),
    0xFF7D5260.toInt(),
    0xFF006C4C.toInt(),
    0xFFB3261E.toInt()
)

class FindDifferenceViewModel : ViewModel() {

    private val _state = MutableStateFlow(FindDifferenceUiState())
    val state: StateFlow<FindDifferenceUiState> = _state.asStateFlow()

    init {
        startNewRound()
    }

    fun onCellClicked(index: Int) {
        val current = _state.value
        if (current.phase != FindDifferenceUiState.Phase.PLAYING) return
        if (index == current.differentIndex) {
            _state.update {
                it.copy(
                    score = it.score + 1,
                    showWrongMessage = false
                )
            }
            if (_state.value.currentRound >= TOTAL_ROUNDS) {
                showResult()
            } else {
                nextRound()
            }
        } else {
            _state.update { it.copy(showWrongMessage = true) }
        }
    }

    fun playAgain() {
        _state.value = FindDifferenceUiState()
        startNewRound()
    }

    private fun startNewRound() {
        val size = 6
        val differentIndex = Random.nextInt(size)
        val baseColor = CELL_COLORS.random()
        val differentColor = CELL_COLORS.filter { it != baseColor }.random()
        val items = (0 until size).map { i ->
            CellItem(
                index = i,
                isDifferent = i == differentIndex,
                colorId = if (i == differentIndex) differentColor else baseColor
            )
        }
        _state.update {
            it.copy(
                phase = FindDifferenceUiState.Phase.PLAYING,
                items = items,
                differentIndex = differentIndex,
                showWrongMessage = false
            )
        }
    }

    private fun nextRound() {
        _state.update { it.copy(currentRound = it.currentRound + 1) }
        startNewRound()
    }

    private fun showResult() {
        _state.update {
            it.copy(
                phase = FindDifferenceUiState.Phase.RESULT,
                items = emptyList(),
                showWrongMessage = false
            )
        }
    }
}
