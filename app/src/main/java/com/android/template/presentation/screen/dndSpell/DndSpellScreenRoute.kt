package com.android.template.presentation.screen.dndSpell

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.android.template.navigation.Destination
import com.android.template.navigation.ScreenRoute
import org.koin.compose.viewmodel.koinViewModel

object DndSpellScreenRoute : ScreenRoute {
    override fun NavGraphBuilder.register() {
        composable<Destination.DndSpell> {
            val viewModel: DndSpellViewModel = koinViewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            DndSpellScreen(
                uiState = uiState,
                handleUiEvent = viewModel::handleUiEvent,
            )
        }
    }
}
