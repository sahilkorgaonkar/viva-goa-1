package com.example.models

import androidx.annotation.DrawableRes

enum class FoodCategory(val label: String) {
  ALL("All"),
  SEAFOOD("Seafood"),
  VEG("Veg"),
  SWEETS("Sweets"),
  SNACKS("Snacks"),
  DRINKS("Drinks"),
  STREET_FOOD("Street Food"),
}

enum class FoodPriceFilter(val label: String) {
  ALL("All Prices"),
  UNDER_250("Under ₹250"),
  RANGE_250_500("₹250 – ₹500"),
  OVER_500("₹500+"),
}

enum class FoodRatingFilter(val label: String, val minRating: Double) {
  ALL("All Ratings", 0.0),
  FOUR_FIVE("4.5+ ★", 4.5),
  FOUR_EIGHT("4.8+ ★", 4.8),
}

data class FoodReview(
  val id: String,
  val authorName: String,
  val dateLabel: String,
  val rating: Double,
  val comment: String,
)

data class FoodItem(
  val id: String,
  val name: String,
  val category: FoodCategory,
  val priceInr: Int,
  val rating: Double,
  val reviewCount: Int,
  val vendorName: String,
  val location: String,
  val landmark: String,
  val description: String,
  val drawableList: List<Int>,
  val recipeId: String? = null,
  val isSaved: Boolean = false,
  val reviews: List<FoodReview> = emptyList(),
)

data class RecipeIngredient(
  val id: String,
  val name: String,
  val quantity: String,
)

data class RecipeStep(
  val stepNumber: Int,
  val title: String,
  val instruction: String,
)

data class RecipeItem(
  val id: String,
  val title: String,
  val authorName: String,
  val authorHandle: String,
  val rating: Double,
  val reviewCount: Int,
  val prepTime: String,
  val cookTime: String,
  val servings: String,
  @DrawableRes val drawableRes: Int,
  val description: String,
  val ingredients: List<RecipeIngredient>,
  val steps: List<RecipeStep>,
  val isSaved: Boolean = false,
  val hasTried: Boolean = false,
  val triedCount: Int = 0,
)
