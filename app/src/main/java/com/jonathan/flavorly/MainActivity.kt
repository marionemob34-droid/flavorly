package com.jonathan.flavorly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.jonathan.flavorly.navigation.Screen
import com.google.firebase.auth.FirebaseAuth
import com.jonathan.flavorly.ui.screens.*
import com.jonathan.flavorly.ui.theme.FlavorlyBlack
import com.jonathan.flavorly.ui.theme.FlavorlyTheme
import com.jonathan.flavorly.viewmodel.FlavorlyViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlavorlyTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(FlavorlyBlack),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FlavorlyApp()
                }
            }
        }
    }
}

@Composable
fun FlavorlyApp() {
    val navController = rememberNavController()
    val viewModel: FlavorlyViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController = navController, isLoggedIn = FirebaseAuth.getInstance().currentUser != null)
        }

        composable(Screen.Login.route) {
            LoginScreen(navController = navController)
        }

        composable(Screen.SignUp.route) {
            SignUpScreen(navController = navController)
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(navController = navController)
        }

        composable(Screen.Home.route) {
            HomeScreen(navController = navController, viewModel = viewModel)
        }

        composable(Screen.RecipeList.route) {
            RecipeListScreen(navController = navController, viewModel = viewModel)
        }

        composable(
            route = Screen.RecipeDetail.route,
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: return@composable
            RecipeDetailScreen(
                navController = navController,
                recipeId = recipeId,
                viewModel = viewModel
            )
        }

        composable(Screen.Search.route) {
            SearchScreen(navController = navController, viewModel = viewModel)
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen(navController = navController, viewModel = viewModel)
        }
    }
}
