package com.jonathan.flavorly.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.jonathan.flavorly.navigation.Screen
import com.jonathan.flavorly.ui.theme.*

@Composable
fun LoginScreen(navController: NavController) {
    var email         by remember { mutableStateOf("") }
    var password      by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var isLoading     by remember { mutableStateOf(false) }
    var errorMessage  by remember { mutableStateOf("") }

    val auth = remember { FirebaseAuth.getInstance() }

    // Fade-in animation
    var visible by remember { mutableStateOf(0f) }
    val animAlpha by animateFloatAsState(
        targetValue = visible,
        animationSpec = tween(900, easing = EaseInOut),
        label = "fade"
    )
    LaunchedEffect(Unit) { visible = 1f }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FlavorlyBlack)
    ) {
        // Top decorative gradient
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(FlavorlyGreenMid.copy(alpha = 0.5f), FlavorlyBlack)
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .alpha(animAlpha)
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(80.dp))

            // Logo
            Text(text = "🍽️", fontSize = 56.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Flavorly",
                style = MaterialTheme.typography.displayMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp
                ),
                color = FlavorlyWhite
            )
            Text(
                text = "Welcome back",
                style = MaterialTheme.typography.bodyMedium,
                color = FlavorlyGray
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Email field
            OutlinedTextField(
                value = email,
                onValueChange = { email = it; errorMessage = "" },
                label = { Text("Email", color = FlavorlyGray) },
                leadingIcon = {
                    Icon(Icons.Default.Email, contentDescription = null, tint = FlavorlyGreenAccent)
                },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor       = FlavorlyWhite,
                    unfocusedTextColor     = FlavorlyWhite,
                    focusedBorderColor     = FlavorlyGreenLight,
                    unfocusedBorderColor   = FlavorlyDivider,
                    cursorColor            = FlavorlyGreenAccent,
                    focusedContainerColor  = FlavorlyCard,
                    unfocusedContainerColor = FlavorlyCard
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Password field
            OutlinedTextField(
                value = password,
                onValueChange = { password = it; errorMessage = "" },
                label = { Text("Password", color = FlavorlyGray) },
                leadingIcon = {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = FlavorlyGreenAccent)
                },
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = if (passwordVisible) "Hide" else "Show",
                            tint = FlavorlyGray
                        )
                    }
                },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor        = FlavorlyWhite,
                    unfocusedTextColor      = FlavorlyWhite,
                    focusedBorderColor      = FlavorlyGreenLight,
                    unfocusedBorderColor    = FlavorlyDivider,
                    cursorColor             = FlavorlyGreenAccent,
                    focusedContainerColor   = FlavorlyCard,
                    unfocusedContainerColor = FlavorlyCard
                )
            )

            // Error message
            if (errorMessage.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Login button
            Button(
                onClick = {
                    when {
                        email.isBlank()    -> errorMessage = "Please enter your email."
                        password.isBlank() -> errorMessage = "Please enter your password."
                        else -> {
                            isLoading = true
                            auth.signInWithEmailAndPassword(email.trim(), password)
                                .addOnCompleteListener { task ->
                                    isLoading = false
                                    if (task.isSuccessful) {
                                        navController.navigate(Screen.Home.route) {
                                            popUpTo(Screen.Login.route) { inclusive = true }
                                        }
                                    } else {
                                        errorMessage = task.exception?.message
                                            ?: "Login failed. Please try again."
                                    }
                                }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                enabled = !isLoading,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = FlavorlyGreenLight,
                    contentColor   = FlavorlyBlack,
                    disabledContainerColor = FlavorlyGreenMid.copy(alpha = 0.5f)
                )
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = FlavorlyBlack,
                        strokeWidth = 2.5.dp
                    )
                } else {
                    Text(
                        text = "Log In",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Sign up link
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Don't have an account? ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = FlavorlyGray
                )
                Text(
                    text = "Sign Up",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = FlavorlyGreenAccent,
                    modifier = Modifier.clickable {
                        navController.navigate(Screen.SignUp.route)
                    }
                )
            }
        }
    }
}
