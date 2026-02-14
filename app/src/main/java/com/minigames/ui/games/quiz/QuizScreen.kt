package com.minigames.ui.games.quiz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.minigames.ads.loadAndShowInterstitial

@Composable
fun QuizScreen(
    state: QuizUiState,
    onAnswerSelected: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onPlayAgain: () -> Unit,
    onHome: () -> Unit,
    onBack: () -> Unit
) {
    when (state.phase) {
        QuizUiState.QuizPhase.PLAYING -> QuizPlayContent(
            state = state,
            onAnswerSelected = onAnswerSelected,
            onNextQuestion = onNextQuestion,
            onBack = onBack
        )
        QuizUiState.QuizPhase.RESULT -> QuizResultContent(
            score = state.score,
            total = state.questions.size,
            wrongAnswers = state.wrongAnswers,
            onPlayAgain = { loadAndShowInterstitial(onPlayAgain) },
            onHome = { loadAndShowInterstitial(onHome) }
        )
    }
}

@Composable
private fun QuizPlayContent(
    state: QuizUiState,
    onAnswerSelected: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onBack: () -> Unit
) {
    val question = state.currentQuestion

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        IconButton(onClick = onBack) {
            Text("←", style = MaterialTheme.typography.titleLarge)
        }
        if (question != null) {
            Text(
                text = "Вопрос ${state.currentIndex + 1} из ${state.questions.size}",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Text(
                text = question.question,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 24.dp)
            )
            question.options.forEachIndexed { index, option ->
                val isCorrect = index == question.correctIndex
                val isSelected = state.selectedIndex == index
                val showCorrect = state.showResult && isCorrect
                val showWrong = state.showResult && isSelected && !isCorrect
                OutlinedButton(
                    onClick = {
                        if (state.selectedIndex == null) onAnswerSelected(index)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    enabled = state.selectedIndex == null
                ) {
                    Text(
                        text = option,
                        color = when {
                            showCorrect -> MaterialTheme.colorScheme.primary
                            showWrong -> MaterialTheme.colorScheme.error
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
            }
            if (state.showResult) {
                Button(
                    onClick = onNextQuestion,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp)
                ) {
                    Text(
                        if (state.currentIndex + 1 >= state.questions.size) "Результат"
                        else "Далее"
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizResultContent(
    score: Int,
    total: Int,
    wrongAnswers: List<QuizAnswerRecord>,
    onPlayAgain: () -> Unit,
    onHome: () -> Unit
) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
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
        if (wrongAnswers.isNotEmpty()) {
            Text(
                text = "Ошибки:",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 8.dp)
            )
            wrongAnswers.forEach { record ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = record.questionText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Правильный ответ: ${record.correctAnswerText}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                        Text(
                            text = "Вы выбрали: ${record.selectedAnswerText}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }
        }
        Column(
            modifier = Modifier.padding(top = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = onPlayAgain) {
                Text("Ещё раз")
            }
            Button(onClick = onHome) {
                Text("На главную")
            }
        }
    }
}
