package com.jonathan.flavorly.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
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
import com.jonathan.flavorly.navigation.Screen
import com.jonathan.flavorly.ui.components.RecipeCard
import com.jonathan.flavorly.ui.theme.*
import com.jonathan.flavorly.viewmodel.FlavorlyViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: FlavorlyViewModel
) {
    val favorites by viewModel.favorites.collectAsState()
    val categories = listOf("All", "Breakfast", "Lunch", "Dinner")
    var selectedCategory by remember { mutableStateOf("All") }

    val filteredRecipes = remember(selectedCategory) {
        if (selectedCategory == "All") RecipeRepository.recipes
        else RecipeRepository.recipes.filter { it.category == selectedCategory }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(FlavorlyBlack),
        contentPadding = PaddingValues(bottom = 80.dp)
    ) {
        // Header
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(FlavorlyGreenMid.copy(alpha = 0.6f), FlavorlyBlack)
                        )
                    )
                    .padding(horizontal = 24.dp, vertical = 40.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text(
                                text = "Good morning 👋",
                                style = MaterialTheme.typography.bodyMedium,
                                color = FlavorlyGray
                            )
                            Text(
                                text = "What shall we\ncook today?",
                                style = MaterialTheme.typography.displayMedium,
                                color = FlavorlyWhite
                            )
                        }
                        IconButton(
                            onClick = { navController.navigate(Screen.Favorites.route) },
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(FlavorlyCard)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Favorite,
                                contentDescription = "Favourites",
                                tint = FlavorlyGreenAccent
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Search bar shortcut
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(FlavorlyCard)
                            .clickable { navController.navigate(Screen.Search.route) }
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = FlavorlyGray,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Search recipes, ingredients...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = FlavorlyGray
                        )
                    }
                }
            }
        }

        // Stats row
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard("5", "Recipes", Modifier.weight(1f))
                StatCard("3", "Categories", Modifier.weight(1f))
                StatCard("${favorites.size}", "Saved", Modifier.weight(1f))
            }
        }

        // Category chips
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                items(categories) { cat ->
                    FilterChip(
                        selected = cat == selectedCategory,
                        onClick = { selectedCategory = cat },
                        label = {
                            Text(
                                text = cat,
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = FlavorlyGreenLight,
                            selectedLabelColor = FlavorlyBlack,
                            containerColor = FlavorlyCard,
                            labelColor = FlavorlyGray
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = cat == selectedCategory,
                            borderColor = FlavorlyDivider,
                            selectedBorderColor = Color.Transparent
                        )
                    )
                }
            }
        }

        // Section title
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recipes",
                    style = MaterialTheme.typography.headlineMedium,
                    color = FlavorlyWhite
                )
                TextButton(onClick = { navController.navigate(Screen.RecipeList.route) }) {
                    Text(
                        text = "See all",
                        color = FlavorlyGreenAccent,
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }

        // Recipe cards
        items(filteredRecipes) { recipe ->
            RecipeCard(
                recipe = recipe,
                isFavorite = favorites.contains(recipe.id),
                onFavoriteToggle = { viewModel.toggleFavorite(recipe.id) },
                onClick = {
                    navController.navigate(Screen.RecipeDetail.createRoute(recipe.id))
                },
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp)
            )
        }
    }
}

@Composable
private fun StatCard(value: String, label: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(FlavorlyCard)
            .padding(vertical = 14.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = FlavorlyGreenAccent
                )
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = FlavorlyGray
            )
        }
    }
}
