package com.example.models

import androidx.annotation.DrawableRes

enum class CultureCategory(val label: String) {
  ALL("All"),
  FESTIVALS("Festivals"),
  DANCE("Dance"),
  MUSIC("Music"),
  ARTS("Arts"),
  FOOD_HERITAGE("Food Heritage"),
  TRADITIONS("Traditions"),
  PLACES("Places of Culture"),
}

data class CultureRelatedEvent(
  val title: String,
  val dateLabel: String,
  val location: String,
)

data class CultureReview(
  val id: String,
  val authorName: String,
  val dateLabel: String,
  val rating: Double,
  val comment: String,
)

data class CultureItem(
  val id: String,
  val title: String,
  val category: CultureCategory,
  val subtitle: String,
  val location: String,
  val isFeatured: Boolean,
  val historySignificance: String,
  val interestingFacts: List<String>,
  val mediaTitle: String,
  val mediaDuration: String,
  val relatedEvent: CultureRelatedEvent,
  val relatedItemIds: List<String>,
  val drawableList: List<Int>,
  val rating: Double,
  val reviewCount: Int,
  val isSaved: Boolean = false,
  val reviews: List<CultureReview> = emptyList(),
)

data class CommunityStory(
  val id: String,
  val title: String,
  val authorName: String,
  val village: String,
  val timeAgo: String,
  val body: String,
  val tag: String,
)

enum class HandicraftCategory(val label: String) {
  ALL("All"),
  POTTERY("Pottery"),
  WOODWORK("Woodwork"),
  TEXTILES("Textiles"),
  JEWELLERY("Jewellery"),
  SHELL_CRAFT("Shell Craft"),
  METALWORK("Metalwork"),
  COCONUT_LEAF("Coconut-leaf craft"),
}

enum class CraftAvailability(val label: String) {
  IN_STOCK("In Stock"),
  MADE_TO_ORDER("Made to Order"),
  LIMITED_BATCH("Limited Batch"),
}

data class ArtisanInfo(
  val name: String,
  val village: String,
  val yearsActive: String,
  val workshopHours: String,
  val story: String,
)

data class HandicraftReview(
  val id: String,
  val authorName: String,
  val dateLabel: String,
  val rating: Double,
  val comment: String,
)

data class HandicraftItem(
  val id: String,
  val name: String,
  val category: HandicraftCategory,
  val priceInr: Int,
  val priceRangeText: String,
  val availability: CraftAvailability,
  val location: String,
  val landmark: String,
  val shortDescription: String,
  val origin: String,
  val materials: String,
  val makingProcess: String,
  val videoTitle: String,
  val videoDuration: String,
  val artisan: ArtisanInfo,
  @DrawableRes val drawableList: List<Int>,
  val rating: Double,
  val reviewCount: Int,
  val isSaved: Boolean = false,
  val reviews: List<HandicraftReview> = emptyList(),
)
