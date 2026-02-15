package com.minigames.ui.games.quiz

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.minigames.R
import com.minigames.ads.loadAndShowInterstitial
import com.minigames.domain.model.QuizCategory

@Composable
fun QuizScreen(
    state: QuizUiState,
    onCategorySelected: (QuizCategory) -> Unit,
    onAnswerSelected: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onPlayAgain: () -> Unit,
    onHome: () -> Unit,
    onBack: () -> Unit
) {
    when (state.phase) {
        QuizUiState.QuizPhase.CATEGORY_SELECTION -> QuizCategoryContent(
            onCategorySelected = onCategorySelected,
            onBack = onBack
        )
        QuizUiState.QuizPhase.PLAYING -> QuizPlayContent(
            state = state,
            onAnswerSelected = onAnswerSelected,
            onNextQuestion = onNextQuestion,
            onBack = onBack
        )
        QuizUiState.QuizPhase.RESULT -> {
            val activity = (LocalContext.current as? android.app.Activity)
            QuizResultContent(
                categoryTitle = state.selectedCategory?.let { cat ->
                    stringResource(
                        when (cat) {
                            QuizCategory.SCHOOL -> R.string.quiz_category_school
                            QuizCategory.GAMES -> R.string.quiz_category_games
                        }
                    )
                },
                score = state.score,
                total = state.questions.size,
                wrongAnswers = state.wrongAnswers,
                activity = activity,
                onPlayAgain = onPlayAgain,
                onHome = onHome
            )
        }
    }
}

@Composable
private fun QuizCategoryContent(
    onCategorySelected: (QuizCategory) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        IconButton(onClick = onBack) {
            Text(stringResource(R.string.back), style = MaterialTheme.typography.titleLarge)
        }
        Text(
            text = stringResource(R.string.quiz_choose_category),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(vertical = 24.dp)
        )
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            QuizCategory.entries.forEach { category ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .pointerInput(category) {
                            detectTapGestures(onTap = { onCategorySelected(category) })
                        }
                ) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shadowElevation = 2.dp
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = when (category) {
                                    QuizCategory.SCHOOL -> Icons.Default.School
                                    QuizCategory.GAMES -> Icons.Default.SportsEsports
                                },
                                contentDescription = null,
                                modifier = Modifier.size(48.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = stringResource(
                                    when (category) {
                                        QuizCategory.SCHOOL -> R.string.quiz_category_school
                                        QuizCategory.GAMES -> R.string.quiz_category_games
                                    }
                                ),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(top = 12.dp)
                            )
                        }
                    }
                }
            }
        }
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
            Text(stringResource(R.string.back), style = MaterialTheme.typography.titleLarge)
        }
        if (question != null) {
            Text(
                text = stringResource(R.string.quiz_question_progress, state.currentIndex + 1, state.questions.size),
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
                        if (state.currentIndex + 1 >= state.questions.size) stringResource(R.string.button_result)
                        else stringResource(R.string.button_next)
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizResultContent(
    categoryTitle: String?,
    score: Int,
    total: Int,
    wrongAnswers: List<QuizAnswerRecord>,
    activity: android.app.Activity?,
    onPlayAgain: () -> Unit,
    onHome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = if (categoryTitle != null) stringResource(R.string.quiz_result_title, categoryTitle)
            else stringResource(R.string.quiz_result_title_short),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = stringResource(R.string.result_score, score, total),
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(vertical = 16.dp)
        )
        if (wrongAnswers.isNotEmpty()) {
            Text(
                text = stringResource(R.string.quiz_errors_label),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            LazyColumn(
                modifier = Modifier.fillMaxWidth().heightIn(max = 400.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(wrongAnswers, key = { it.questionText + it.selectedAnswerText }) { record ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = record.questionText,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = stringResource(R.string.quiz_correct_answer, record.correctAnswerText),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                            Text(
                                text = stringResource(R.string.quiz_you_selected, record.selectedAnswerText),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.error,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { loadAndShowInterstitial(activity, onPlayAgain) }) {
                Text(stringResource(R.string.button_play_again))
            }
            Button(onClick = { loadAndShowInterstitial(activity, onHome) }) {
                Text(stringResource(R.string.button_home))
            }
        }
    }
}
