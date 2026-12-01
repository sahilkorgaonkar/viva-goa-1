package com.example.core.navigation

object AppRoutes {
  // Onboarding & Auth (Step 2)
  const val SPLASH = "splash"
  const val ONBOARDING = "onboarding"
  const val AUTH = "auth"

  // 5 Primary Bottom Tabs
  const val HOME = "home"
  const val SEARCH = "search"
  const val CREATE_POST = "create_post"
  const val NOTIFICATIONS = "notifications"
  const val PROFILE = "profile"

  // Drawer & Feature Modules
  const val FOOD = "food"
  const val CULTURE = "culture"
  const val HANDICRAFTS = "handicrafts"
  const val EVENTS = "events"
  const val WORKSHOPS = "workshops"
  const val REELS = "reels"
  const val MAP = "map"
  const val SAVED = "saved"
  const val SELLER = "seller"
  const val SETTINGS = "settings"
  const val EDIT_PROFILE = "edit_profile"
  const val FOOD_DETAIL = "food_detail/{foodId}"
  const val RECIPE_DETAIL = "recipe_detail/{recipeId}"
  const val CULTURE_DETAIL = "culture_detail/{cultureId}"
  const val HANDICRAFT_DETAIL = "handicraft_detail/{craftId}"
  const val EVENT_DETAIL = "event_detail/{eventId}"
  const val WORKSHOP_BOOKING = "workshop_booking/{workshopId}"
  const val SELLER_EDIT_STORE = "seller_edit_store"
  const val SELLER_PRODUCTS = "seller_products"
  const val SELLER_PRODUCT_NEW = "seller_product_new"
  const val SELLER_PRODUCT_EDIT = "seller_product_edit/{productId}"
  const val SELLER_OFFERS = "seller_offers"
  const val SELLER_CHAT_LIST = "seller_chat_list"
  const val SELLER_CHAT_THREAD = "seller_chat_thread/{inquiryId}"
  const val SELLER_ANALYTICS = "seller_analytics"
  const val SELLER_NOTIFICATIONS = "seller_notifications"

  fun foodDetail(foodId: String): String = "food_detail/$foodId"

  fun recipeDetail(recipeId: String): String = "recipe_detail/$recipeId"

  fun cultureDetail(cultureId: String): String = "culture_detail/$cultureId"

  fun handicraftDetail(craftId: String): String = "handicraft_detail/$craftId"

  fun eventDetail(eventId: String): String = "event_detail/$eventId"

  fun workshopBooking(workshopId: String): String = "workshop_booking/$workshopId"

  fun sellerProductEdit(productId: String): String = "seller_product_edit/$productId"

  fun sellerChatThread(inquiryId: String): String = "seller_chat_thread/$inquiryId"

  val bottomTabRoutes = setOf(HOME, SEARCH, CREATE_POST, NOTIFICATIONS, PROFILE)
}
