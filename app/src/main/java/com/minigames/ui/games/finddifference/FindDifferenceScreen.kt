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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import android.app.Activity
import com.minigames.R
import com.minigames.ads.loadAndShowInterstitial

@Composable
fun FindDifferenceScreen(
    state: FindDifferenceUiState,
    onCellClicked: (Int) -> Unit,
    onPlayAgain: () -> Unit,
    onHome: () -> Unit,
    onBack: () -> Unit
) {
    val activity = LocalContext.current
    when (state.phase) {
        FindDifferenceUiState.Phase.PLAYING -> FindDifferencePlayContent(
            state = state,
            onCellClicked = onCellClicked,
            onBack = onBack
        )
        FindDifferenceUiState.Phase.RESULT -> FindDifferenceResultContent(
            score = state.score,
            totalRounds = state.totalRounds,
            activity = activity as Activity?,
            onPlayAgain = onPlayAgain,
            onHome = onHome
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
                Text(stringResource(R.string.back), style = MaterialTheme.typography.titleLarge)
            }
            Text(
                text = stringResource(R.string.find_difference_round, state.currentRound, state.totalRounds),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Box(modifier = Modifier.size(48.dp))
        }
        if (state.showWrongMessage) {
            Text(
                text = stringResource(R.string.find_difference_wrong),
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
            text = stringResource(R.string.result_score, score, totalRounds),
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(vertical = 24.dp)
        )
        Button(
            onClick = { loadAndShowInterstitial(activity, onPlayAgain) },
            modifier = Modifier.padding(8.dp)
        ) {
            Text(stringResource(R.string.button_play_again_find_difference))
        }
        Button(
            onClick = { loadAndShowInterstitial(activity, onHome) },
            modifier = Modifier.padding(8.dp)
        ) {
            Text(stringResource(R.string.button_home))
        }
    }
}
