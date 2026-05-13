package com.jonathan.flavorly.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.jonathan.flavorly.navigation.Screen
import com.jonathan.flavorly.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController, isLoggedIn: Boolean = false) {

    val alpha by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(durationMillis = 1000, easing = EaseInOut),
        label = "alpha"
    )
    val scale by animateFloatAsState(
        targetValue = 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "scale"
    )

    var animTrigger by remember { mutableStateOf(0f) }
    val animatedAlpha by animateFloatAsState(
        targetValue = animTrigger,
        animationSpec = tween(1200, easing = EaseInOut),
        label = "triggered_alpha"
    )
    val animatedScale by animateFloatAsState(
        targetValue = if (animTrigger == 1f) 1f else 0.7f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "triggered_scale"
    )

    LaunchedEffect(Unit) {
        animTrigger = 1f
        delay(2500)
        val destination = if (isLoggedIn) Screen.Home.route else Screen.Login.route
        navController.navigate(destination) {
            popUpTo(Screen.Splash.route) { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(FlavorlyBlack, FlavorlyGreen, FlavorlyBlack),
                    startY = 0f,
                    endY = Float.POSITIVE_INFINITY
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .alpha(animatedAlpha)
                .scale(animatedScale)
        ) {
            Text(
                text = "🍽️",
                fontSize = 72.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Text(
                text = "Flavorly",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp
                ),
                color = FlavorlyWhite
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Discover · Cook · Enjoy",
                style = MaterialTheme.typography.bodyMedium,
                color = FlavorlyGreenAccent,
                letterSpacing = 3.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}
