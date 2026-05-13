package com.jonathan.flavorly.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.jonathan.flavorly.data.RecipeRepository
import com.jonathan.flavorly.ui.theme.*
import com.jonathan.flavorly.viewmodel.FlavorlyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(
    navController: NavController,
    recipeId: Int,
    viewModel: FlavorlyViewModel
) {
    val recipe = RecipeRepository.getById(recipeId) ?: run {
        navController.popBackStack()
        return
    }
    val favorites by viewModel.favorites.collectAsState()
    val isFavorite = favorites.contains(recipe.id)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(FlavorlyBlack),
        contentPadding = PaddingValues(bottom = 48.dp)
    ) {
        // Hero header
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(FlavorlyGreenMid, FlavorlyGreen, FlavorlyBlack)
                        )
                    )
            ) {
                // Back & favourite buttons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(FlavorlyBlack.copy(alpha = 0.5f))
                    ) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = FlavorlyWhite)
                    }
                    IconButton(
                        onClick = { viewModel.toggleFavorite(recipe.id) },
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(FlavorlyBlack.copy(alpha = 0.5f))
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favourite",
                            tint = if (isFavorite) FlavorlyGreenAccent else FlavorlyWhite
                        )
                    }
                }

                // Big emoji
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = recipe.emoji, fontSize = 100.sp)
                }
            }
        }

        // Title + meta
        item {
            Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp)) {
                Text(
                    text = recipe.category.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = FlavorlyGreenAccent,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = recipe.title,
                    style = MaterialTheme.typography.displayMedium,
                    color = FlavorlyWhite
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = recipe.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = FlavorlyGray,
                    lineHeight = 26.sp
                )
                Spacer(modifier = Modifier.height(20.dp))

                // Stats row
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetaChip("⏱️", recipe.prepTime)
                    MetaChip("🍽️", "${recipe.servings} serving${if (recipe.servings > 1) "s" else ""}")
                    MetaChip("🔥", "${recipe.calories} kcal")
                    MetaChip("📊", recipe.difficulty)
                }
            }
        }

        // Divider
        item {
            Divider(
                color = FlavorlyDivider,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
        }

        // Ingredients
        item {
            Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp)) {
                Text(
                    text = "Ingredients",
                    style = MaterialTheme.typography.headlineMedium,
                    color = FlavorlyWhite,
                    modifier = Modifier.padding(bottom = 14.dp)
                )
                recipe.ingredients.forEach { ingredient ->
                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.padding(vertical = 6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(top = 6.dp)
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(FlavorlyGreenAccent)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = ingredient,
                            style = MaterialTheme.typography.bodyLarge,
                            color = FlavorlyWhite.copy(alpha = 0.9f)
                        )
                    }
                }
            }
        }

        // Divider
        item {
            Divider(
                color = FlavorlyDivider,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
        }

        // Steps
        item {
            Text(
                text = "Steps",
                style = MaterialTheme.typography.headlineMedium,
                color = FlavorlyWhite,
                modifier = Modifier.padding(start = 24.dp, end = 24.dp, top = 20.dp, bottom = 14.dp)
            )
        }

        itemsIndexed(recipe.steps) { index, step ->
            Row(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(FlavorlyGreenLight, FlavorlyGreenMid)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${index + 1}",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = FlavorlyBlack
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Text(
                    text = step,
                    style = MaterialTheme.typography.bodyLarge,
                    color = FlavorlyWhite.copy(alpha = 0.9f),
                    lineHeight = 26.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun MetaChip(icon: String, text: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(FlavorlyCard)
            .padding(horizontal = 10.dp, vertical = 8.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = icon, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = FlavorlyGray
            )
        }
    }
}
