package com.example.data

import com.example.R
import com.example.models.FoodCategory
import com.example.models.FoodItem
import com.example.models.FoodReview
import com.example.models.RecipeIngredient
import com.example.models.RecipeItem
import com.example.models.RecipeStep
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

object MockFoodRepository : FoodRepository {

  private val initialFoodItems =
    listOf(
      FoodItem(
        id = "food_fish_curry",
        name = "Goan Fish Curry Rice",
        category = FoodCategory.SEAFOOD,
        priceInr = 280,
        rating = 4.9,
        reviewCount = 148,
        vendorName = "Ritz Classic & Home Kitchens",
        location = "Panaji, North Goa",
        landmark = "Near Municipal Market, Fontainhas Edge",
        description =
          "Goa's beloved xitt-kodi: velvety stone-ground coconut, Kashmiri chillies, turmeric, and tangy kokum simmered with fresh kingfish and served alongside steaming ukdem red rice.",
        drawableList =
          listOf(
            R.drawable.img_onboard_local_1795513750878,
            R.drawable.img_onboard_discover_1795513749413,
            R.drawable.img_splash_sunset_1795513749378,
          ),
        recipeId = "recipe_fish_curry",
        isSaved = true,
        reviews =
          listOf(
            FoodReview(
              id = "fr_1",
              authorName = "Maria Fernandes",
              dateLabel = "2 days ago",
              rating = 5.0,
              comment = "Silky coconut gravy with bright kokum tang and super fresh kingfish.",
            ),
            FoodReview(
              id = "fr_2",
              authorName = "Carlos Dias",
              dateLabel = "1 week ago",
              rating = 4.5,
              comment = "Authentic clay-pot flavour. The red boiled rice portion is generous.",
            ),
          ),
      ),
      FoodItem(
        id = "food_bebinca",
        name = "Traditional 7-Layer Bebinca",
        category = FoodCategory.SWEETS,
        priceInr = 420,
        rating = 4.8,
        reviewCount = 120,
        vendorName = "Confeitaria 31 de Janeiro",
        location = "Fontainhas, Panaji",
        landmark = "31st January Road Heritage Bakery",
        description =
          "Rich layered Goan pudding crafted from fresh coconut milk, pure palm jaggery, nutmeg, and clarified butter—baked layer by golden layer for warm caramel aroma.",
        drawableList =
          listOf(
            R.drawable.img_onboard_local_1795513750878,
            R.drawable.img_onboard_culture_1795513749376,
          ),
        recipeId = "recipe_bebinca",
        isSaved = true,
        reviews =
          listOf(
            FoodReview(
              id = "fr_3",
              authorName = "Anita",
              dateLabel = "4 days ago",
              rating = 5.0,
              comment = "Melt-in-the-mouth layers with subtle nutmeg warmth.",
            )
          ),
      ),
      FoodItem(
        id = "food_sorpotel",
        name = "Goan Pork Sorpotel",
        category = FoodCategory.SNACKS,
        priceInr = 360,
        rating = 4.9,
        reviewCount = 96,
        vendorName = "Chef Lorna's Heritage Table",
        location = "Mapusa, North Goa",
        landmark = "Opposite Mapusa Municipal Garden",
        description =
          "Festive spiced Goan delicacy slow-cooked with roasted spices, garlic, toddy vinegar, and tamarind—paired best with soft steamed sannas.",
        drawableList =
          listOf(
            R.drawable.img_onboard_culture_1795513749376,
            R.drawable.img_onboard_local_1795513750878,
          ),
        recipeId = "recipe_sorpotel",
        isSaved = false,
        reviews =
          listOf(
            FoodReview(
              id = "fr_4",
              authorName = "Carlos Dias",
              dateLabel = "5 days ago",
              rating = 5.0,
              comment = "Even better the next day! Authentic toddy vinegar balance.",
            )
          ),
      ),
      FoodItem(
        id = "food_xacuti",
        name = "Roasted Spice Chicken Xacuti",
        category = FoodCategory.SNACKS,
        priceInr = 340,
        rating = 4.7,
        reviewCount = 84,
        vendorName = "Viva Tiswadi Kitchen",
        location = "Old Goa, Tiswadi",
        landmark = "Near Se Cathedral Avenue",
        description =
          "Complex roasted coconut and poppy-seed masala enriched with star anise, cloves, and nutmeg—served hot with crisp crusty Goan poee.",
        drawableList =
          listOf(
            R.drawable.img_onboard_local_1795513750878,
            R.drawable.img_onboard_discover_1795513749413,
          ),
        recipeId = "recipe_xacuti",
        isSaved = false,
        reviews =
          listOf(
            FoodReview(
              id = "fr_5",
              authorName = "Maria Fernandes",
              dateLabel = "6 days ago",
              rating = 4.5,
              comment = "Deep toasted coconut depth and warming whole spices.",
            )
          ),
      ),
      FoodItem(
        id = "food_prawn_balchao",
        name = "Prawn Balchão",
        category = FoodCategory.SEAFOOD,
        priceInr = 520,
        rating = 4.8,
        reviewCount = 72,
        vendorName = "Benaulim Coastal Pantry",
        location = "Benaulim, South Goa",
        landmark = "Maria Hall Crossroad",
        description =
          "Fiery, tangy pickled coastal prawns simmered in caramelized onions, Kashmiri chilli paste, ginger, and aged coconut toddy vinegar.",
        drawableList =
          listOf(
            R.drawable.img_splash_sunset_1795513749378,
            R.drawable.img_onboard_local_1795513750878,
          ),
        recipeId = "recipe_balchao",
        isSaved = false,
        reviews =
          listOf(
            FoodReview(
              id = "fr_6",
              authorName = "Anita",
              dateLabel = "1 week ago",
              rating = 5.0,
              comment = "Packs a delicious punch with plain rice and papad.",
            )
          ),
      ),
      FoodItem(
        id = "food_feni",
        name = "Single-Orchard Cashew Feni",
        category = FoodCategory.DRINKS,
        priceInr = 650,
        rating = 4.9,
        reviewCount = 110,
        vendorName = "Cazulo Heritage Distillery",
        location = "Cansaulim, South Goa",
        landmark = "Traditional Copper-Pot Still House",
        description =
          "Small-batch Geographical Indication (GI) heritage cashew apple spirit distilled in earthen bhann pots—fruity, earthy, and best enjoyed with Limca & green chilli.",
        drawableList =
          listOf(
            R.drawable.img_onboard_discover_1795513749413,
            R.drawable.img_onboard_culture_1795513749376,
          ),
        recipeId = null,
        isSaved = false,
        reviews =
          listOf(
            FoodReview(
              id = "fr_7",
              authorName = "Carlos Dias",
              dateLabel = "3 days ago",
              rating = 5.0,
              comment = "Pure orchard aroma, crisp finish, and rich Goan heritage.",
            )
          ),
      ),
      FoodItem(
        id = "food_khatkhate",
        name = "Festive Goan Khatkhate",
        category = FoodCategory.VEG,
        priceInr = 210,
        rating = 4.7,
        reviewCount = 58,
        vendorName = "Saraswat Home Kitchen",
        location = "Ponda, Goa",
        landmark = "Near Shanta Durga Temple Road",
        description =
          "Wholesome Saraswat vegetarian stew bursting with seasonal root vegetables, drumsticks, tirphal (Sichuan-like Konkan berry), and fresh coconut.",
        drawableList =
          listOf(
            R.drawable.img_onboard_local_1795513750878,
            R.drawable.img_onboard_discover_1795513749413,
          ),
        recipeId = null,
        isSaved = false,
        reviews =
          listOf(
            FoodReview(
              id = "fr_8",
              authorName = "Anita",
              dateLabel = "1 week ago",
              rating = 4.5,
              comment = "The tirphal aroma makes this taste just like Ganesh Chaturthi lunch!",
            )
          ),
      ),
      FoodItem(
        id = "food_ros_omelette",
        name = "Evening Gaddo Ros Omelette",
        category = FoodCategory.STREET_FOOD,
        priceInr = 120,
        rating = 4.8,
        reviewCount = 195,
        vendorName = "Miramar Evening Gaddo",
        location = "Miramar, Panaji",
        landmark = "Near Miramar Circle",
        description =
          "Iconic Goan street food—fluffy spiced omelette drowned in ladles of aromatic xacuti gravy, topped with crunchy onions, coriander, lime, and warm pao.",
        drawableList =
          listOf(
            R.drawable.img_onboard_discover_1795513749413,
            R.drawable.img_onboard_local_1795513750878,
          ),
        recipeId = null,
        isSaved = true,
        reviews =
          listOf(
            FoodReview(
              id = "fr_9",
              authorName = "Maria Fernandes",
              dateLabel = "Yesterday",
              rating = 5.0,
              comment = "Best late-evening comfort food in Panaji with hot crisp pao!",
            )
          ),
      ),
    )

