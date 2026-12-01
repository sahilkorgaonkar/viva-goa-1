package com.example.data

import com.example.models.AppLanguage
import com.example.models.NotificationPreferences
import com.example.models.ProfileAvatarStyle
import com.example.models.SavedItem
import com.example.models.UserPostItem
import com.example.models.UserProfile
import com.example.models.UserReviewItem
import kotlinx.coroutines.flow.StateFlow

interface UserRepository {
  val currentUser: StateFlow<UserProfile>
  val isAuthenticated: StateFlow<Boolean>
  val hasCompletedOnboarding: StateFlow<Boolean>
  val userPosts: StateFlow<List<UserPostItem>>
  val savedItems: StateFlow<List<SavedItem>>
  val userReviews: StateFlow<List<UserReviewItem>>
  val notificationPrefs: StateFlow<NotificationPreferences>
  val selectedLanguage: StateFlow<AppLanguage>

  fun completeOnboarding()

  fun login(identifier: String, password: String): Result<UserProfile>

  fun signUp(
    name: String,
    village: String,
    identifier: String,
    password: String,
  ): Result<UserProfile>

  fun loginWithSocial(providerName: String): UserProfile

  fun logout()

  fun updateProfile(
    name: String,
    bio: String,
    village: String,
    email: String,
    phone: String,
    avatarStyle: ProfileAvatarStyle,
  )

  fun toggleSavedItem(itemId: String)

  fun restoreSampleSavedItems()

  fun updateNotificationPrefs(prefs: NotificationPreferences)

  fun setLanguage(language: AppLanguage)
}
