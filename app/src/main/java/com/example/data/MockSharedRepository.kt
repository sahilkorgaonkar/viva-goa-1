package com.example.data

import com.example.R
import com.example.core.navigation.AppRoutes
import com.example.models.AppNotification
import com.example.models.GoanMapPin
import com.example.models.MapPinCategory
import com.example.models.NotificationType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object MockSharedRepository : SharedRepository {

  private val _recentSearches =
    MutableStateFlow(listOf("Fish Curry Rice", "Shigmo", "Kunbi", "Bebinca"))

  private val _notifications =
    MutableStateFlow(
      listOf(
        AppNotification(
          id = "notif_1",
          type = NotificationType.EVENT_REMINDER,
          title = "Shigmo Festival Parade",
          message = "Your saved reminder: Panaji Romtamel & Ghode Modni floats begin at 4:30 PM along DB Bandodkar Marg.",
          timeAgo = "25m ago",
          isRead = false,
          targetRoute = AppRoutes.eventDetail("evt_shigmo"),
        ),
        AppNotification(
          id = "notif_2",
          type = NotificationType.COMMENT,
          title = "Neha Desai commented on your post",
          message = "\"That Bebinca caramel crust looks just like my grandmother's clay-oven recipe!\"",
          timeAgo = "1h ago",
          isRead = false,
          targetRoute = AppRoutes.HOME,
        ),
        AppNotification(
          id = "notif_3",
          type = NotificationType.LIKE,
          title = "Rohan Naik & 18 others liked your reel",
          message = "Your Fontainhas morning heritage walk clip is trending in Panaji.",
          timeAgo = "3h ago",
          isRead = true,
          targetRoute = AppRoutes.REELS,
        ),
        AppNotification(
          id = "notif_4",
          type = NotificationType.SELLER_UPDATE,
          title = "Artisan Studio Reply • Bicholim Pottery",
          message = "Prabhakar Kumbhar shared updated batch availability for terracotta curry pots.",
          timeAgo = "Yesterday",
          isRead = true,
          targetRoute = AppRoutes.handicraftDetail("craft_pottery"),
        ),
        AppNotification(
          id = "notif_5",
          type = NotificationType.EVENT_REMINDER,
          title = "Learn Bebinca Making Workshop",
          message = "Only 8 seats remaining for Saturday 10:00 AM with Dona Maria Coutinho in Panaji.",
          timeAgo = "2d ago",
          isRead = true,
          targetRoute = AppRoutes.workshopBooking("ws_bebinca"),
        ),
      )
    )

  override val recentSearches: StateFlow<List<String>> = _recentSearches.asStateFlow()
  override val notifications: StateFlow<List<AppNotification>> = _notifications.asStateFlow()

  override val mapPins: List<GoanMapPin> =
    listOf(
      GoanMapPin(
        id = "pin_1",
        targetId = "food_fish_curry",
        title = "Goan Fish Curry Rice",
        subtitle = "Ritz Classic & Local Khanaval • ₹280",
        village = "Panaji",
        distanceLabel = "0.8 km away",
        category = MapPinCategory.FOOD,
        rating = 4.9,
        imageRes = R.drawable.img_onboard_local_1795513750878,
        xFraction = 0.34f,
        yFraction = 0.41f,
        isNearPanaji = true,
      ),
      GoanMapPin(
        id = "pin_2",
        targetId = "food_bebinca",
        title = "Seven-Layer Bebinca",
        subtitle = "Dona Maria Heritage Kitchen • ₹360",
        village = "Fontainhas, Panaji",
        distanceLabel = "1.1 km away",
        category = MapPinCategory.FOOD,
        rating = 4.9,
        imageRes = R.drawable.img_onboard_local_1795513750878,
        xFraction = 0.39f,
        yFraction = 0.44f,
        isNearPanaji = true,
      ),
      GoanMapPin(
        id = "pin_3",
        targetId = "evt_shigmo",
        title = "Shigmo Festival Parade",
        subtitle = "DB Bandodkar Marg • 14 Mar",
        village = "Panaji",
        distanceLabel = "1.5 km away",
        category = MapPinCategory.EVENTS,
        rating = 4.9,
        imageRes = R.drawable.img_onboard_culture_1795513749376,
        xFraction = 0.31f,
        yFraction = 0.37f,
        isNearPanaji = true,
      ),
      GoanMapPin(
        id = "pin_4",
        targetId = "evt_sao_joao",
        title = "Sao Joao Boat Feast",
        subtitle = "Chapora Creek Sangodd Parade",
        village = "Siolim",
        distanceLabel = "14.2 km away",
        category = MapPinCategory.EVENTS,
        rating = 4.9,
        imageRes = R.drawable.img_splash_sunset_1795513749378,
        xFraction = 0.27f,
        yFraction = 0.18f,
        isNearPanaji = false,
      ),
      GoanMapPin(
        id = "pin_5",
        targetId = "cult_fontainhas",
        title = "Fontainhas Latin Quarter",
        subtitle = "Heritage Lanes & Azulejos Homes",
        village = "Panaji",
        distanceLabel = "1.0 km away",
        category = MapPinCategory.CULTURE,
        rating = 4.9,
        imageRes = R.drawable.img_onboard_discover_1795513749413,
        xFraction = 0.42f,
        yFraction = 0.39f,
        isNearPanaji = true,
      ),
      GoanMapPin(
        id = "pin_6",
        targetId = "cult_kaavi",
        title = "Goan Kaavi Temple Murals",
        subtitle = "Laterite Red Etched Heritage Art",
        village = "Ponda",
        distanceLabel = "21.0 km away",
        category = MapPinCategory.CULTURE,
        rating = 4.8,
        imageRes = R.drawable.img_onboard_culture_1795513749376,
        xFraction = 0.62f,
        yFraction = 0.54f,
        isNearPanaji = false,
      ),
      GoanMapPin(
        id = "pin_7",
        targetId = "craft_pottery",
        title = "Goan Terracotta Kunn'nhem",
        subtitle = "Kumbharwada Red Clay Guild • ₹380",
        village = "Bicholim",
        distanceLabel = "24.5 km away",
        category = MapPinCategory.HANDICRAFTS,
        rating = 4.8,
        imageRes = R.drawable.img_onboard_local_1795513750878,
        xFraction = 0.58f,
        yFraction = 0.25f,
        isNearPanaji = false,
      ),
      GoanMapPin(
        id = "pin_8",
        targetId = "craft_coconut_leaf",
        title = "Coconut-Leaf Mollam & Toran",
        subtitle = "Salcete Village Craft Guild • ₹240",
        village = "Margao",
        distanceLabel = "31.0 km away",
        category = MapPinCategory.HANDICRAFTS,
        rating = 4.9,
        imageRes = R.drawable.img_onboard_culture_1795513749376,
        xFraction = 0.52f,
        yFraction = 0.72f,
        isNearPanaji = false,
      ),
    )

  override fun addRecentSearch(query: String) {
    val trimmed = query.trim()
    if (trimmed.length < 2) return
    _recentSearches.update { current ->
      listOf(trimmed) + current.filterNot { it.equals(trimmed, ignoreCase = true) }.take(7)
    }
  }

  override fun removeRecentSearch(query: String) {
    _recentSearches.update { current -> current.filterNot { it == query } }
  }

  override fun clearRecentSearches() {
    _recentSearches.value = emptyList()
  }

  override fun markNotificationRead(notificationId: String) {
    _notifications.update { list ->
      list.map { item -> if (item.id == notificationId) item.copy(isRead = true) else item }
    }
  }

  override fun markAllNotificationsRead() {
    _notifications.update { list -> list.map { it.copy(isRead = true) } }
  }
}