  private val initialRecipes =
    listOf(
      RecipeItem(
        id = "recipe_fish_curry",
        title = "Goan Fish Curry Rice (Xitt Kodi)",
        authorName = "Chef Lorna",
        authorHandle = "@chef.lorna",
        rating = 4.9,
        reviewCount = 148,
        prepTime = "20 mins",
        cookTime = "25 mins",
        servings = "4 servings",
        drawableRes = R.drawable.img_onboard_local_1795513750878,
        description =
          "An heirloom everyday curry balancing freshly grated coconut, smoky Kashmiri chillies, and sour kokum petals.",
        ingredients =
          listOf(
            RecipeIngredient("ing_1", "Fresh kingfish (vison) steaks", "500 g"),
            RecipeIngredient("ing_2", "Freshly grated coconut", "1.5 cups"),
            RecipeIngredient("ing_3", "Dried Kashmiri red chillies", "6 whole"),
            RecipeIngredient("ing_4", "Coriander seeds", "1.5 tbsp"),
            RecipeIngredient("ing_5", "Kokum petals (amsol)", "5–6 petals"),
            RecipeIngredient("ing_6", "Turmeric powder & tirphal", "1/2 tsp + 4 berries"),
            RecipeIngredient("ing_7", "Slit green chillies & sliced onion", "2 chillies + 1 small"),
          ),
        steps =
          listOf(
            RecipeStep(
              1,
              "Marinate the Fish",
              "Gently rub kingfish steaks with sea salt and turmeric; rest for 15 minutes while preparing the coconut paste.",
            ),
            RecipeStep(
              2,
              "Grind the Velvety Masala",
              "Blend grated coconut, Kashmiri chillies, coriander seeds, turmeric, and a small ball of tamarind with warm water until silky smooth.",
            ),
            RecipeStep(
              3,
              "Simmer in a Clay Pot",
              "Bring the coconut gravy to a gentle simmer in an earthen handi with sliced onions, slit green chillies, and crushed tirphal berries.",
            ),
            RecipeStep(
              4,
              "Poach Fish & Finish with Kokum",
              "Slide the marinated fish into the simmering curry, add kokum petals, and cook 6–7 minutes without stirring harshly. Serve with steamed ukdem red rice.",
            ),
          ),
        isSaved = true,
        hasTried = false,
        triedCount = 86,
      ),
      RecipeItem(
        id = "recipe_bebinca",
        title = "Traditional 7-Layer Bebinca",
        authorName = "Maria Fernandes",
        authorHandle = "@maria.panaji",
        rating = 4.8,
        reviewCount = 120,
        prepTime = "30 mins",
        cookTime = "1 hr 15 mins",
        servings = "8 slices",
        drawableRes = R.drawable.img_onboard_culture_1795513749376,
        description =
          "Goa's queen of desserts—patiently grilled layer by layer with thick coconut milk, egg yolks, sugar, and warm nutmeg.",
        ingredients =
          listOf(
            RecipeIngredient("b_1", "Thick first-press coconut milk", "2.5 cups"),
            RecipeIngredient("b_2", "Egg yolks (farm fresh)", "10 yolks"),
            RecipeIngredient("b_3", "Refined flour (maida)", "1.5 cups"),
            RecipeIngredient("b_4", "Fine cane sugar or jaggery", "1.75 cups"),
            RecipeIngredient("b_5", "Pure ghee (clarified butter)", "1/2 cup"),
            RecipeIngredient("b_6", "Freshly grated nutmeg", "1 tsp"),
          ),
        steps =
          listOf(
            RecipeStep(
              1,
              "Whisk Silky Batter",
              "Whisk egg yolks and sugar until pale, then fold in coconut milk, flour, and freshly grated nutmeg until completely lump-free.",
            ),
            RecipeStep(
              2,
              "Bake the First Layer",
              "Brush a round baking tin with melted ghee, pour a thin ladle of batter, and grill under top heat until golden brown.",
            ),
            RecipeStep(
              3,
              "Repeat Layer by Layer",
              "Brush each browned layer lightly with ghee before pouring the next ladle of batter, repeating for 7 rich layers.",
            ),
            RecipeStep(
              4,
              "Cool & Slice",
              "Rest 20 minutes before inverting onto a platter and slicing warm wedges.",
            ),
          ),
        isSaved = false,
        hasTried = false,
        triedCount = 64,
      ),
      RecipeItem(
        id = "recipe_sorpotel",
        title = "Goan Pork Sorpotel",
        authorName = "Chef Lorna",
        authorHandle = "@chef.lorna",
        rating = 4.9,
        reviewCount = 96,
        prepTime = "35 mins",
        cookTime = "55 mins",
        servings = "6 servings",
        drawableRes = R.drawable.img_onboard_discover_1795513749413,
        description =
          "Celebration dish steeped in Goan toddy vinegar, roasted Kashmiri spice paste, and aromatic cinnamon-clove warmth.",
        ingredients =
          listOf(
            RecipeIngredient("s_1", "Pork shoulder & belly, diced small", "750 g"),
            RecipeIngredient("s_2", "Goan coconut toddy vinegar", "1/3 cup"),
            RecipeIngredient("s_3", "Kashmiri chillies, cumin & peppercorns", "8 + 1 tsp + 1 tsp"),
            RecipeIngredient("s_4", "Garlic, ginger & cinnamon", "12 cloves + 2 inch + 2 sticks"),
            RecipeIngredient("s_5", "Finely chopped red onions", "3 medium"),
          ),
        steps =
          listOf(
            RecipeStep(
              1,
              "Parboil & Dice",
              "Simmer the pork gently in salted water, cool, and dice cleanly into uniform bite-sized cubes.",
            ),
            RecipeStep(
              2,
              "Grind Vinegar Masala",
              "Grind chillies, cumin, peppercorns, cloves, garlic, and ginger with toddy vinegar instead of water.",
            ),
            RecipeStep(
              3,
              "Slow Simmer",
              "Sauté onions until golden, add diced meat and vinegar masala, and simmer low until glossy and fragrant.",
            ),
          ),
        isSaved = false,
        hasTried = false,
        triedCount = 41,
      ),
      RecipeItem(
        id = "recipe_xacuti",
        title = "Roasted Spice Chicken Xacuti",
        authorName = "Anita",
        authorHandle = "@anita.margao",
        rating = 4.7,
        reviewCount = 84,
        prepTime = "25 mins",
        cookTime = "40 mins",
        servings = "4 servings",
        drawableRes = R.drawable.img_onboard_local_1795513750878,
        description =
          "Deeply toasted coconut, poppy seeds, and whole spices ground into a rich aromatic curry.",
        ingredients =
          listOf(
            RecipeIngredient("x_1", "Bone-in chicken pieces", "800 g"),
            RecipeIngredient("x_2", "Grated coconut (toasted brown)", "1.5 cups"),
            RecipeIngredient("x_3", "Poppy seeds & fennel", "1 tbsp + 1 tsp"),
            RecipeIngredient("x_4", "Star anise, cloves & mace", "2 + 4 + 1 blade"),
          ),
        steps =
          listOf(
            RecipeStep(
              1,
              "Toast Coconut & Spices",
              "Dry-roast grated coconut with poppy seeds, coriander, and whole spices until deep golden brown.",
            ),
            RecipeStep(
              2,
              "Simmer Chicken",
              "Cook marinated chicken with sautéed onions, then stir in the roasted masala paste and simmer 20 minutes.",
            ),
          ),
        isSaved = false,
        hasTried = false,
        triedCount = 39,
      ),
      RecipeItem(
        id = "recipe_balchao",
        title = "Tangy Prawn Balchão",
        authorName = "Maria Fernandes",
        authorHandle = "@maria.panaji",
        rating = 4.8,
        reviewCount = 72,
        prepTime = "20 mins",
        cookTime = "25 mins",
        servings = "4 servings",
        drawableRes = R.drawable.img_splash_sunset_1795513749378,
        description =
          "Coastal pickled prawn relish rich with caramelized onions, vinegar, and fiery red chillies.",
        ingredients =
          listOf(
            RecipeIngredient("p_1", "Cleaned medium prawns", "500 g"),
            RecipeIngredient("p_2", "Toddy vinegar & sugar", "1/3 cup + 1 tsp"),
            RecipeIngredient("p_3", "Finely sliced onions", "3 large"),
            RecipeIngredient("p_4", "Curry leaves & mustard seeds", "1 sprig + 1 tsp"),
          ),
        steps =
          listOf(
            RecipeStep(
              1,
              "Crisp the Prawns",
              "Marinate prawns in turmeric and salt, then sear briefly in warm oil and set aside.",
            ),
            RecipeStep(
              2,
              "Caramelize & Glaze",
              "Slowly brown onions with curry leaves, fold in vinegar-chilli paste, toss prawns back in, and simmer until rich and glossy.",
            ),
          ),
        isSaved = false,
        hasTried = false,
        triedCount = 52,
      ),
    )

