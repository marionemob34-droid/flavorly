package com.jonathan.flavorly.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jonathan.flavorly.data.RecipeRepository
import com.jonathan.flavorly.navigation.Screen
import com.jonathan.flavorly.ui.components.RecipeCard
import com.jonathan.flavorly.ui.theme.*
import com.jonathan.flavorly.viewmodel.FlavorlyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: FlavorlyViewModel
) {
    var query by remember { mutableStateOf("") }
    val results by remember(query) {
        derivedStateOf {
            if (query.isBlank()) RecipeRepository.recipes
            else RecipeRepository.search(query)
        }
    }
    val favorites by viewModel.favorites.collectAsState()
    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current

    LaunchedEffect(Unit) { focusRequester.requestFocus() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FlavorlyBlack)
    ) {
        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = FlavorlyWhite)
            }
            TextField(
                value = query,
                onValueChange = { query = it },
                placeholder = {
                    Text("Search recipes or ingredients...", color = FlavorlyGray)
                },
                modifier = Modifier
                    .weight(1f)
                    .focusRequester(focusRequester),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = FlavorlyCard,
                    unfocusedContainerColor = FlavorlyCard,
                    focusedTextColor = FlavorlyWhite,
                    unfocusedTextColor = FlavorlyWhite,
                    cursorColor = FlavorlyGreenAccent,
                    focusedIndicatorColor = FlavorlyGreenLight,
                    unfocusedIndicatorColor = FlavorlyDivider
                ),
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null, tint = FlavorlyGray)
                },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Default.Close, contentDescription = "Clear", tint = FlavorlyGray)
                        }
                    }
                }
            )
        }

        // Results count
        Text(
            text = if (query.isBlank()) "All recipes" else "${results.size} result${if (results.size != 1) "s" else ""} for \"$query\"",
            style = MaterialTheme.typography.bodyMedium,
            color = FlavorlyGray,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
        )

        if (results.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🔍", style = MaterialTheme.typography.displayLarge)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "No recipes found",
                        style = MaterialTheme.typography.titleMedium,
                        color = FlavorlyGray
                    )
                    Text(
                        text = "Try a different ingredient or name",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FlavorlyGrayDark
                    )
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(results) { recipe ->
                    RecipeCard(
                        recipe = recipe,
                        isFavorite = favorites.contains(recipe.id),
                        onFavoriteToggle = { viewModel.toggleFavorite(recipe.id) },
                        onClick = {
                            navController.navigate(Screen.RecipeDetail.createRoute(recipe.id))
                        }
                    )
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}
