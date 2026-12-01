package com.example.features.handicrafts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CultureHandicraftRepository
import com.example.data.MockCultureHandicraftRepository
import com.example.models.HandicraftCategory
import com.example.models.HandicraftItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class HandicraftsUiState(
  val allCrafts: List<HandicraftItem>,
  val searchQuery: String = "",
  val selectedCategory: HandicraftCategory = HandicraftCategory.ALL,
  val isRefreshing: Boolean = false,
) {
  val filteredCrafts: List<HandicraftItem>
    get() =
      allCrafts.filter { item ->
        val matchesCat =
          selectedCategory == HandicraftCategory.ALL || item.category == selectedCategory
        val matchesQuery =
          searchQuery.isBlank() ||
            item.name.contains(searchQuery, ignoreCase = true) ||
            item.shortDescription.contains(searchQuery, ignoreCase = true) ||
            item.artisan.name.contains(searchQuery, ignoreCase = true) ||
            item.location.contains(searchQuery, ignoreCase = true)
        matchesCat && matchesQuery
      }
}

class HandicraftsViewModel(
  private val repository: CultureHandicraftRepository = MockCultureHandicraftRepository,
) : ViewModel() {

  private val searchQuery = MutableStateFlow("")
  private val selectedCategory = MutableStateFlow(HandicraftCategory.ALL)
  private val isRefreshing = MutableStateFlow(false)

  val uiState: StateFlow<HandicraftsUiState> =
    combine(
        repository.handicraftItems,
        searchQuery,
        selectedCategory,
        isRefreshing,
      ) { crafts, query, category, refreshing ->
        HandicraftsUiState(
          allCrafts = crafts,
          searchQuery = query,
          selectedCategory = category,
          isRefreshing = refreshing,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HandicraftsUiState(allCrafts = repository.handicraftItems.value),
      )

  fun setSearchQuery(query: String) {
    searchQuery.value = query
  }

  fun selectCategory(category: HandicraftCategory) {
    selectedCategory.value = category
  }

  fun resetFilters() {
    searchQuery.value = ""
    selectedCategory.value = HandicraftCategory.ALL
  }

  fun refreshCrafts() {
    if (isRefreshing.value) return
    viewModelScope.launch {
      isRefreshing.value = true
      delay(600)
      isRefreshing.value = false
    }
  }

  fun toggleHandicraftSaved(craftId: String) = repository.toggleHandicraftSaved(craftId)

  fun addHandicraftReview(craftId: String, authorName: String, rating: Double, comment: String) {
    repository.addHandicraftReview(craftId, authorName, rating, comment)
  }
}
