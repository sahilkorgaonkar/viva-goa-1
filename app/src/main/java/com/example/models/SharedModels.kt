package com.example.models

import androidx.annotation.DrawableRes

enum class SearchModuleFilter(val label: String) {
  ALL("All"),
  FOOD("Food"),
  RECIPES("Recipes"),
  CULTURE("Culture"),
  HANDICRAFTS("Handicrafts"),
  EVENTS("Events"),
  WORKSHOPS("Workshops"),
}

enum class MapPinCategory(val label: String) {
  ALL("All"),
  FOOD("Food"),
  EVENTS("Events"),
  HANDICRAFTS("Handicrafts"),
  CULTURE("Culture"),
}

data class GoanMapPin(
  val id: String,
  val targetId: String,
  val title: String,
  val subtitle: String,
  val village: String,
  val distanceLabel: String,
  val category: MapPinCategory,
  val rating: Double,
  @DrawableRes val imageRes: Int,
  val xFraction: Float,
  val yFraction: Float,
  val isNearPanaji: Boolean,
)

enum class NotificationType(val label: String) {
  EVENT_REMINDER("Event Reminder"),
  LIKE("Like"),
  COMMENT("Comment"),
  SELLER_UPDATE("Seller Update"),
}

data class AppNotification(
  val id: String,
  val type: NotificationType,
  val title: String,
  val message: String,
  val timeAgo: String,
  val isRead: Boolean,
  val targetRoute: String,
)
