package com.example.features.events

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.EventWorkshopRepository
import com.example.data.MockEventWorkshopRepository
import com.example.models.EventCategory
import com.example.models.GoaEvent
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class EventsUiState(
  val allEvents: List<GoaEvent>,
  val searchQuery: String = "",
  val selectedCategory: EventCategory = EventCategory.ALL,
  val isCalendarView: Boolean = false,
  val selectedDayOfMonth: Int? = null,
  val isRefreshing: Boolean = false,
) {
  val upcomingEvents: List<GoaEvent>
    get() = allEvents.filter { it.isUpcomingHighlight }

  val eventDaysInMarch: Set<Int>
    get() =
      allEvents
        .filter { it.monthLabel.startsWith("March", ignoreCase = true) }
        .map { it.dayOfMonth }
        .toSet()

  val filteredEvents: List<GoaEvent>
    get() =
      allEvents.filter { evt ->
        val matchesCategory =
          selectedCategory == EventCategory.ALL || evt.category == selectedCategory
        val matchesQuery =
          searchQuery.isBlank() ||
            evt.title.contains(searchQuery, ignoreCase = true) ||
            evt.venue.contains(searchQuery, ignoreCase = true) ||
            evt.village.contains(searchQuery, ignoreCase = true) ||
            evt.description.contains(searchQuery, ignoreCase = true)
        val matchesDate =
          !isCalendarView ||
            selectedDayOfMonth == null ||
            (evt.monthLabel.startsWith("March", ignoreCase = true) &&
              evt.dayOfMonth == selectedDayOfMonth)
        matchesCategory && matchesQuery && matchesDate
      }
}

class EventsViewModel(
  private val repository: EventWorkshopRepository = MockEventWorkshopRepository,
) : ViewModel() {

  private val searchQuery = MutableStateFlow("")
  private val selectedCategory = MutableStateFlow(EventCategory.ALL)
  private val isCalendarView = MutableStateFlow(false)
  private val selectedDayOfMonth = MutableStateFlow<Int?>(null)
  private val isRefreshing = MutableStateFlow(false)

  val uiState: StateFlow<EventsUiState> =
    combine(
        repository.events,
        searchQuery,
        selectedCategory,
        isCalendarView,
        selectedDayOfMonth,
        isRefreshing,
      ) { values ->
        @Suppress("UNCHECKED_CAST")
        val events = values[0] as List<GoaEvent>
        val query = values[1] as String
        val category = values[2] as EventCategory
        val calendar = values[3] as Boolean
        val selectedDay = values[4] as Int?
        val refreshing = values[5] as Boolean
        EventsUiState(
          allEvents = events,
          searchQuery = query,
          selectedCategory = category,
          isCalendarView = calendar,
          selectedDayOfMonth = selectedDay,
          isRefreshing = refreshing,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = EventsUiState(allEvents = repository.events.value),
      )

  fun setSearchQuery(query: String) {
    searchQuery.value = query
  }

  fun selectCategory(category: EventCategory) {
    selectedCategory.value = category
  }

  fun toggleCalendarView() {
    val next = !isCalendarView.value
    isCalendarView.value = next
    if (!next) selectedDayOfMonth.value = null
  }

  fun selectDayOfMonth(day: Int?) {
    selectedDayOfMonth.value = if (selectedDayOfMonth.value == day) null else day
  }

  fun resetFilters() {
    searchQuery.value = ""
    selectedCategory.value = EventCategory.ALL
    selectedDayOfMonth.value = null
  }

  fun refreshEvents() {
    if (isRefreshing.value) return
    viewModelScope.launch {
      isRefreshing.value = true
      delay(600)
      isRefreshing.value = false
    }
  }

  fun toggleEventReminder(eventId: String): Boolean = repository.toggleEventReminder(eventId)

  fun toggleEventSaved(eventId: String) = repository.toggleEventSaved(eventId)

  fun addEventReview(eventId: String, authorName: String, rating: Double, comment: String) {
    repository.addEventReview(eventId, authorName, rating, comment)
  }
}
