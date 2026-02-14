package com.minigames.ui.games.emoji

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.minigames.ads.loadAndShowInterstitial

@Composable
fun EmojiGuessScreen(
    state: EmojiGuessUiState,
    onAnswerSelected: (Int) -> Unit,
    onNext: () -> Unit,
    onPlayAgain: () -> Unit,
    onHome: () -> Unit,
    onBack: () -> Unit
) {
    when (state.phase) {
        EmojiGuessUiState.EmojiPhase.PLAYING -> EmojiPlayContent(
            state = state,
            onAnswerSelected = onAnswerSelected,
            onNext = onNext,
            onBack = onBack
        )
        EmojiGuessUiState.EmojiPhase.RESULT -> EmojiResultContent(
            score = state.score,
            total = state.tasks.size,
            onPlayAgain = { loadAndShowInterstitial(onPlayAgain) },
            onHome = { loadAndShowInterstitial(onHome) }
        )
    }
}

@Composable
private fun EmojiPlayContent(
    state: EmojiGuessUiState,
    onAnswerSelected: (Int) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val task = state.currentTask

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        IconButton(onClick = onBack) {
            Text("←", style = MaterialTheme.typography.titleLarge)
        }
        if (task != null) {
            Text(
                text = "Задание ${state.currentIndex + 1} из ${state.tasks.size}",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Text(
                text = task.emoji,
                style = MaterialTheme.typography.displayLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                textAlign = TextAlign.Center
            )
            task.options.forEachIndexed { index, option ->
                OutlinedButton(
                    onClick = {
                        if (state.selectedIndex == null) onAnswerSelected(index)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    enabled = state.selectedIndex == null
                ) {
                    Text(text = option)
                }
            }
            if (state.selectedIndex != null) {
                Button(
                    onClick = onNext,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp)
                ) {
                    Text(
                        if (state.currentIndex + 1 >= state.tasks.size) "Результат"
                        else "Далее"
                    )
                }
            }
        }
    }
}

@Composable
private fun EmojiResultContent(
    score: Int,
    total: Int,
    onPlayAgain: () -> Unit,
    onHome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Результат",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "$score / $total",
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(vertical = 24.dp)
        )
        Button(onClick = onPlayAgain, modifier = Modifier.padding(8.dp)) {
            Text("Ещё раз")
        }
        Button(onClick = onHome, modifier = Modifier.padding(8.dp)) {
            Text("На главную")
        }
    }
}
