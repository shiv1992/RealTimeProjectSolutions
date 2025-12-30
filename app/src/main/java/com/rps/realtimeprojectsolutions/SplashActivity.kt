package com.rps.realtimeprojectsolutions

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rps.realtimeprojectsolutions.ui.theme.RealtimeProjectSolutionsTheme
import kotlinx.coroutines.delay

/**
 * Splash screen activity that displays the app logo and branding before transitioning to the main app.
 *
 * This activity serves as the entry point for the application, providing a smooth and professional
 * first impression. It displays the app logo with animations and automatically transitions to
 * the main activity after a brief delay.
 *
 * Features:
 * - Animated logo with scale and fade effects
 * - Gradient background for visual appeal
 * - Automatic transition to MainActivity
 * - Edge-to-edge display for modern Android experience
 *
 * @see MainActivity for the main application entry point
 */
@SuppressLint("CustomSplashScreen")
class SplashActivity : ComponentActivity() {

    /**
     * Called when the splash activity is first created.
     *
     * Sets up the Compose content with the splash screen UI and handles the
     * automatic transition to the main activity after the splash duration.
     *
     * @param savedInstanceState Bundle containing the activity's previously saved state
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RealtimeProjectSolutionsTheme {
                SplashScreen {
                    // Navigate to MainActivity after splash screen
                    startActivity(Intent(this@SplashActivity, MainActivity::class.java))
                    finish()
                }
            }
        }
    }
}

/**
 * Splash screen composable that displays the app logo and branding with animations.
 *
 * This composable creates an attractive splash screen with:
 * - Animated app logo that scales and fades in
 * - App name with fade-in animation
 * - Gradient background for visual appeal
 * - Automatic callback execution after animation completes
 *
 * The animations are designed to provide a smooth, professional experience
 * that enhances the app's perceived quality and performance.
 *
 * @param onSplashComplete Callback function executed when the splash screen animation completes
 */
@Composable
fun SplashScreen(onSplashComplete: () -> Unit = {}) {
    // Animation values for logo scale and alpha
    val scale = remember { Animatable(0f) }
    val alpha = remember { Animatable(0f) }
    
    // Launch animations when the composable is first displayed
    LaunchedEffect(key1 = true) {
        // Animate logo scale from 0 to 1 with a bounce effect
        scale.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 800,
                delayMillis = 200
            )
        )
        
        // Animate alpha from 0 to 1 for fade-in effect
        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 600,
                delayMillis = 400
            )
        )
        
        // Wait for a moment to let users see the splash screen
        delay(1500)
        
        // Execute the completion callback
        onSplashComplete()
    }
    
    // Splash screen UI
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.primaryContainer
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // App Logo matching the launcher icon design
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .scale(scale.value)
                    .alpha(alpha.value)
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = androidx.compose.foundation.shape.CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Central hub
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .background(
                            color = Color.White,
                            shape = androidx.compose.foundation.shape.CircleShape
                        )
                )

                // Connection nodes - top, bottom, left, right
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .offset(y = (-40).dp)
                        .background(
                            color = Color.White,
                            shape = androidx.compose.foundation.shape.CircleShape
                        )
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .offset(y = 40.dp)
                        .background(
                            color = Color.White,
                            shape = androidx.compose.foundation.shape.CircleShape
                        )
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .offset(x = (-40).dp)
                        .background(
                            color = Color.White,
                            shape = androidx.compose.foundation.shape.CircleShape
                        )
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .offset(x = 40.dp)
                        .background(
                            color = Color.White,
                            shape = androidx.compose.foundation.shape.CircleShape
                        )
                )

                // Connection lines
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(24.dp)
                        .offset(y = (-20).dp)
                        .background(color = Color.White)
                )
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(24.dp)
                        .offset(y = 20.dp)
                        .background(color = Color.White)
                )
                Box(
                    modifier = Modifier
                        .width(24.dp)
                        .height(4.dp)
                        .offset(x = (-20).dp)
                        .background(color = Color.White)
                )
                Box(
                    modifier = Modifier
                        .width(24.dp)
                        .height(4.dp)
                        .offset(x = 20.dp)
                        .background(color = Color.White)
                )
            }
            
            // App Name
            Text(
                text = "Realtime Project Solutions",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.alpha(alpha.value)
            )
            
            // Subtitle
            Text(
                text = "Your Solution Partner",
                fontSize = 16.sp,
                color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier.alpha(alpha.value)
            )
        }
    }
}

/**
 * Preview composable for the splash screen.
 *
 * This preview allows developers to see the splash screen design in the
 * Android Studio preview pane without running the full application.
 * Useful for rapid UI development and design iteration.
 */
@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    RealtimeProjectSolutionsTheme {
        SplashScreen()
    }
}
