package com.example.features.shared

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CultureHandicraftRepository
import com.example.data.EventWorkshopRepository
import com.example.data.FoodRepository
import com.example.data.MockCultureHandicraftRepository
import com.example.data.MockEventWorkshopRepository
import com.example.data.MockFoodRepository
import com.example.data.MockSharedRepository
import com.example.data.SharedRepository
import com.example.models.AppNotification
import com.example.models.CultureItem
import com.example.models.FoodItem
import com.example.models.GoaEvent
import com.example.models.GoaWorkshop
import com.example.models.GoanMapPin
import com.example.models.HandicraftItem
import com.example.models.MapPinCategory
import com.example.models.RecipeItem
import com.example.models.SearchModuleFilter
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SharedUiState(
  val recentSearches: List<String>,
  val notifications: List<AppNotification>,
  val mapPins: List<GoanMapPin>,
  val foodItems: List<FoodItem>,
  val recipes: List<RecipeItem>,
  val cultureItems: List<CultureItem>,
  val handicraftItems: List<HandicraftItem>,
  val events: List<GoaEvent>,
  val workshops: List<GoaWorkshop>,
  val searchQuery: String = "",
  val selectedSearchFilter: SearchModuleFilter = SearchModuleFilter.ALL,
  val selectedMapCategory: MapPinCategory = MapPinCategory.ALL,
  val nearMeOnly: Boolean = false,
  val selectedPinId: String? = null,
  val isRefreshing: Boolean = false,
) {
  val unreadNotificationCount: Int
    get() = notifications.count { !it.isRead }

  // Search results grouped by module
  private fun matches(vararg fields: String): Boolean {
    if (searchQuery.isBlank()) return true
    return fields.any { it.contains(searchQuery, ignoreCase = true) }
  }

  val matchedFood: List<FoodItem>
    get() =
      if (selectedSearchFilter != SearchModuleFilter.ALL && selectedSearchFilter != SearchModuleFilter.FOOD) {
        emptyList()
      } else {
        foodItems.filter {
          matches(it.name, it.vendorName, it.location, it.category.label, it.description)
        }
      }

  val matchedRecipes: List<RecipeItem>
    get() =
      if (selectedSearchFilter != SearchModuleFilter.ALL && selectedSearchFilter != SearchModuleFilter.RECIPES) {
        emptyList()
      } else {
        recipes.filter { matches(it.title, it.authorName, it.description) }
      }

  val matchedCulture: List<CultureItem>
    get() =
      if (selectedSearchFilter != SearchModuleFilter.ALL && selectedSearchFilter != SearchModuleFilter.CULTURE) {
        emptyList()
      } else {
        cultureItems.filter {
          matches(it.title, it.subtitle, it.location, it.category.label)
        }
      }

  val matchedHandicrafts: List<HandicraftItem>
    get() =
      if (selectedSearchFilter != SearchModuleFilter.ALL && selectedSearchFilter != SearchModuleFilter.HANDICRAFTS) {
        emptyList()
      } else {
        handicraftItems.filter {
          matches(it.name, it.artisan.name, it.location, it.category.label)
        }
      }

  val matchedEvents: List<GoaEvent>
    get() =
      if (selectedSearchFilter != SearchModuleFilter.ALL && selectedSearchFilter != SearchModuleFilter.EVENTS) {
        emptyList()
      } else {
        events.filter {
          matches(it.title, it.venue, it.village, it.category.label, it.description)
        }
      }

  val matchedWorkshops: List<GoaWorkshop>
    get() =
      if (selectedSearchFilter != SearchModuleFilter.ALL && selectedSearchFilter != SearchModuleFilter.WORKSHOPS) {
        emptyList()
      } else {
        workshops.filter {
          matches(it.title, it.host, it.place, it.category.label)
        }
      }

  val hasAnySearchResults: Boolean
    get() =
      matchedFood.isNotEmpty() ||
        matchedRecipes.isNotEmpty() ||
        matchedCulture.isNotEmpty() ||
        matchedHandicrafts.isNotEmpty() ||
        matchedEvents.isNotEmpty() ||
        matchedWorkshops.isNotEmpty()

  // Map filtering
  val filteredMapPins: List<GoanMapPin>
    get() =
      mapPins.filter { pin ->
        val matchesCategory =
          selectedMapCategory == MapPinCategory.ALL || pin.category == selectedMapCategory
        val matchesNear = !nearMeOnly || pin.isNearPanaji
        matchesCategory && matchesNear
      }

  val selectedMapPin: GoanMapPin?
    get() =
      filteredMapPins.firstOrNull { it.id == selectedPinId } ?: filteredMapPins.firstOrNull()

  // Unified Saved items across modules
  val savedFood: List<FoodItem>
    get() = foodItems.filter { it.isSaved }

  val savedRecipes: List<RecipeItem>
    get() = recipes.filter { it.isSaved }

  val savedCulture: List<CultureItem>
    get() = cultureItems.filter { it.isSaved }

  val savedHandicrafts: List<HandicraftItem>
    get() = handicraftItems.filter { it.isSaved }

  val savedEvents: List<GoaEvent>
    get() = events.filter { it.isSaved }

  val savedWorkshops: List<GoaWorkshop>
    get() = workshops.filter { it.isSaved }

  val totalSavedCount: Int
    get() =
      savedFood.size +
        savedRecipes.size +
        savedCulture.size +
        savedHandicrafts.size +
        savedEvents.size +
        savedWorkshops.size
}

