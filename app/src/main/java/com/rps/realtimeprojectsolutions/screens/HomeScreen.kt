package com.rps.realtimeprojectsolutions.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Home screen composable that displays the main landing page of the application.
 *
 * This screen serves as the primary entry point for users and provides a
 * welcoming interface with the main application branding and navigation options.
 * The content is centered both horizontally and vertically for optimal
 * visual presentation.
 *
 * The screen follows Material Design 3 principles with appropriate typography
 * and spacing for a clean, modern appearance.
 *
 * @see NavigationRoute.Home for the navigation route that leads to this screen
 */
@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Home Screen",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Welcome to the Home page!",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
