package com.example.features.events

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.EventWorkshopRepository
import com.example.data.MockEventWorkshopRepository
import com.example.models.GoaWorkshop
import com.example.models.WorkshopBooking
import com.example.models.WorkshopCategory
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class WorkshopsUiState(
  val allWorkshops: List<GoaWorkshop>,
  val bookings: List<WorkshopBooking>,
  val searchQuery: String = "",
  val selectedCategory: WorkshopCategory = WorkshopCategory.ALL,
  val isRefreshing: Boolean = false,
) {
  val bookedWorkshopIds: Set<String>
    get() = bookings.map { it.workshopId }.toSet()

  val filteredWorkshops: List<GoaWorkshop>
    get() =
      allWorkshops.filter { ws ->
        val matchesCategory =
          selectedCategory == WorkshopCategory.ALL || ws.category == selectedCategory
        val matchesQuery =
          searchQuery.isBlank() ||
            ws.title.contains(searchQuery, ignoreCase = true) ||
            ws.host.contains(searchQuery, ignoreCase = true) ||
            ws.place.contains(searchQuery, ignoreCase = true) ||
            ws.description.contains(searchQuery, ignoreCase = true)
        matchesCategory && matchesQuery
      }
}

class WorkshopsViewModel(
  private val repository: EventWorkshopRepository = MockEventWorkshopRepository,
) : ViewModel() {

  private val searchQuery = MutableStateFlow("")
  private val selectedCategory = MutableStateFlow(WorkshopCategory.ALL)
  private val isRefreshing = MutableStateFlow(false)

  val uiState: StateFlow<WorkshopsUiState> =
    combine(
        repository.workshops,
        repository.bookings,
        searchQuery,
        selectedCategory,
        isRefreshing,
      ) { workshops, bookings, query, category, refreshing ->
        WorkshopsUiState(
          allWorkshops = workshops,
          bookings = bookings,
          searchQuery = query,
          selectedCategory = category,
          isRefreshing = refreshing,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue =
          WorkshopsUiState(
            allWorkshops = repository.workshops.value,
            bookings = repository.bookings.value,
          ),
      )

  fun setSearchQuery(query: String) {
    searchQuery.value = query
  }

  fun selectCategory(category: WorkshopCategory) {
    selectedCategory.value = category
  }

  fun resetFilters() {
    searchQuery.value = ""
    selectedCategory.value = WorkshopCategory.ALL
  }

  fun refreshWorkshops() {
    if (isRefreshing.value) return
    viewModelScope.launch {
      isRefreshing.value = true
      delay(600)
      isRefreshing.value = false
    }
  }

  fun toggleWorkshopSaved(workshopId: String) = repository.toggleWorkshopSaved(workshopId)

  fun bookWorkshop(
    workshopId: String,
    attendeeName: String,
    phone: String,
    seats: Int,
  ): WorkshopBooking? = repository.bookWorkshop(workshopId, attendeeName, phone, seats)
}
