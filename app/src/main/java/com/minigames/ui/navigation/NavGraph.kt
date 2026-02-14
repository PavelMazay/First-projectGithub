package com.minigames.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.minigames.ui.games.emoji.EmojiGuessScreen
import com.minigames.ui.games.emoji.EmojiGuessViewModel
import com.minigames.ui.games.finddifference.FindDifferenceScreen
import com.minigames.ui.games.finddifference.FindDifferenceViewModel
import com.minigames.ui.games.quiz.QuizScreen
import com.minigames.ui.games.quiz.QuizViewModel
import com.minigames.ui.home.HomeScreen

@Composable
fun MiniGamesNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.HOME
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onGameClick = { route -> navController.navigate(route) }
            )
        }
        composable(Routes.FIND_DIFFERENCE) {
            val viewModel: FindDifferenceViewModel = viewModel()
            val state by viewModel.state.collectAsState()
            FindDifferenceScreen(
                state = state,
                onCellClicked = viewModel::onCellClicked,
                onPlayAgain = viewModel::playAgain,
                onHome = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.QUIZ) {
            val viewModel: QuizViewModel = viewModel()
            val state by viewModel.state.collectAsState()
            QuizScreen(
                state = state,
                onAnswerSelected = viewModel::onAnswerSelected,
                onNextQuestion = viewModel::onNextQuestion,
                onPlayAgain = viewModel::playAgain,
                onHome = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.EMOJI_GUESS) {
            val viewModel: EmojiGuessViewModel = viewModel()
            val state by viewModel.state.collectAsState()
            EmojiGuessScreen(
                state = state,
                onAnswerSelected = viewModel::onAnswerSelected,
                onNext = viewModel::onNext,
                onPlayAgain = viewModel::playAgain,
                onHome = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
