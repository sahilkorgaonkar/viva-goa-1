package com.example.models

enum class AppLanguage(val displayName: String, val nativeLabel: String) {
  ENGLISH("English", "English"),
  KONKANI("Konkani", "कोंकणी"),
  MARATHI("Marathi", "मराठी"),
}

enum class ProfileAvatarStyle {
  TERRACOTTA,
  TEAL,
  MARIGOLD,
}

data class UserProfile(
  val id: String,
  val name: String,
  val handle: String,
  val bio: String,
  val village: String,
  val email: String,
  val phone: String,
  val avatarStyle: ProfileAvatarStyle,
  val followersCount: Int,
  val followingCount: Int,
  val postsCount: Int,
  val isVerifiedLocal: Boolean = true,
)

data class UserPostItem(
  val id: String,
  val title: String,
  val caption: String,
  val location: String,
  val category: String,
  val likesCount: Int,
  val commentsCount: Int,
  val timeAgo: String,
)

data class SavedItem(
  val id: String,
  val title: String,
  val subtitle: String,
  val module: String,
  val location: String,
  val priceText: String?,
  val rating: Double,
)

data class UserReviewItem(
  val id: String,
  val targetName: String,
  val module: String,
  val dateLabel: String,
  val rating: Double,
  val comment: String,
)

data class NotificationPreferences(
  val pushEnabled: Boolean = true,
  val eventReminders: Boolean = true,
  val communityReplies: Boolean = true,
  val artisanUpdates: Boolean = false,
)