class SharedViewModel(
  private val sharedRepository: SharedRepository = MockSharedRepository,
  private val foodRepository: FoodRepository = MockFoodRepository,
  private val cultureRepository: CultureHandicraftRepository = MockCultureHandicraftRepository,
  private val eventRepository: EventWorkshopRepository = MockEventWorkshopRepository,
) : ViewModel() {

  private val searchQuery = MutableStateFlow("")
  private val selectedSearchFilter = MutableStateFlow(SearchModuleFilter.ALL)
  private val selectedMapCategory = MutableStateFlow(MapPinCategory.ALL)
  private val nearMeOnly = MutableStateFlow(false)
  private val selectedPinId = MutableStateFlow<String?>("pin_1")
  private val isRefreshing = MutableStateFlow(false)

  val uiState: StateFlow<SharedUiState> =
    combine(
        sharedRepository.recentSearches,
        sharedRepository.notifications,
        foodRepository.foodItems,
        foodRepository.recipes,
        cultureRepository.cultureItems,
        cultureRepository.handicraftItems,
        eventRepository.events,
        eventRepository.workshops,
        searchQuery,
        selectedSearchFilter,
        selectedMapCategory,
        nearMeOnly,
        selectedPinId,
        isRefreshing,
      ) { values ->
        @Suppress("UNCHECKED_CAST")
        SharedUiState(
          recentSearches = values[0] as List<String>,
          notifications = values[1] as List<AppNotification>,
          mapPins = sharedRepository.mapPins,
          foodItems = values[2] as List<FoodItem>,
          recipes = values[3] as List<RecipeItem>,
          cultureItems = values[4] as List<CultureItem>,
          handicraftItems = values[5] as List<HandicraftItem>,
          events = values[6] as List<GoaEvent>,
          workshops = values[7] as List<GoaWorkshop>,
          searchQuery = values[8] as String,
          selectedSearchFilter = values[9] as SearchModuleFilter,
          selectedMapCategory = values[10] as MapPinCategory,
          nearMeOnly = values[11] as Boolean,
          selectedPinId = values[12] as String?,
          isRefreshing = values[13] as Boolean,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue =
          SharedUiState(
            recentSearches = sharedRepository.recentSearches.value,
            notifications = sharedRepository.notifications.value,
            mapPins = sharedRepository.mapPins,
            foodItems = foodRepository.foodItems.value,
            recipes = foodRepository.recipes.value,
            cultureItems = cultureRepository.cultureItems.value,
            handicraftItems = cultureRepository.handicraftItems.value,
            events = eventRepository.events.value,
            workshops = eventRepository.workshops.value,
          ),
      )

  fun setSearchQuery(query: String) {
    searchQuery.value = query
  }

  fun submitSearch(query: String = searchQuery.value) {
    sharedRepository.addRecentSearch(query)
  }

  fun applyRecentSearch(query: String) {
    searchQuery.value = query
    sharedRepository.addRecentSearch(query)
  }

  fun removeRecentSearch(query: String) = sharedRepository.removeRecentSearch(query)

  fun clearRecentSearches() = sharedRepository.clearRecentSearches()

  fun selectSearchFilter(filter: SearchModuleFilter) {
    selectedSearchFilter.value = filter
  }

  fun resetSearch() {
    searchQuery.value = ""
    selectedSearchFilter.value = SearchModuleFilter.ALL
  }

  fun selectMapCategory(category: MapPinCategory) {
    selectedMapCategory.value = category
    val firstMatching =
      sharedRepository.mapPins.firstOrNull {
        (category == MapPinCategory.ALL || it.category == category) &&
          (!nearMeOnly.value || it.isNearPanaji)
      }
    selectedPinId.value = firstMatching?.id
  }

  fun toggleNearMe(): Boolean {
    val next = !nearMeOnly.value
    nearMeOnly.value = next
    val firstMatching =
      sharedRepository.mapPins.firstOrNull {
        (selectedMapCategory.value == MapPinCategory.ALL ||
          it.category == selectedMapCategory.value) &&
          (!next || it.isNearPanaji)
      }
    selectedPinId.value = firstMatching?.id
    return next
  }

  fun selectMapPin(pinId: String) {
    selectedPinId.value = pinId
  }

  fun markNotificationRead(notificationId: String) =
    sharedRepository.markNotificationRead(notificationId)

  fun markAllNotificationsRead() = sharedRepository.markAllNotificationsRead()

  fun refreshNotifications() {
    if (isRefreshing.value) return
    viewModelScope.launch {
      isRefreshing.value = true
      delay(500)
      isRefreshing.value = false
    }
  }

  fun toggleFoodSaved(id: String) = foodRepository.toggleFoodSaved(id)

  fun toggleRecipeSaved(id: String) = foodRepository.toggleRecipeSaved(id)

  fun toggleCultureSaved(id: String) = cultureRepository.toggleCultureSaved(id)

  fun toggleHandicraftSaved(id: String) = cultureRepository.toggleHandicraftSaved(id)

  fun toggleEventSaved(id: String) = eventRepository.toggleEventSaved(id)

  fun toggleWorkshopSaved(id: String) = eventRepository.toggleWorkshopSaved(id)
}
