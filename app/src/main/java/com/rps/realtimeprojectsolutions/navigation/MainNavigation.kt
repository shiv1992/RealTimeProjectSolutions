package com.rps.realtimeprojectsolutions.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

/**
 * Main navigation composable that sets up the app's navigation structure.
 *
 * This composable creates the primary navigation framework for the application,
 * including the bottom navigation bar and the main content area. It uses a
 * Scaffold layout to provide a consistent structure with the navigation bar
 * at the bottom and the screen content in the main area.
 *
 * The navigation is handled using Jetpack Compose Navigation, with routes
 * automatically registered through the navigation mapping system.
 *
 * @param navController The navigation controller for managing navigation state.
 *                     Defaults to a new NavHostController if not provided.
 *
 * @see BottomNavigationBar for the bottom navigation implementation
 * @see addNavigationRoutes for automatic route registration
 * @see startDestination for the initial screen
 */
@Composable
fun MainNavigation(
    navController: NavHostController = rememberNavController()
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomNavigationBar(navController = navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(innerPadding)
        ) {
            addNavigationRoutes()
        }
    }
}

/**
 * Bottom navigation bar composable that displays navigation items.
 *
 * This composable creates a Material Design 3 bottom navigation bar with
 * all the defined navigation items. It handles the visual state (selected/unselected)
 * and navigation logic when items are tapped.
 *
 * The navigation bar automatically highlights the currently active destination
 * and provides smooth navigation between screens with proper state management,
 * including saving and restoring state when switching between tabs.
 *
 * Features:
 * - Automatic state management for selected items
 * - Proper back stack handling to avoid deep navigation stacks
 * - State preservation when switching between tabs
 * - Single top launch mode to prevent duplicate destinations
 *
 * @param navController The navigation controller used for navigation actions
 *                     and observing the current destination state
 *
 * @see bottomNavigationItems for the list of navigation items displayed
 * @see BottomNavigationItem for the structure of each navigation item
 */
@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    NavigationBar {
        bottomNavigationItems.forEach { item ->
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title
                    )
                },
                label = { Text(item.title) },
                selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                onClick = {
                    navController.navigate(item.route) {
                        // Pop up to the start destination of the graph to
                        // avoid building up a large stack of destinations
                        // on the back stack as users select items
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        // Avoid multiple copies of the same destination when
                        // reselecting the same item
                        launchSingleTop = true
                        // Restore state when reselecting a previously selected item
                        restoreState = true
                    }
                }
            )
        }
    }
}
