package com.android.template.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class NavBarViewModel(
    private val navigator: Navigator,
) : ViewModel() {

    fun handleUiEvent(event: NavBarUiEvent) {
        viewModelScope.launch {
            when (event) {
                is NavBarUiEvent.OnNavClicked -> navigator.navigate(
                    destination = event.destination,
                    builder = {
                        // Pop up to the start destination on each tab tap so we don't
                        // accumulate a deep back stack, and restore state if we've been
                        // on that tab before.
                        popUpTo(Destination.CreditScore) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    },
                )
            }
        }
    }

    sealed interface NavBarUiEvent {
        data class OnNavClicked(val destination: Any) : NavBarUiEvent
    }
}
