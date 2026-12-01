package com.example.models

import androidx.annotation.DrawableRes

enum class EventCategory(val label: String) {
  ALL("All"),
  CULTURAL("Cultural"),
  RELIGIOUS("Religious"),
  MUSIC("Music"),
  FOOD("Food"),
  SPORTS("Sports"),
  ART("Art"),
  WORKSHOP("Workshop"),
}

data class EventScheduleItem(
  val time: String,
  val title: String,
  val detail: String,
)

data class EventReview(
  val id: String,
  val authorName: String,
  val dateLabel: String,
  val rating: Double,
  val comment: String,
)

data class GoaEvent(
  val id: String,
  val title: String,
  val category: EventCategory,
  val dateLabel: String,
  val dayOfMonth: Int,
  val monthLabel: String,
  val timeLabel: String,
  val venue: String,
  val village: String,
  val distanceLabel: String,
  val isUpcomingHighlight: Boolean,
  val description: String,
  val schedule: List<EventScheduleItem>,
  val organizerName: String,
  val organizerCommunity: String,
  val ticketInfo: String,
  val mediaTitle: String,
  val mediaDuration: String,
  @DrawableRes val posterDrawable: Int,
  val rating: Double,
  val reviewCount: Int,
  val isReminded: Boolean = false,
  val isSaved: Boolean = false,
  val reviews: List<EventReview> = emptyList(),
)

enum class WorkshopCategory(val label: String) {
  ALL("All"),
  COOKING("Cooking"),
  ART_CRAFT("Art & Craft"),
  DANCE("Dance"),
}

data class GoaWorkshop(
  val id: String,
  val title: String,
  val category: WorkshopCategory,
  val host: String,
  val dateTimeLabel: String,
  val place: String,
  val priceInr: Int,
  val seatsAvailable: Int,
  val description: String,
  val includesNote: String,
  @DrawableRes val imageDrawable: Int,
  val isSaved: Boolean = false,
)

data class WorkshopBooking(
  val referenceCode: String,
  val workshopId: String,
  val workshopTitle: String,
  val host: String,
  val dateTimeLabel: String,
  val place: String,
  val attendeeName: String,
  val phone: String,
  val seats: Int,
  val totalInr: Int,
)
