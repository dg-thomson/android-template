package com.android.template.presentation.common

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import com.android.template.navigation.NavBarItem
import com.android.template.navigation.NavBarViewModel

@SuppressLint("RestrictedApi")
@Composable
fun NavBar(
    navController: NavController,
    items: List<NavBarItem>,
    handleUiEvent: (NavBarViewModel.NavBarUiEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    // Only show the bar when we're on one of the registered tab destinations
    val visible =
        remember(currentDestination) {
            items.any { currentDestination?.hasRoute(it.route) == true }
        }

    AnimatedVisibility(
        visible = visible,
        enter =
            slideInVertically(
                animationSpec = tween(durationMillis = 400, easing = FastOutSlowInEasing),
                initialOffsetY = { it },
            ),
        exit =
            slideOutVertically(
                animationSpec = tween(durationMillis = 400, easing = FastOutSlowInEasing),
                targetOffsetY = { it },
            ),
    ) {
        NavigationBar(modifier = modifier) {
            items.forEach { item ->
                val isSelected =
                    remember(currentDestination) {
                        currentDestination?.hasRoute(item.route) == true
                    }

                NavigationBarItem(
                    selected = isSelected,
                    onClick = { handleUiEvent(NavBarViewModel.NavBarUiEvent.OnNavClicked(item.destination)) },
                    icon = {
                        Icon(
                            imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                            contentDescription = item.label,
                        )
                    },
                    label = {
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelSmall,
                            color =
                                if (isSelected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outline
                                },
                        )
                    },
                    colors =
                        NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = Color.Transparent,
                            unselectedIconColor = MaterialTheme.colorScheme.outline,
                            unselectedTextColor = MaterialTheme.colorScheme.outline,
                        ),
                )
            }
        }
    }
}
