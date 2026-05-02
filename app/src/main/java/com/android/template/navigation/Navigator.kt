package com.android.template.navigation

import androidx.navigation.NavOptions
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.navOptions
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow

interface Navigator {
    val navigationActions: Flow<NavigationAction>

    suspend fun navigate(
        destination: Any,
        builder: NavOptionsBuilder.() -> Unit = {},
    )

    suspend fun navigateUp()
}

class DefaultNavigator : Navigator {
    private val _navigationActions = Channel<NavigationAction>()
    override val navigationActions = _navigationActions.receiveAsFlow()

    override suspend fun navigate(
        destination: Any,
        builder: NavOptionsBuilder.() -> Unit,
    ) {
        _navigationActions.send(
            NavigationAction.Navigate(
                destination = destination,
                navOptions = navOptions(builder),
            ),
        )
    }

    override suspend fun navigateUp() {
        _navigationActions.send(NavigationAction.NavigateUp)
    }
}

sealed interface NavigationAction {
    data class Navigate(
        val destination: Any,
        val navOptions: NavOptions? = null,
    ) : NavigationAction

    data object NavigateUp : NavigationAction
}
