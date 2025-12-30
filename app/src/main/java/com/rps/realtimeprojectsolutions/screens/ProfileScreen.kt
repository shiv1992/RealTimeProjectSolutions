package com.rps.realtimeprojectsolutions.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Profile screen composable that displays user profile information and settings.
 *
 * This screen provides users with access to their personal information,
 * account settings, and profile management features. The design follows
 * a modern card-based layout with a purple header section and organized
 * profile information items.
 *
 * Features:
 * - Purple header with back navigation and user name
 * - Circular profile image overlapping header and content
 * - Organized profile information with icons
 * - Edit profile button for user actions
 *
 * @see NavigationRoute.Profile for the navigation route that leads to this screen
 */
@Composable
fun ProfileScreen() {
    // State for editable name
    var userName by remember { mutableStateOf("Anna Avetisyan") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        // Main content card
        Column {
            // Purple header section
            ProfileHeader(userName = userName)

            // Profile content with image and info
            ProfileContent(
                userName = userName,
                onUserNameChange = { userName = it }
            )
        }
    }
}

/**
 * Composable that displays the purple header section with back button and user name.
 *
 * @param userName The current user name to display in the header
 */
@Composable
private fun ProfileHeader(userName: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(
                Color(0xFF6B46C1)
            )
    ) {
        // Back button
        IconButton(
            onClick = { /* Handle back navigation */ },
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = Color.White
            )
        }

        // User name (dynamically updated)
        Text(
            text = userName,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = 16.dp)
        )
    }
}

/**
 * Composable that displays the main profile content including the profile image and information.
 *
 * @param userName The current user name
 * @param onUserNameChange Callback when the user name changes
 */
@Composable
private fun ProfileContent(
    userName: String,
    onUserNameChange: (String) -> Unit
) {
    Box {
        Column(
            modifier = Modifier.padding(top = 40.dp, start = 24.dp, end = 24.dp, bottom = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(40.dp)) // Space for overlapping profile image

            // Editable name field
            EditableProfileItem(
                icon = Icons.Default.Person,
                value = userName,
                onValueChange = onUserNameChange,
                label = "Name"
            )

            ProfileInfoItem(
                icon = Icons.Default.DateRange,
                text = "Birthday"
            )

            ProfileInfoItem(
                icon = Icons.Default.Phone,
                text = "818 123 4567"
            )

            ProfileInfoItem(
                icon = Icons.Default.Star,
                text = "Instagram account"
            )

            ProfileInfoItem(
                icon = Icons.Default.Email,
                text = "info@aplusdesign.co"
            )

            ProfileInfoItem(
                icon = Icons.Default.Lock,
                text = "Password"
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Edit profile button
            Button(
                onClick = { /* Handle edit profile */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6B46C1)
                ),
                shape = RoundedCornerShape(24.dp)
            ) {
                Text(
                    text = "Edit profile",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // Overlapping profile image
        ProfileImage(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-40).dp)
        )
    }
}

/**
 * Composable that displays the circular profile image.
 *
 * @param modifier Modifier to be applied to the profile image
 */
@Composable
private fun ProfileImage(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.size(80.dp),
        shape = CircleShape,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profile Picture",
                modifier = Modifier.size(40.dp),
                tint = Color(0xFF6B46C1)
            )
        }
    }
}

/**
 * Composable that displays an editable profile information item with icon and text field.
 *
 * @param icon The icon to display for this information item
 * @param value The current value of the text field
 * @param onValueChange Callback when the text field value changes
 * @param label The label for the text field
 */
@Composable
private fun EditableProfileItem(
    icon: ImageVector,
    value: String,
    onValueChange: (String) -> Unit,
    label: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = Color(0xFF9CA3AF)
        )

        Spacer(modifier = Modifier.width(16.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            modifier = Modifier.weight(1f),
            singleLine = true
        )
    }
}

/**
 * Composable that displays a single profile information item with icon and text.
 *
 * @param icon The icon to display for this information item
 * @param text The text content to display
 */
@Composable
private fun ProfileInfoItem(
    icon: ImageVector,
    text: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = Color(0xFF9CA3AF)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = text,
            fontSize = 16.sp,
            color = Color(0xFF6B7280),
            modifier = Modifier.weight(1f)
        )
    }
}
