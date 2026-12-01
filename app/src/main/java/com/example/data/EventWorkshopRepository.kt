package com.example.data

import com.example.models.GoaEvent
import com.example.models.GoaWorkshop
import com.example.models.WorkshopBooking
import kotlinx.coroutines.flow.StateFlow

interface EventWorkshopRepository {
  val events: StateFlow<List<GoaEvent>>
  val workshops: StateFlow<List<GoaWorkshop>>
  val bookings: StateFlow<List<WorkshopBooking>>

  fun toggleEventReminder(eventId: String): Boolean

  fun toggleEventSaved(eventId: String)

  fun addEventReview(eventId: String, authorName: String, rating: Double, comment: String)

  fun toggleWorkshopSaved(workshopId: String)

  fun bookWorkshop(
    workshopId: String,
    attendeeName: String,
    phone: String,
    seats: Int,
  ): WorkshopBooking?
}
