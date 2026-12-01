package com.example.features.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.MockUserRepository
import com.example.data.UserRepository
import com.example.models.AppLanguage
import com.example.models.NotificationPreferences
import com.example.models.ProfileAvatarStyle
import com.example.models.SavedItem
import com.example.models.UserPostItem
import com.example.models.UserProfile
import com.example.models.UserReviewItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class UserUiState(
  val profile: UserProfile,
  val isAuthenticated: Boolean,
  val hasCompletedOnboarding: Boolean,
  val posts: List<UserPostItem>,
  val savedItems: List<SavedItem>,
  val reviews: List<UserReviewItem>,
  val notificationPrefs: NotificationPreferences,
  val selectedLanguage: AppLanguage,
  val isRefreshingProfile: Boolean = false,
  val authError: String? = null,
) {
  val savedGroupedByModule: Map<String, List<SavedItem>>
    get() = savedItems.groupBy { it.module }
}

class UserViewModel(
  private val repository: UserRepository = MockUserRepository,
) : ViewModel() {

  private val isRefreshing = MutableStateFlow(false)
  private val authError = MutableStateFlow<String?>(null)

  val uiState: StateFlow<UserUiState> =
    combine(
        repository.currentUser,
        repository.isAuthenticated,
        repository.hasCompletedOnboarding,
        repository.userPosts,
        repository.savedItems,
        repository.userReviews,
        repository.notificationPrefs,
        repository.selectedLanguage,
        isRefreshing,
        authError,
      ) { values ->
        @Suppress("UNCHECKED_CAST")
        UserUiState(
          profile = values[0] as UserProfile,
          isAuthenticated = values[1] as Boolean,
          hasCompletedOnboarding = values[2] as Boolean,
          posts = values[3] as List<UserPostItem>,
          savedItems = values[4] as List<SavedItem>,
          reviews = values[5] as List<UserReviewItem>,
          notificationPrefs = values[6] as NotificationPreferences,
          selectedLanguage = values[7] as AppLanguage,
          isRefreshingProfile = values[8] as Boolean,
          authError = values[9] as String?,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue =
          UserUiState(
            profile = repository.currentUser.value,
            isAuthenticated = repository.isAuthenticated.value,
            hasCompletedOnboarding = repository.hasCompletedOnboarding.value,
            posts = repository.userPosts.value,
            savedItems = repository.savedItems.value,
            reviews = repository.userReviews.value,
            notificationPrefs = repository.notificationPrefs.value,
            selectedLanguage = repository.selectedLanguage.value,
          ),
      )

  fun completeOnboarding() {
    repository.completeOnboarding()
  }

  fun clearAuthError() {
    authError.value = null
  }

  fun login(identifier: String, password: String): Boolean {
    val result = repository.login(identifier, password)
    authError.value = result.exceptionOrNull()?.message
    return result.isSuccess
  }

  fun signUp(name: String, village: String, identifier: String, password: String): Boolean {
    val result = repository.signUp(name, village, identifier, password)
    authError.value = result.exceptionOrNull()?.message
    return result.isSuccess
  }

  fun loginWithSocial(provider: String) {
    authError.value = null
    repository.loginWithSocial(provider)
  }

  fun logout() {
    repository.logout()
  }

  fun refreshProfile() {
    if (isRefreshing.value) return
    viewModelScope.launch {
      isRefreshing.value = true
      delay(600)
      isRefreshing.value = false
    }
  }

  fun toggleSavedItem(itemId: String) {
    repository.toggleSavedItem(itemId)
  }

  fun restoreSampleSavedItems() {
    repository.restoreSampleSavedItems()
  }

  fun updateProfile(
    name: String,
    bio: String,
    village: String,
    email: String,
    phone: String,
    avatarStyle: ProfileAvatarStyle,
  ) {
    repository.updateProfile(name, bio, village, email, phone, avatarStyle)
  }

  fun updateNotificationPrefs(prefs: NotificationPreferences) {
    repository.updateNotificationPrefs(prefs)
  }

  fun setLanguage(language: AppLanguage) {
    repository.setLanguage(language)
  }
}
