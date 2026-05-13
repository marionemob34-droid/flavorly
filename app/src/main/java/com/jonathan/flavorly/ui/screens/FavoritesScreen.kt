package com.jonathan.flavorly.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jonathan.flavorly.data.RecipeRepository
import com.jonathan.flavorly.navigation.Screen
import com.jonathan.flavorly.ui.components.RecipeCard
import com.jonathan.flavorly.ui.theme.*
import com.jonathan.flavorly.viewmodel.FlavorlyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    navController: NavController,
    viewModel: FlavorlyViewModel
) {
    val favorites by viewModel.favorites.collectAsState()
    val favoriteRecipes = RecipeRepository.recipes.filter { favorites.contains(it.id) }

    Scaffold(
        containerColor = FlavorlyBlack,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "My Favourites",
                        style = MaterialTheme.typography.headlineMedium,
                        color = FlavorlyWhite
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = FlavorlyWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = FlavorlyBlack)
            )
        }
    ) { paddingValues ->
        if (favoriteRecipes.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("❤️", style = MaterialTheme.typography.displayLarge)
                    Text(
                        text = "No favourites yet",
                        style = MaterialTheme.typography.headlineMedium,
                        color = FlavorlyWhite
                    )
                    Text(
                        text = "Tap the heart icon on any recipe\nto save it here.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FlavorlyGray,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { navController.navigate(Screen.Home.route) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FlavorlyGreenLight,
                            contentColor = FlavorlyBlack
                        )
                    ) {
                        Text("Browse Recipes", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(
                    start = 20.dp,
                    end = 20.dp,
                    top = paddingValues.calculateTopPadding() + 8.dp,
                    bottom = 32.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = "${favoriteRecipes.size} saved recipe${if (favoriteRecipes.size != 1) "s" else ""}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FlavorlyGray,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
                items(favoriteRecipes) { recipe ->
                    RecipeCard(
                        recipe = recipe,
                        isFavorite = true,
                        onFavoriteToggle = { viewModel.toggleFavorite(recipe.id) },
                        onClick = {
                            navController.navigate(Screen.RecipeDetail.createRoute(recipe.id))
                        }
                    )
                }
            }
        }
    }
}
