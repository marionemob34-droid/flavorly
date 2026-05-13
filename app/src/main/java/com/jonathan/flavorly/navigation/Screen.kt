package com.jonathan.flavorly.navigation

sealed class Screen(val route: String) {
    object Splash       : Screen("splash")
    object Login        : Screen("login")
    object SignUp       : Screen("sign_up")
    object Onboarding   : Screen("onboarding")
    object Home       : Screen("home")
    object RecipeList : Screen("recipe_list")
    object RecipeDetail : Screen("recipe_detail/{recipeId}") {
        fun createRoute(recipeId: Int) = "recipe_detail/$recipeId"
    }
    object Search     : Screen("search")
    object Favorites  : Screen("favorites")
}
