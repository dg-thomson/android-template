package com.android.template.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Star
import androidx.compose.ui.graphics.vector.ImageVector
import kotlin.reflect.KClass

data class NavBarItem(
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val label: String,
    val destination: Any,
    val route: KClass<out Destination>,
)

object NavBarItems {
    val items: List<NavBarItem> =
        listOf(
            NavBarItem(
                selectedIcon = Icons.Filled.Home,
                unselectedIcon = Icons.Outlined.Home,
                label = "Score",
                destination = Destination.CreditScore,
                route = Destination.CreditScore::class,
            ),
            NavBarItem(
                selectedIcon = Icons.Filled.Star,
                unselectedIcon = Icons.Outlined.Star,
                label = "Spell",
                destination = Destination.DndSpell,
                route = Destination.DndSpell::class,
            ),
        )
}
