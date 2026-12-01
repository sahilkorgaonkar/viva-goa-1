package com.example.data

import com.example.models.AppLanguage
import com.example.models.NotificationPreferences
import com.example.models.ProfileAvatarStyle
import com.example.models.SavedItem
import com.example.models.UserPostItem
import com.example.models.UserProfile
import com.example.models.UserReviewItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object MockUserRepository : UserRepository {

  private val defaultProfile =
    UserProfile(
      id = "user_maria",
      name = "Maria Fernandes",
      handle = "@maria.panaji",
      bio =
        "Home cook & heritage storyteller from Fontainhas. Preserving grandma's Goan curry recipes and Konkani folk songs.",
      village = "Fontainhas, Panaji",
      email = "maria.fernandes@vivagoa.in",
      phone = "+91 98221 44510",
      avatarStyle = ProfileAvatarStyle.TERRACOTTA,
      followersCount = 1248,
      followingCount = 342,
      postsCount = 18,
      isVerifiedLocal = true,
    )

  private val initialPosts =
    listOf(
      UserPostItem(
        id = "post_1",
        title = "Clay-Pot Fish Curry & Boiled Red Rice",
        caption =
          "Sunday lunch in Fontainhas starts with freshly ground coconut, Kashmiri chillies, and kokum.",
        location = "Panaji, North Goa",
        category = "Food",
        likesCount = 184,
        commentsCount = 26,
        timeAgo = "2h ago",
      ),
      UserPostItem(
        id = "post_2",
        title = "Morning Walk Past Azulejos Tiles",
        caption =
          "Warm sunlight hitting the ochre walls and hand-painted Portuguese-Goan street plaques.",
        location = "Fontainhas Heritage Quarter",
        category = "Culture",
        likesCount = 142,
        commentsCount = 14,
        timeAgo = "2d ago",
      ),
      UserPostItem(
        id = "post_3",
        title = "Handwoven Coconut-Leaf Molla",
        caption =
          "Learned traditional mat weaving from elders at the village square workshop in Margao.",
        location = "Margao, South Goa",
        category = "Handicrafts",
        likesCount = 97,
        commentsCount = 11,
        timeAgo = "5d ago",
      ),
    )

  private val initialSavedItems =
    listOf(
      SavedItem(
        id = "saved_food_1",
        title = "Goan Fish Curry Rice",
        subtitle = "Tangy coconut-tamarind xitt-kodi by Viva Goa Kitchen.",
        module = "Food",
        location = "Panaji, North Goa",
        priceText = "₹280",
        rating = 4.9,
      ),
      SavedItem(
        id = "saved_food_2",
        title = "Traditional 7-Layer Bebinca",
        subtitle = "Slow-baked coconut milk & jaggery dessert from Chef Lorna.",
        module = "Food",
        location = "Mapusa Market",
        priceText = "₹420",
        rating = 4.8,
      ),
      SavedItem(
        id = "saved_culture_1",
        title = "Fugdi Circle Folk Dance",
        subtitle = "Rhythmic coastal women's dance performed during Ganesh Chaturthi & Shigmo.",
        module = "Culture",
        location = "Ponda, Goa",
        priceText = null,
        rating = 4.9,
      ),
      SavedItem(
        id = "saved_craft_1",
        title = "Kunbi Heritage Saree",
        subtitle = "Handwoven red-and-white cotton weave supporting women weaver collectives.",
        module = "Handicrafts",
        location = "Margao, South Goa",
        priceText = "₹2,450",
        rating = 4.8,
      ),
      SavedItem(
        id = "saved_event_1",
        title = "Sao Joao Monsoon Festival",
        subtitle = "Kopel flower crowns, folk songs, and community well-jumping celebration.",
        module = "Events",
        location = "Siolim, Bardez",
        priceText = "Free Entry",
        rating = 4.9,
      ),
    )

  private val initialReviews =
    listOf(
      UserReviewItem(
        id = "rev_1",
        targetName = "Goan Fish Curry Rice · Anand Bar",
        module = "Food",
        dateLabel = "3 days ago",
        rating = 5.0,
        comment =
          "Just like my grandmother makes! Fresh kingfish, balanced kokum tang, and warm hospitality.",
      ),
      UserReviewItem(
        id = "rev_2",
        targetName = "Kunbi Saree Collective",
        module = "Handicrafts",
        dateLabel = "1 week ago",
        rating = 4.5,
        comment =
          "Beautiful craftsmanship and soft breathable cotton. Love knowing the weavers directly.",
      ),
      UserReviewItem(
        id = "rev_3",
        targetName = "Shigmo Float Parade",
        module = "Events",
        dateLabel = "2 weeks ago",
        rating = 5.0,
        comment =
          "Unforgettable ghumot beats and vibrant romtamel dancers down the Panaji promenade.",
      ),
    )

  private val _currentUser = MutableStateFlow(defaultProfile)
  override val currentUser: StateFlow<UserProfile> = _currentUser.asStateFlow()

  private val _isAuthenticated = MutableStateFlow(false)
  override val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()

  private val _hasCompletedOnboarding = MutableStateFlow(false)
  override val hasCompletedOnboarding: StateFlow<Boolean> = _hasCompletedOnboarding.asStateFlow()

  private val _userPosts = MutableStateFlow(initialPosts)
  override val userPosts: StateFlow<List<UserPostItem>> = _userPosts.asStateFlow()

  private val _savedItems = MutableStateFlow(initialSavedItems)
  override val savedItems: StateFlow<List<SavedItem>> = _savedItems.asStateFlow()

  private val _userReviews = MutableStateFlow(initialReviews)
  override val userReviews: StateFlow<List<UserReviewItem>> = _userReviews.asStateFlow()

  private val _notificationPrefs = MutableStateFlow(NotificationPreferences())
  override val notificationPrefs: StateFlow<NotificationPreferences> =
    _notificationPrefs.asStateFlow()

  private val _selectedLanguage = MutableStateFlow(AppLanguage.ENGLISH)
  override val selectedLanguage: StateFlow<AppLanguage> = _selectedLanguage.asStateFlow()

  override fun completeOnboarding() {
    _hasCompletedOnboarding.value = true
  }

  override fun login(identifier: String, password: String): Result<UserProfile> {
    val cleanIdentifier = identifier.trim()
    if (cleanIdentifier.isEmpty()) {
      return Result.failure(IllegalArgumentException("Please enter your email or phone number."))
    }
    if (password.length < 6) {
      return Result.failure(IllegalArgumentException("Password must be at least 6 characters."))
    }
    _currentUser.update { current ->
      if (cleanIdentifier.contains("@")) current.copy(email = cleanIdentifier)
      else current.copy(phone = cleanIdentifier)
    }
    _isAuthenticated.value = true
    return Result.success(_currentUser.value)
  }

  override fun signUp(
    name: String,
    village: String,
    identifier: String,
    password: String,
  ): Result<UserProfile> {
    val cleanName = name.trim()
    val cleanIdentifier = identifier.trim()
    if (cleanName.isEmpty()) {
      return Result.failure(IllegalArgumentException("Please enter your full name."))
    }
    if (cleanIdentifier.isEmpty()) {
      return Result.failure(IllegalArgumentException("Please enter your email or phone number."))
    }
    if (password.length < 6) {
      return Result.failure(IllegalArgumentException("Password must be at least 6 characters."))
    }

    val handleSlug = cleanName.lowercase().replace(" ", ".").replace(Regex("[^a-z0-9.]"), "")
    val newProfile =
      defaultProfile.copy(
        name = cleanName,
        handle = "@${handleSlug.ifBlank { "goan.local" }}",
        village = village.trim().ifBlank { "Panaji, Goa" },
        email = if (cleanIdentifier.contains("@")) cleanIdentifier else defaultProfile.email,
        phone = if (!cleanIdentifier.contains("@")) cleanIdentifier else defaultProfile.phone,
      )
    _currentUser.value = newProfile
    _isAuthenticated.value = true
    return Result.success(newProfile)
  }

  override fun loginWithSocial(providerName: String): UserProfile {
    _isAuthenticated.value = true
    return _currentUser.value
  }

  override fun logout() {
    _isAuthenticated.value = false
  }

  override fun updateProfile(
    name: String,
    bio: String,
    village: String,
    email: String,
    phone: String,
    avatarStyle: ProfileAvatarStyle,
  ) {
    _currentUser.update { current ->
      current.copy(
        name = name.trim().ifBlank { current.name },
        bio = bio.trim(),
        village = village.trim().ifBlank { current.village },
        email = email.trim().ifBlank { current.email },
        phone = phone.trim().ifBlank { current.phone },
        avatarStyle = avatarStyle,
      )
    }
  }

  override fun toggleSavedItem(itemId: String) {
    _savedItems.update { items ->
      val exists = items.any { it.id == itemId }
      if (exists) {
        items.filterNot { it.id == itemId }
      } else {
        val original = initialSavedItems.find { it.id == itemId }
        if (original != null) items + original else items
      }
    }
  }

  override fun restoreSampleSavedItems() {
    _savedItems.value = initialSavedItems
  }

  override fun updateNotificationPrefs(prefs: NotificationPreferences) {
    _notificationPrefs.value = prefs
  }

  override fun setLanguage(language: AppLanguage) {
    _selectedLanguage.value = language
  }
}
