package com.example.features.culture

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CultureHandicraftRepository
import com.example.data.MockCultureHandicraftRepository
import com.example.models.CommunityStory
import com.example.models.CultureCategory
import com.example.models.CultureItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CultureUiState(
  val allCultureItems: List<CultureItem>,
  val communityStories: List<CommunityStory>,
  val searchQuery: String = "",
  val selectedCategory: CultureCategory = CultureCategory.ALL,
  val isRefreshing: Boolean = false,
) {
  val featuredItems: List<CultureItem>
    get() = allCultureItems.filter { it.isFeatured }

  val filteredItems: List<CultureItem>
    get() =
      allCultureItems.filter { item ->
        val matchesCat =
          selectedCategory == CultureCategory.ALL || item.category == selectedCategory
        val matchesQuery =
          searchQuery.isBlank() ||
            item.title.contains(searchQuery, ignoreCase = true) ||
            item.subtitle.contains(searchQuery, ignoreCase = true) ||
            item.location.contains(searchQuery, ignoreCase = true)
        matchesCat && matchesQuery
      }
}

class CultureViewModel(
  private val repository: CultureHandicraftRepository = MockCultureHandicraftRepository,
) : ViewModel() {

  private val searchQuery = MutableStateFlow("")
  private val selectedCategory = MutableStateFlow(CultureCategory.ALL)
  private val isRefreshing = MutableStateFlow(false)

  val uiState: StateFlow<CultureUiState> =
    combine(
        repository.cultureItems,
        repository.communityStories,
        searchQuery,
        selectedCategory,
        isRefreshing,
      ) { items, stories, query, category, refreshing ->
        CultureUiState(
          allCultureItems = items,
          communityStories = stories,
          searchQuery = query,
          selectedCategory = category,
          isRefreshing = refreshing,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue =
          CultureUiState(
            allCultureItems = repository.cultureItems.value,
            communityStories = repository.communityStories.value,
          ),
      )

  fun setSearchQuery(query: String) {
    searchQuery.value = query
  }

  fun selectCategory(category: CultureCategory) {
    selectedCategory.value = category
  }

  fun resetFilters() {
    searchQuery.value = ""
    selectedCategory.value = CultureCategory.ALL
  }

  fun refreshCulture() {
    if (isRefreshing.value) return
    viewModelScope.launch {
      isRefreshing.value = true
      delay(600)
      isRefreshing.value = false
    }
  }

  fun toggleCultureSaved(cultureId: String) = repository.toggleCultureSaved(cultureId)

  fun addCultureReview(cultureId: String, authorName: String, rating: Double, comment: String) {
    repository.addCultureReview(cultureId, authorName, rating, comment)
  }

  fun addCommunityStory(
    title: String,
    authorName: String,
    village: String,
    body: String,
    tag: String,
  ) {
    repository.addCommunityStory(title, authorName, village, body, tag)
  }
}
