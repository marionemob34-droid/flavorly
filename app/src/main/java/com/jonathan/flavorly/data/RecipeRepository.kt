package com.jonathan.flavorly.data

data class Recipe(
    val id: Int,
    val title: String,
    val emoji: String,
    val category: String,
    val prepTime: String,
    val servings: Int,
    val difficulty: String,
    val description: String,
    val ingredients: List<String>,
    val steps: List<String>,
    val calories: Int
)

object RecipeRepository {

    val recipes = listOf(
        Recipe(
            id = 1,
            title = "Avocado Toast",
            emoji = "🥑",
            category = "Breakfast",
            prepTime = "10 min",
            servings = 1,
            difficulty = "Easy",
            description = "Creamy avocado on crispy sourdough — the ultimate quick breakfast with bold flavour.",
            ingredients = listOf(
                "2 slices sourdough bread",
                "1 ripe avocado",
                "½ lemon, juiced",
                "Salt & black pepper",
                "Red chili flakes",
                "1 egg (optional, poached)"
            ),
            steps = listOf(
                "Toast the sourdough until golden and crisp.",
                "Halve the avocado, remove pit, and scoop flesh into a bowl.",
                "Mash with lemon juice, salt, and pepper to your liking.",
                "Spread generously over the toast.",
                "Top with chili flakes and a poached egg if desired. Serve immediately."
            ),
            calories = 320
        ),
        Recipe(
            id = 2,
            title = "Pasta Aglio e Olio",
            emoji = "🍝",
            category = "Dinner",
            prepTime = "20 min",
            servings = 2,
            difficulty = "Easy",
            description = "A Roman classic — silky spaghetti tossed with golden garlic, olive oil, and chili. Simple perfection.",
            ingredients = listOf(
                "200g spaghetti",
                "5 cloves garlic, thinly sliced",
                "4 tbsp extra virgin olive oil",
                "1 tsp red chili flakes",
                "Handful of parsley, chopped",
                "Salt & parmesan to taste"
            ),
            steps = listOf(
                "Cook spaghetti in heavily salted boiling water until al dente. Reserve ½ cup pasta water.",
                "Warm olive oil in a pan over medium-low heat. Add garlic and cook until just golden — don't burn it.",
                "Add chili flakes, then the drained pasta.",
                "Toss with a splash of pasta water to create a glossy sauce.",
                "Finish with parsley and parmesan. Serve hot."
            ),
            calories = 510
        ),
        Recipe(
            id = 3,
            title = "Banana Smoothie",
            emoji = "🍌",
            category = "Breakfast",
            prepTime = "5 min",
            servings = 1,
            difficulty = "Easy",
            description = "Thick, creamy, and naturally sweet. Ready in 5 minutes — the perfect fuel to start your day.",
            ingredients = listOf(
                "2 ripe bananas",
                "1 cup milk (or oat milk)",
                "2 tbsp peanut butter",
                "1 tbsp honey",
                "½ tsp vanilla extract",
                "Handful of ice cubes"
            ),
            steps = listOf(
                "Peel and break bananas into chunks.",
                "Add all ingredients to a blender.",
                "Blend on high for 45 seconds until completely smooth.",
                "Pour into a chilled glass and serve immediately."
            ),
            calories = 380
        ),
        Recipe(
            id = 4,
            title = "Fluffy Scrambled Eggs",
            emoji = "🍳",
            category = "Breakfast",
            prepTime = "10 min",
            servings = 1,
            difficulty = "Easy",
            description = "Soft, cloud-like scrambled eggs cooked low and slow — the way professionals do it.",
            ingredients = listOf(
                "3 large eggs",
                "1 tbsp butter",
                "2 tbsp milk or cream",
                "Salt & black pepper",
                "Fresh chives, chopped"
            ),
            steps = listOf(
                "Crack eggs into a bowl, add milk, salt, and pepper. Whisk until uniform.",
                "Melt butter in a non-stick pan over the lowest heat setting.",
                "Pour in egg mixture and let it sit for 20 seconds.",
                "Gently fold with a spatula every 20–30 seconds. Do not rush — low and slow is key.",
                "Remove from heat while slightly underdone; residual heat finishes them. Top with chives."
            ),
            calories = 290
        ),
        Recipe(
            id = 5,
            title = "Greek Salad",
            emoji = "🥗",
            category = "Lunch",
            prepTime = "10 min",
            servings = 2,
            difficulty = "Easy",
            description = "Fresh, vibrant, and no cooking required. A Mediterranean classic bursting with colour and flavour.",
            ingredients = listOf(
                "2 large tomatoes, chunked",
                "1 cucumber, chunked",
                "½ red onion, sliced",
                "100g feta cheese, crumbled",
                "½ cup kalamata olives",
                "3 tbsp olive oil",
                "1 tbsp red wine vinegar",
                "1 tsp dried oregano",
                "Salt & pepper"
            ),
            steps = listOf(
                "Combine tomatoes, cucumber, red onion, and olives in a large bowl.",
                "Whisk together olive oil, vinegar, oregano, salt, and pepper in a small bowl.",
                "Pour dressing over the salad and toss gently to coat.",
                "Top with crumbled feta — do not toss after adding feta.",
                "Serve immediately or chill for 10 minutes to let flavours meld."
            ),
            calories = 240
        )
    )

    fun getById(id: Int): Recipe? = recipes.find { it.id == id }

    fun search(query: String): List<Recipe> {
        val q = query.lowercase()
        return recipes.filter {
            it.title.lowercase().contains(q) ||
            it.category.lowercase().contains(q) ||
            it.ingredients.any { ing -> ing.lowercase().contains(q) }
        }
    }
}
