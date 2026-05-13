package com.jonathan.flavorly.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
fun RecipeListScreen(
    navController: NavController,
    viewModel: FlavorlyViewModel
) {
    val favorites by viewModel.favorites.collectAsState()

    Scaffold(
        containerColor = FlavorlyBlack,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "All Recipes",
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
                    text = "${RecipeRepository.recipes.size} recipes found",
                    style = MaterialTheme.typography.bodyMedium,
                    color = FlavorlyGray,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            items(RecipeRepository.recipes) { recipe ->
                RecipeCard(
                    recipe = recipe,
                    isFavorite = favorites.contains(recipe.id),
                    onFavoriteToggle = { viewModel.toggleFavorite(recipe.id) },
                    onClick = {
                        navController.navigate(Screen.RecipeDetail.createRoute(recipe.id))
                    }
                )
            }
        }
    }
}
