package com.example.data

import com.example.models.FoodItem
import com.example.models.RecipeItem
import kotlinx.coroutines.flow.StateFlow

interface FoodRepository {
  val foodItems: StateFlow<List<FoodItem>>
  val recipes: StateFlow<List<RecipeItem>>

  fun toggleFoodSaved(foodId: String)

  fun addFoodReview(foodId: String, authorName: String, rating: Double, comment: String)

  fun toggleRecipeSaved(recipeId: String)

  fun toggleRecipeTried(recipeId: String)
}
