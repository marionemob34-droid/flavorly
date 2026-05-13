package com.jonathan.flavorly.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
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
import com.google.firebase.auth.UserProfileChangeRequest
import com.jonathan.flavorly.navigation.Screen
import com.jonathan.flavorly.ui.theme.*

@Composable
fun SignUpScreen(navController: NavController) {
    var name             by remember { mutableStateOf("") }
    var email            by remember { mutableStateOf("") }
    var password         by remember { mutableStateOf("") }
    var confirmPassword  by remember { mutableStateOf("") }
    var passwordVisible  by remember { mutableStateOf(false) }
    var confirmVisible   by remember { mutableStateOf(false) }
    var isLoading        by remember { mutableStateOf(false) }
    var errorMessage     by remember { mutableStateOf("") }

    val auth = remember { FirebaseAuth.getInstance() }
    val scrollState = rememberScrollState()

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
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(FlavorlyGreen.copy(alpha = 0.6f), FlavorlyBlack)
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .alpha(animAlpha)
                .verticalScroll(scrollState)
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(64.dp))

            Text(text = "🍽️", fontSize = 48.sp)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Create Account",
                style = MaterialTheme.typography.displayMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.5.sp
                ),
                color = FlavorlyWhite
            )
            Text(
                text = "Join Flavorly today",
                style = MaterialTheme.typography.bodyMedium,
                color = FlavorlyGray
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Name
            OutlinedTextField(
                value = name,
                onValueChange = { name = it; errorMessage = "" },
                label = { Text("Full Name", color = FlavorlyGray) },
                leadingIcon = {
                    Icon(Icons.Default.Person, contentDescription = null, tint = FlavorlyGreenAccent)
                },
                modifier = Modifier.fillMaxWidth(),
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

            Spacer(modifier = Modifier.height(14.dp))

            // Email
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
                    focusedTextColor        = FlavorlyWhite,
                    unfocusedTextColor      = FlavorlyWhite,
                    focusedBorderColor      = FlavorlyGreenLight,
                    unfocusedBorderColor    = FlavorlyDivider,
                    cursorColor             = FlavorlyGreenAccent,
                    focusedContainerColor   = FlavorlyCard,
                    unfocusedContainerColor = FlavorlyCard
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Password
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
                            contentDescription = null,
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

            Spacer(modifier = Modifier.height(14.dp))

            // Confirm password
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it; errorMessage = "" },
                label = { Text("Confirm Password", color = FlavorlyGray) },
                leadingIcon = {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = FlavorlyGreenAccent)
                },
                trailingIcon = {
                    IconButton(onClick = { confirmVisible = !confirmVisible }) {
                        Icon(
                            imageVector = if (confirmVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = null,
                            tint = FlavorlyGray
                        )
                    }
                },
                visualTransformation = if (confirmVisible) VisualTransformation.None else PasswordVisualTransformation(),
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

            // Error
            if (errorMessage.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Sign up button
            Button(
                onClick = {
                    when {
                        name.isBlank()            -> errorMessage = "Please enter your name."
                        email.isBlank()           -> errorMessage = "Please enter your email."
                        password.length < 6       -> errorMessage = "Password must be at least 6 characters."
                        password != confirmPassword -> errorMessage = "Passwords do not match."
                        else -> {
                            isLoading = true
                            auth.createUserWithEmailAndPassword(email.trim(), password)
                                .addOnCompleteListener { task ->
                                    if (task.isSuccessful) {
                                        // Save display name
                                        val profileUpdate = UserProfileChangeRequest.Builder()
                                            .setDisplayName(name.trim())
                                            .build()
                                        auth.currentUser?.updateProfile(profileUpdate)
                                            ?.addOnCompleteListener {
                                                isLoading = false
                                                navController.navigate(Screen.Home.route) {
                                                    popUpTo(Screen.SignUp.route) { inclusive = true }
                                                }
                                            } ?: run {
                                            isLoading = false
                                            navController.navigate(Screen.Home.route) {
                                                popUpTo(Screen.SignUp.route) { inclusive = true }
                                            }
                                        }
                                    } else {
                                        isLoading = false
                                        errorMessage = task.exception?.message
                                            ?: "Sign up failed. Please try again."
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
                        text = "Create Account",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Login link
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Already have an account? ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = FlavorlyGray
                )
                Text(
                    text = "Log In",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = FlavorlyGreenAccent,
                    modifier = Modifier.clickable {
                        navController.popBackStack()
                    }
                )
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}
