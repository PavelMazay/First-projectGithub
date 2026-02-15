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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import android.app.Activity
import com.minigames.R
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
    val activity = LocalContext.current as? Activity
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
            activity = activity,
            onPlayAgain = onPlayAgain,
            onHome = onHome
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
            Text(stringResource(R.string.back), style = MaterialTheme.typography.titleLarge)
        }
        if (task != null) {
            Text(
                text = stringResource(R.string.emoji_task_progress, state.currentIndex + 1, state.tasks.size),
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
                        if (state.currentIndex + 1 >= state.tasks.size) stringResource(R.string.button_result)
                        else stringResource(R.string.button_next)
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
    activity: Activity?,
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
            text = stringResource(R.string.result_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = stringResource(R.string.result_score, score, total),
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(vertical = 24.dp)
        )
        Button(onClick = { loadAndShowInterstitial(activity, onPlayAgain) }, modifier = Modifier.padding(8.dp)) {
            Text(stringResource(R.string.button_play_again))
        }
        Button(onClick = { loadAndShowInterstitial(activity, onHome) }, modifier = Modifier.padding(8.dp)) {
            Text(stringResource(R.string.button_home))
        }
    }
}
