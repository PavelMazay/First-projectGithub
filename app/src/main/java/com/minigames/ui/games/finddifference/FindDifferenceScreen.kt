package com.minigames.ui.games.finddifference

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.minigames.ads.loadAndShowInterstitial

@Composable
fun FindDifferenceScreen(
    state: FindDifferenceUiState,
    onCellClicked: (Int) -> Unit,
    onPlayAgain: () -> Unit,
    onHome: () -> Unit,
    onBack: () -> Unit
) {
    when (state.phase) {
        FindDifferenceUiState.Phase.PLAYING -> FindDifferencePlayContent(
            state = state,
            onCellClicked = onCellClicked,
            onBack = onBack
        )
        FindDifferenceUiState.Phase.RESULT -> FindDifferenceResultContent(
            score = state.score,
            totalRounds = state.totalRounds,
            onPlayAgain = { loadAndShowInterstitial(onPlayAgain) },
            onHome = { loadAndShowInterstitial(onHome) }
        )
    }
}

@Composable
private fun FindDifferencePlayContent(
    state: FindDifferenceUiState,
    onCellClicked: (Int) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Text("←", style = MaterialTheme.typography.titleLarge)
            }
            Text(
                text = "Раунд ${state.currentRound}/${state.totalRounds}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Box(modifier = Modifier.size(48.dp))
        }
        state.message?.let { msg ->
            Text(
                text = msg,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
        if (state.items.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                state.items.chunked(3).forEach { rowItems ->
                    Row(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowItems.forEach { item ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(item.colorId.toLong() and 0xFFFFFFFFL))
                                    .pointerInput(item.index) {
                                        detectTapGestures(onTap = { onCellClicked(item.index) })
                                    }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FindDifferenceResultContent(
    score: Int,
    totalRounds: Int,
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
            text = "$score / $totalRounds",
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(vertical = 24.dp)
        )
        Button(
            onClick = { loadAndShowInterstitial(onPlayAgain) },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Играть снова")
        }
        Button(
            onClick = { loadAndShowInterstitial(onHome) },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("На главную")
        }
    }
}
