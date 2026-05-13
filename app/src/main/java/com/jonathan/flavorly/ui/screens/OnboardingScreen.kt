package com.jonathan.flavorly.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.jonathan.flavorly.navigation.Screen
import com.jonathan.flavorly.ui.theme.*

private data class OnboardingPage(
    val emoji: String,
    val title: String,
    val subtitle: String
)

@Composable
fun OnboardingScreen(navController: NavController) {

    val pages = listOf(
        OnboardingPage("🥑", "Discover Recipes", "Explore 5 handpicked recipes crafted for every moment of your day."),
        OnboardingPage("⏱️", "Quick & Simple", "Every recipe is short, clear, and doable — even on a busy day."),
        OnboardingPage("❤️", "Save Favourites", "Bookmark the recipes you love and find them instantly anytime.")
    )

    var currentPage by remember { mutableStateOf(0) }

    val infiniteTransition = rememberInfiniteTransition(label = "bg")
    val bgOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(8000, easing = LinearEasing), RepeatMode.Reverse),
        label = "bgOffset"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FlavorlyBlack)
    ) {
        // Subtle gradient orb
        Box(
            modifier = Modifier
                .size(300.dp)
                .offset(x = (-50).dp, y = (bgOffset * 200 - 100).dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(FlavorlyGreenMid.copy(alpha = 0.25f), Color.Transparent)
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(48.dp))

            // Page content
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = pages[currentPage].emoji,
                    fontSize = 96.sp,
                    modifier = Modifier.padding(bottom = 32.dp)
                )
                Text(
                    text = pages[currentPage].title,
                    style = MaterialTheme.typography.displayMedium,
                    color = FlavorlyWhite,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = pages[currentPage].subtitle,
                    style = MaterialTheme.typography.bodyLarge,
                    color = FlavorlyGray,
                    textAlign = TextAlign.Center,
                    lineHeight = 26.sp
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Dots
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 32.dp)
                ) {
                    pages.forEachIndexed { index, _ ->
                        Box(
                            modifier = Modifier
                                .size(if (index == currentPage) 24.dp else 8.dp, 8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    if (index == currentPage) FlavorlyGreenLight
                                    else FlavorlyGrayDark
                                )
                        )
                    }
                }

                // Button
                Button(
                    onClick = {
                        if (currentPage < pages.lastIndex) {
                            currentPage++
                        } else {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Onboarding.route) { inclusive = true }
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = FlavorlyGreenLight,
                        contentColor = FlavorlyBlack
                    )
                ) {
                    Text(
                        text = if (currentPage < pages.lastIndex) "Next" else "Get Started",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }

                if (currentPage < pages.lastIndex) {
                    TextButton(
                        onClick = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Onboarding.route) { inclusive = true }
                            }
                        },
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Text(
                            text = "Skip",
                            color = FlavorlyGray,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.height(48.dp))
                }
            }
        }
    }
}
