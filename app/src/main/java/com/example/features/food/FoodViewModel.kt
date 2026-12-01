package com.example.features.food

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.FoodRepository
import com.example.data.MockFoodRepository
import com.example.models.FoodCategory
import com.example.models.FoodItem
import com.example.models.FoodPriceFilter
import com.example.models.FoodRatingFilter
import com.example.models.RecipeItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class FoodUiState(
  val allFoodItems: List<FoodItem>,
  val recipes: List<RecipeItem>,
  val searchQuery: String = "",
  val selectedCategory: FoodCategory = FoodCategory.ALL,
  val priceFilter: FoodPriceFilter = FoodPriceFilter.ALL,
  val ratingFilter: FoodRatingFilter = FoodRatingFilter.ALL,
  val isGridView: Boolean = false,
  val isRefreshing: Boolean = false,
) {
  val activeFilterCount: Int
    get() =
      (if (priceFilter != FoodPriceFilter.ALL) 1 else 0) +
        (if (ratingFilter != FoodRatingFilter.ALL) 1 else 0)

  val filteredFoodItems: List<FoodItem>
    get() =
      allFoodItems.filter { item ->
        val matchesCategory =
          selectedCategory == FoodCategory.ALL || item.category == selectedCategory
        val matchesQuery =
          searchQuery.isBlank() ||
            item.name.contains(searchQuery, ignoreCase = true) ||
            item.vendorName.contains(searchQuery, ignoreCase = true) ||
            item.location.contains(searchQuery, ignoreCase = true)
        val matchesRating = item.rating >= ratingFilter.minRating
        val matchesPrice =
          when (priceFilter) {
            FoodPriceFilter.ALL -> true
            FoodPriceFilter.UNDER_250 -> item.priceInr < 250
            FoodPriceFilter.RANGE_250_500 -> item.priceInr in 250..500
            FoodPriceFilter.OVER_500 -> item.priceInr > 500
          }
        matchesCategory && matchesQuery && matchesRating && matchesPrice
      }
}

class FoodViewModel(
  private val repository: FoodRepository = MockFoodRepository,
) : ViewModel() {

  private val searchQuery = MutableStateFlow("")
  private val selectedCategory = MutableStateFlow(FoodCategory.ALL)
  private val priceFilter = MutableStateFlow(FoodPriceFilter.ALL)
  private val ratingFilter = MutableStateFlow(FoodRatingFilter.ALL)
  private val isGridView = MutableStateFlow(false)
  private val isRefreshing = MutableStateFlow(false)

  val uiState: StateFlow<FoodUiState> =
    combine(
        repository.foodItems,
        repository.recipes,
        searchQuery,
        selectedCategory,
        priceFilter,
        ratingFilter,
        isGridView,
        isRefreshing,
      ) { values ->
        @Suppress("UNCHECKED_CAST")
        FoodUiState(
          allFoodItems = values[0] as List<FoodItem>,
          recipes = values[1] as List<RecipeItem>,
          searchQuery = values[2] as String,
          selectedCategory = values[3] as FoodCategory,
          priceFilter = values[4] as FoodPriceFilter,
          ratingFilter = values[5] as FoodRatingFilter,
          isGridView = values[6] as Boolean,
          isRefreshing = values[7] as Boolean,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue =
          FoodUiState(
            allFoodItems = repository.foodItems.value,
            recipes = repository.recipes.value,
          ),
      )

  fun setSearchQuery(query: String) {
    searchQuery.value = query
  }

  fun selectCategory(category: FoodCategory) {
    selectedCategory.value = category
  }

  fun applyFilters(price: FoodPriceFilter, rating: FoodRatingFilter) {
    priceFilter.value = price
    ratingFilter.value = rating
  }

  fun resetFilters() {
    searchQuery.value = ""
    selectedCategory.value = FoodCategory.ALL
    priceFilter.value = FoodPriceFilter.ALL
    ratingFilter.value = FoodRatingFilter.ALL
  }

  fun toggleGridView() {
    isGridView.value = !isGridView.value
  }

  fun refreshFood() {
    if (isRefreshing.value) return
    viewModelScope.launch {
      isRefreshing.value = true
      delay(600)
      isRefreshing.value = false
    }
  }

  fun toggleFoodSaved(foodId: String) = repository.toggleFoodSaved(foodId)

  fun addFoodReview(foodId: String, authorName: String, rating: Double, comment: String) {
    repository.addFoodReview(foodId, authorName, rating, comment)
  }

  fun toggleRecipeSaved(recipeId: String) = repository.toggleRecipeSaved(recipeId)

  fun toggleRecipeTried(recipeId: String) = repository.toggleRecipeTried(recipeId)

  fun getFoodById(foodId: String): FoodItem? =
    uiState.value.allFoodItems.firstOrNull { it.id == foodId }

  fun getRecipeById(recipeId: String): RecipeItem? =
    uiState.value.recipes.firstOrNull { it.id == recipeId }
}
