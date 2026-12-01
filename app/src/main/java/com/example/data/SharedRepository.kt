package com.example.data

import com.example.models.AppNotification
import com.example.models.GoanMapPin
import kotlinx.coroutines.flow.StateFlow

interface SharedRepository {
  val recentSearches: StateFlow<List<String>>
  val notifications: StateFlow<List<AppNotification>>
  val mapPins: List<GoanMapPin>

  fun addRecentSearch(query: String)

  fun removeRecentSearch(query: String)

  fun clearRecentSearches()

  fun markNotificationRead(notificationId: String)

  fun markAllNotificationsRead()
}