  private val _foodItems = MutableStateFlow(initialFoodItems)
  override val foodItems: StateFlow<List<FoodItem>> = _foodItems.asStateFlow()

  private val _recipes = MutableStateFlow(initialRecipes)
  override val recipes: StateFlow<List<RecipeItem>> = _recipes.asStateFlow()

  override fun toggleFoodSaved(foodId: String) {
    _foodItems.update { list ->
      list.map { if (it.id == foodId) it.copy(isSaved = !it.isSaved) else it }
    }
  }

  override fun addFoodReview(foodId: String, authorName: String, rating: Double, comment: String) {
    val clean = comment.trim()
    if (clean.isEmpty()) return
    val newReview =
      FoodReview(
        id = "fr_${UUID.randomUUID()}",
        authorName = authorName,
        dateLabel = "Just now",
        rating = rating,
        comment = clean,
      )
    _foodItems.update { list ->
      list.map { item ->
        if (item.id == foodId) {
          val updatedReviews = listOf(newReview) + item.reviews
          val newCount = item.reviewCount + 1
          val weightedRating = ((item.rating * item.reviewCount) + rating) / newCount
          item.copy(
            reviews = updatedReviews,
            reviewCount = newCount,
            rating = ((weightedRating * 10.0).toInt() / 10.0),
          )
        } else {
          item
        }
      }
    }
  }

  override fun toggleRecipeSaved(recipeId: String) {
    _recipes.update { list ->
      list.map { if (it.id == recipeId) it.copy(isSaved = !it.isSaved) else it }
    }
  }

  override fun toggleRecipeTried(recipeId: String) {
    _recipes.update { list ->
      list.map { recipe ->
        if (recipe.id == recipeId) {
          val nextTried = !recipe.hasTried
          recipe.copy(
            hasTried = nextTried,
            triedCount = (recipe.triedCount + if (nextTried) 1 else -1).coerceAtLeast(0),
          )
        } else {
          recipe
        }
      }
    }
  }
}
