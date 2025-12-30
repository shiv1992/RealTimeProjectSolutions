package com.rps.realtimeprojectsolutions.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Data class representing a bottom navigation item with its UI properties.
 *
 * This class encapsulates all the visual and navigational properties needed
 * to display an item in the bottom navigation bar.
 *
 * @property route The navigation route string that corresponds to a screen destination
 * @property title The display text shown below the icon in the navigation bar
 * @property icon The Material Design icon displayed in the navigation bar
 *
 * @see NavigationRoute for the corresponding navigation route definitions
 * @see bottomNavigationItems for the list of all navigation items
 */
data class BottomNavigationItem(
    val route: String,
    val title: String,
    val icon: ImageVector
)

/**
 * List of bottom navigation items mapped to navigation routes.
 *
 * This list defines all the items that will appear in the bottom navigation bar.
 * Each item is mapped to its corresponding navigation route and includes the
 * visual properties (title and icon) for display.
 *
 * The order of items in this list determines their display order in the
 * bottom navigation bar from left to right.
 *
 * @see BottomNavigationItem for the structure of each navigation item
 * @see NavigationRoute for the corresponding route definitions
 * @see BottomNavigationBar for the composable that uses this list
 */
val bottomNavigationItems = listOf(
    BottomNavigationItem(
        route = NavigationRoute.Home.route,
        title = "Home",
        icon = Icons.Default.Home
    ),
    BottomNavigationItem(
        route = NavigationRoute.Search.route,
        title = "Search",
        icon = Icons.Default.Search
    ),
    BottomNavigationItem(
        route = NavigationRoute.Menu.route,
        title = "Menu",
        icon = Icons.Default.Menu
    ),
    BottomNavigationItem(
        route = NavigationRoute.Profile.route,
        title = "Profile",
        icon = Icons.Default.Person
    )
)
