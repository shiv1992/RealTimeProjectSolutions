package com.rps.realtimeprojectsolutions.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.rps.realtimeprojectsolutions.screens.HomeScreen
import com.rps.realtimeprojectsolutions.screens.MenuScreen
import com.rps.realtimeprojectsolutions.screens.ProfileScreen
import com.rps.realtimeprojectsolutions.screens.SearchScreen

/**
 * Sealed interface representing a navigation route with its associated screen composable.
 *
 * This interface provides a type-safe way to define navigation routes and their
 * corresponding screen composables. Each implementation represents a unique
 * destination in the app's navigation graph.
 *
 * The sealed interface ensures that all possible navigation routes are known
 * at compile time, providing type safety and preventing runtime errors.
 *
 * @property route The unique string identifier for this navigation destination
 * @property screen The composable function that renders the screen for this route
 *
 * @see navigationRoutes for the complete list of available routes
 * @see addNavigationRoutes for automatic NavHost integration
 */
sealed interface NavigationRoute {
    /** The unique string identifier for this navigation destination */
    val route: String

    /** The composable function that renders the screen for this route */
    val screen: @Composable () -> Unit
    
    /**
     * Home navigation route.
     *
     * Represents the main landing screen of the application where users
     * are welcomed and can access primary features.
     */
    data object Home : NavigationRoute {
        override val route: String = "home"
        override val screen: @Composable () -> Unit = { HomeScreen() }
    }

    /**
     * Search navigation route.
     *
     * Represents the search functionality screen where users can
     * find and discover content within the application.
     */
    data object Search : NavigationRoute {
        override val route: String = "search"
        override val screen: @Composable () -> Unit = { SearchScreen() }
    }

    /**
     * Profile navigation route.
     *
     * Represents the user profile screen where users can view and
     * manage their personal information and account settings.
     */
    data object Profile : NavigationRoute {
        override val route: String = "profile"
        override val screen: @Composable () -> Unit = { ProfileScreen() }
    }

    /**
     * Menu navigation route.
     *
     * Represents the menu screen where users can access various
     * application options, settings, and additional features.
     */
    data object Menu : NavigationRoute {
        override val route: String = "menu"
        override val screen: @Composable () -> Unit = { MenuScreen() }
    }
}

/**
 * Complete list of all available navigation routes in the application.
 *
 * This list contains all the navigation routes that can be accessed within
 * the app. It serves as the single source of truth for all available
 * destinations and is used by the navigation system to automatically
 * register routes with the NavHost.
 *
 * Adding a new route to this list will automatically make it available
 * for navigation throughout the application.
 *
 * @see NavigationRoute for individual route definitions
 * @see addNavigationRoutes for automatic NavHost integration
 */
val navigationRoutes = listOf(
    NavigationRoute.Home,
    NavigationRoute.Search,
    NavigationRoute.Menu,
    NavigationRoute.Profile
)

/**
 * Extension function to automatically add all navigation routes to NavGraphBuilder.
 *
 * This function iterates through all available navigation routes and registers
 * them with the NavHost using the composable function. It eliminates the need
 * to manually add each route to the NavHost, reducing boilerplate code and
 * ensuring consistency.
 *
 * Usage:
 * ```kotlin
 * NavHost(navController, startDestination) {
 *     addNavigationRoutes()
 * }
 * ```
 *
 * @receiver NavGraphBuilder The navigation graph builder to add routes to
 * @see navigationRoutes for the list of routes being added
 * @see NavigationRoute for individual route definitions
 */
fun NavGraphBuilder.addNavigationRoutes() {
    navigationRoutes.forEach { navigationRoute ->
        composable(navigationRoute.route) {
            navigationRoute.screen()
        }
    }
}

/**
 * Helper function to find a navigation route by its route string.
 *
 * This utility function searches through all available navigation routes
 * to find one that matches the provided route string. It's useful for
 * dynamic navigation scenarios or when you need to validate route existence.
 *
 * @param route The route string to search for
 * @return The matching NavigationRoute if found, null otherwise
 *
 * @see navigationRoutes for the list of routes being searched
 * @see NavigationRoute for the route structure
 */
fun findNavigationRoute(route: String): NavigationRoute? {
    return navigationRoutes.find { it.route == route }
}

/**
 * The default start destination route for the application.
 *
 * This property defines which screen should be displayed when the app
 * first launches or when the navigation stack is reset. Currently set
 * to the Home screen as the primary entry point.
 *
 * @see NavigationRoute.Home for the home route definition
 */
val startDestination: String = NavigationRoute.Home.route
