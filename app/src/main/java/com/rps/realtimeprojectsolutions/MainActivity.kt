package com.rps.realtimeprojectsolutions

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.rps.realtimeprojectsolutions.navigation.MainNavigation
import com.rps.realtimeprojectsolutions.ui.theme.RealtimeProjectSolutionsTheme

/**
 * Main activity class that serves as the entry point for the application.
 *
 * This activity sets up the Compose UI framework and initializes the main
 * navigation structure. It extends ComponentActivity to provide full support
 * for Jetpack Compose and modern Android development practices.
 *
 * The activity enables edge-to-edge display for a modern, immersive user
 * experience and applies the application theme consistently throughout
 * the entire app.
 *
 * @see MainNavigation for the navigation structure setup
 * @see RealtimeProjectSolutionsTheme for the application theme
 */
class MainActivity : ComponentActivity() {

    /**
     * Called when the activity is first created.
     *
     * This method sets up the Compose content tree with the application theme
     * and main navigation structure. It also enables edge-to-edge display
     * for a modern Android experience.
     *
     * @param savedInstanceState Bundle containing the activity's previously saved state
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RealtimeProjectSolutionsTheme {
                MainNavigation()
            }
        }
    }
}

/**
 * Preview composable for the main navigation structure.
 *
 * This preview function allows developers to see the main navigation
 * layout in the Android Studio preview pane without running the full
 * application. It's useful for rapid UI development and testing.
 *
 * The preview shows the complete navigation structure including the
 * bottom navigation bar and the default screen content.
 *
 * @see MainNavigation for the actual navigation implementation
 */
@Preview(showBackground = true)
@Composable
fun MainNavigationPreview() {
    RealtimeProjectSolutionsTheme {
        MainNavigation()
    }
}