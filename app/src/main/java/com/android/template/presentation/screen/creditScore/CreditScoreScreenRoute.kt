package com.android.template.presentation.screen.creditScore

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.android.template.navigation.Destination
import com.android.template.navigation.ScreenRoute
import org.koin.compose.viewmodel.koinViewModel

object CreditScoreScreenRoute : ScreenRoute {
    override fun NavGraphBuilder.register() {
        composable<Destination.CreditScore> {
            val viewModel: CreditScoreViewModel = koinViewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            CreditScoreScreen(
                uiState = uiState,
                handleUiEvent = viewModel::handleUiEvent,
            )
        }
    }
}
