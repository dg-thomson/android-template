package com.android.template.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.android.template.presentation.common.NavBar
import com.android.template.presentation.screen.creditScore.CreditScoreScreenRoute
import com.android.template.presentation.screen.dndSpell.DndSpellScreenRoute
import kotlinx.serialization.Serializable
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

// ---------------------------------------------------------------------------
// Destinations — one @Serializable data object per screen.
// ---------------------------------------------------------------------------
sealed interface Destination {
    @Serializable
    data object CreditScore : Destination

    @Serializable
    data object DndSpell : Destination

    @Serializable
    data object Settings : Destination
}

// ---------------------------------------------------------------------------
// ScreenRoute — mirrors the Plates pattern.
// Each screen implements this as an object next to its composable file.
// ---------------------------------------------------------------------------
interface ScreenRoute {
    fun NavGraphBuilder.register()
}

private val screenRoutes: List<ScreenRoute> =
    listOf(
        CreditScoreScreenRoute,
        DndSpellScreenRoute,
    )

// ---------------------------------------------------------------------------
// AppNavGraph — entry point for all navigation. Owns the Scaffold + NavBar.
// ---------------------------------------------------------------------------
@Composable
fun AppNavGraph(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val navigator: Navigator = koinInject()
    val navBarViewModel: NavBarViewModel = koinViewModel()
    val lifecycle = LocalLifecycleOwner.current.lifecycle

    // Collect navigation actions emitted by ViewModels and drive the NavController
    LaunchedEffect(navigator, lifecycle) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            navigator.navigationActions.collect { action ->
                when (action) {
                    is NavigationAction.Navigate -> {
                        navController.navigate(action.destination, action.navOptions)
                    }

                    is NavigationAction.NavigateUp -> {
                        navController.navigateUp()
                    }
                }
            }
        }
    }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavBar(
                navController = navController,
                items = NavBarItems.items,
                handleUiEvent = navBarViewModel::handleUiEvent,
            )
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Destination.CreditScore,
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
        ) {
            screenRoutes.forEach { route ->
                with(route) { register() }
            }
        }
    }
}
