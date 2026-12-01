package com.example.core.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.core.widgets.VivaGoaWordmark
import com.example.features.community.CommunityViewModel
import com.example.features.community.CreatePostScreen
import com.example.features.community.HomeFeedScreen
import com.example.features.community.ReelsScreen
import com.example.features.culture.CultureDetailScreen
import com.example.features.culture.CultureListScreen
import com.example.features.culture.CultureViewModel
import com.example.features.events.EventDetailScreen
import com.example.features.events.EventsHomeScreen
import com.example.features.events.EventsViewModel
import com.example.features.events.WorkshopBookingScreen
import com.example.features.events.WorkshopsScreen
import com.example.features.events.WorkshopsViewModel
import com.example.features.food.FoodDetailScreen
import com.example.features.food.FoodListScreen
import com.example.features.food.FoodViewModel
import com.example.features.food.RecipeDetailScreen
import com.example.features.handicrafts.HandicraftDetailScreen
import com.example.features.handicrafts.HandicraftsListScreen
import com.example.features.handicrafts.HandicraftsViewModel
import com.example.features.seller.SellerAnalyticsScreen
import com.example.features.seller.SellerChatThreadScreen
import com.example.features.seller.SellerDashboardScreen
import com.example.features.seller.SellerInquiryListScreen
import com.example.features.seller.SellerNotificationsScreen
import com.example.features.seller.SellerOffersScreen
import com.example.features.seller.SellerProductFormScreen
import com.example.features.seller.SellerProductsListScreen
import com.example.features.seller.SellerRegistrationScreen
import com.example.features.seller.SellerViewModel
import com.example.features.shared.GlobalSearchScreen
import com.example.features.shared.MapScreen
import com.example.features.shared.NotificationsScreen
import com.example.features.shared.SavedScreen
import com.example.features.shared.SharedViewModel
import com.example.features.user.AuthScreen
import com.example.features.user.EditProfileScreen
import com.example.features.user.OnboardingScreen
import com.example.features.user.ProfileScreen
import com.example.features.user.SettingsScreen
import com.example.features.user.SplashScreen
import com.example.features.user.UserViewModel
import com.example.models.MapPinCategory
import com.example.ui.theme.VivaGoaTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VivaGoaApp(
  navController: NavHostController = rememberNavController(),
  userViewModel: UserViewModel = viewModel(),
  communityViewModel: CommunityViewModel = viewModel(),
  foodViewModel: FoodViewModel = viewModel(),
  cultureViewModel: CultureViewModel = viewModel(),
  handicraftsViewModel: HandicraftsViewModel = viewModel(),
  eventsViewModel: EventsViewModel = viewModel(),
  workshopsViewModel: WorkshopsViewModel = viewModel(),
  sharedViewModel: SharedViewModel = viewModel(),
  sellerViewModel: SellerViewModel = viewModel(),
) {
  val backStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = backStackEntry?.destination?.route
  val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()
  val extended = VivaGoaTheme.extendedColors
  val userUiState by userViewModel.uiState.collectAsStateWithLifecycle()
  val communityUiState by communityViewModel.uiState.collectAsStateWithLifecycle()
  val foodUiState by foodViewModel.uiState.collectAsStateWithLifecycle()
  val cultureUiState by cultureViewModel.uiState.collectAsStateWithLifecycle()
  val handicraftsUiState by handicraftsViewModel.uiState.collectAsStateWithLifecycle()
  val eventsUiState by eventsViewModel.uiState.collectAsStateWithLifecycle()
  val workshopsUiState by workshopsViewModel.uiState.collectAsStateWithLifecycle()
  val sharedUiState by sharedViewModel.uiState.collectAsStateWithLifecycle()
  val sellerUiState by sellerViewModel.uiState.collectAsStateWithLifecycle()

  val isTopLevelTab = currentRoute in AppRoutes.bottomTabRoutes || currentRoute == null
  val showChrome =
    currentRoute != null &&
      currentRoute !in setOf(AppRoutes.SPLASH, AppRoutes.ONBOARDING, AppRoutes.AUTH, AppRoutes.REELS)

  fun navigateSingleTop(route: String) {
    navController.navigate(route) {
      popUpTo(AppRoutes.HOME) {
        saveState = true
      }
      launchSingleTop = true
      restoreState = true
    }
  }

  fun navigateModule(route: String) {
    if (route in AppRoutes.bottomTabRoutes) {
      navigateSingleTop(route)
    } else {
      navController.navigate(route) {
        launchSingleTop = true
      }
    }
  }

  fun enterMainApp() {
    navController.navigate(AppRoutes.HOME) {
      popUpTo(navController.graph.findStartDestination().id) { inclusive = true }
      launchSingleTop = true
    }
  }

  ModalNavigationDrawer(
    drawerState = drawerState,
    gesturesEnabled = showChrome && currentRoute == AppRoutes.HOME,
    drawerContent = {
      VivaGoaDrawerSheet(
        currentRoute = currentRoute,
        onNavigateModule = { route ->
          scope.launch { drawerState.close() }
          navigateModule(route)
        },
      )
    },
  ) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
      val useNavigationRail = maxWidth >= 840.dp

      Row(modifier = Modifier.fillMaxSize()) {
        if (showChrome && useNavigationRail) {
          VivaGoaNavigationRail(
            currentRoute = currentRoute,
            unreadNotifications = sharedUiState.unreadNotificationCount,
            onNavigateTab = ::navigateSingleTop,
          )
        }

        Scaffold(
          modifier = Modifier.weight(1f).fillMaxSize(),
          containerColor = MaterialTheme.colorScheme.background,
          contentWindowInsets = if (showChrome) WindowInsets.statusBars else WindowInsets(0, 0, 0, 0),
          snackbarHost = { SnackbarHost(snackbarHostState) },
          topBar = {
            if (showChrome) {
              TopAppBar(
                colors =
                  TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                  ),
                navigationIcon = {
                  if (currentRoute == AppRoutes.HOME || isTopLevelTab) {
                    IconButton(
                      onClick = { scope.launch { drawerState.open() } },
                      modifier =
                        Modifier.minimumInteractiveComponentSize().testTag("top_bar_drawer_button"),
                    ) {
                      Icon(
                        imageVector = Icons.Outlined.Menu,
                        contentDescription = stringResource(R.string.cd_open_drawer),
                        tint = MaterialTheme.colorScheme.onSurface,
                      )
                    }
                  } else {
                    IconButton(
                      onClick = { navController.popBackStack() },
                      modifier =
                        Modifier.minimumInteractiveComponentSize().testTag("top_bar_back_button"),
                    ) {
                      Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.cd_navigate_back),
                        tint = MaterialTheme.colorScheme.onSurface,
                      )
                    }
                  }
                },
                title = {
                  if (currentRoute == AppRoutes.HOME) {
                    VivaGoaWordmark()
                  } else {
                    Text(
                      text = routeTitle(currentRoute),
                      style = MaterialTheme.typography.titleLarge,
                      fontWeight = FontWeight.Bold,
                    )
                  }
                },
                actions = {
                  if (currentRoute == AppRoutes.HOME) {
                    IconButton(
                      onClick = { navigateModule(AppRoutes.MAP) },
                      modifier =
                        Modifier.minimumInteractiveComponentSize().testTag("top_bar_map_button"),
                    ) {
                      Icon(
                        imageVector = Icons.Outlined.Map,
                        contentDescription = stringResource(R.string.cd_open_map),
                        tint = MaterialTheme.colorScheme.secondary,
                      )
                    }
                    IconButton(
                      onClick = { navigateModule(AppRoutes.SAVED) },
                      modifier =
                        Modifier.minimumInteractiveComponentSize().testTag("top_bar_saved_button"),
                    ) {
                      Icon(
                        imageVector = Icons.Outlined.BookmarkBorder,
                        contentDescription = stringResource(R.string.cd_open_saved),
                        tint = MaterialTheme.colorScheme.primary,
                      )
                    }
                  }
                },
              )
              HorizontalDivider(thickness = 0.75.dp, color = extended.subtleBorder)
            }
          },
          bottomBar = {
            if (showChrome && !useNavigationRail && isTopLevelTab) {
              VivaGoaBottomBar(
                currentRoute = currentRoute,
                unreadNotifications = sharedUiState.unreadNotificationCount,
                onNavigateTab = ::navigateSingleTop,
              )
            }
          },
        ) { innerPadding ->
          NavHost(
            navController = navController,
            startDestination = AppRoutes.SPLASH,
            modifier = Modifier.fillMaxSize().padding(innerPadding),
          ) {
            composable(AppRoutes.SPLASH) {
              SplashScreen(
                onGetStarted = {
                  navController.navigate(AppRoutes.ONBOARDING) { launchSingleTop = true }
                },
                onLoginClick = {
                  navController.navigate(AppRoutes.AUTH) { launchSingleTop = true }
                },
              )
            }
            composable(AppRoutes.ONBOARDING) {
              OnboardingScreen(
                onFinishOnboarding = {
                  userViewModel.completeOnboarding()
                  navController.navigate(AppRoutes.AUTH) {
                    popUpTo(AppRoutes.ONBOARDING) { inclusive = true }
                    launchSingleTop = true
                  }
                },
              )
            }
            composable(AppRoutes.AUTH) {
              AuthScreen(
                authError = userUiState.authError,
                onClearError = userViewModel::clearAuthError,
                onLogin = userViewModel::login,
                onSignUp = userViewModel::signUp,
                onSocialLogin = userViewModel::loginWithSocial,
                onAuthSuccess = ::enterMainApp,
              )
            }
            composable(AppRoutes.HOME) {
              val shareSuccess = stringResource(R.string.feed_shared_msg)
              HomeFeedScreen(
                uiState = communityUiState,
                currentUserName = userUiState.profile.name,
                currentUserHandle = userUiState.profile.handle,
                onSelectTab = communityViewModel::selectTab,
                onRefresh = communityViewModel::refreshFeed,
                onOpenCreatePost = { navigateSingleTop(AppRoutes.CREATE_POST) },
                onOpenReels = { navigateModule(AppRoutes.REELS) },
                onMarkStorySeen = communityViewModel::markStorySeen,
                onToggleLike = communityViewModel::togglePostLike,
                onToggleSave = communityViewModel::togglePostSave,
                onToggleFollow = communityViewModel::toggleFollowAuthor,
                onSharePost = {
                  scope.launch { snackbarHostState.showSnackbar(shareSuccess) }
                },
                onAddComment = { postId, text ->
                  communityViewModel.addCommentToPost(
                    postId = postId,
                    authorName = userUiState.profile.name,
                    authorHandle = userUiState.profile.handle,
                    text = text,
                  )
                },
                onToggleCommentLike = communityViewModel::togglePostCommentLike,
              )
            }
            composable(AppRoutes.SEARCH) {
              GlobalSearchScreen(
                uiState = sharedUiState,
                onSearchQueryChange = sharedViewModel::setSearchQuery,
                onSubmitSearch = { sharedViewModel.submitSearch() },
                onApplyRecentSearch = sharedViewModel::applyRecentSearch,
                onRemoveRecentSearch = sharedViewModel::removeRecentSearch,
                onClearRecentSearches = sharedViewModel::clearRecentSearches,
                onSelectFilter = sharedViewModel::selectSearchFilter,
                onResetSearch = sharedViewModel::resetSearch,
                onOpenFoodDetail = { foodId ->
                  navController.navigate(AppRoutes.foodDetail(foodId)) { launchSingleTop = true }
                },
                onOpenRecipeDetail = { recipeId ->
                  navController.navigate(AppRoutes.recipeDetail(recipeId)) { launchSingleTop = true }
                },
                onOpenCultureDetail = { cultureId ->
                  navController.navigate(AppRoutes.cultureDetail(cultureId)) {
                    launchSingleTop = true
                  }
                },
                onOpenHandicraftDetail = { craftId ->
                  navController.navigate(AppRoutes.handicraftDetail(craftId)) {
                    launchSingleTop = true
                  }
                },
                onOpenEventDetail = { eventId ->
                  navController.navigate(AppRoutes.eventDetail(eventId)) { launchSingleTop = true }
                },
                onOpenWorkshops = { navigateModule(AppRoutes.WORKSHOPS) },
              )
            }
            composable(AppRoutes.CREATE_POST) {
              val createdMsg = stringResource(R.string.create_post_success_msg)
              CreatePostScreen(
                authorName = userUiState.profile.name,
                authorHandle = userUiState.profile.handle,
                onSharePost = { postType, caption, location, hashtags, media ->
                  communityViewModel.createPost(
                    authorName = userUiState.profile.name,
                    authorHandle = userUiState.profile.handle,
                    postType = postType,
                    caption = caption,
                    location = location,
                    hashtags = hashtags,
                    media = media,
                  )
                  scope.launch { snackbarHostState.showSnackbar(createdMsg) }
                  navigateSingleTop(AppRoutes.HOME)
                },
              )
            }
            composable(AppRoutes.NOTIFICATIONS) {
              NotificationsScreen(
                uiState = sharedUiState,
                onRefresh = sharedViewModel::refreshNotifications,
                onNotificationClick = { notification ->
                  sharedViewModel.markNotificationRead(notification.id)
                  navigateModule(notification.targetRoute)
                },
                onMarkAllRead = sharedViewModel::markAllNotificationsRead,
              )
            }
            composable(AppRoutes.PROFILE) {
              ProfileScreen(
                uiState = userUiState,
                onRefresh = userViewModel::refreshProfile,
                onEditProfile = { navigateModule(AppRoutes.EDIT_PROFILE) },
                onOpenSettings = { navigateModule(AppRoutes.SETTINGS) },
                onToggleSavedItem = userViewModel::toggleSavedItem,
                onRestoreSampleSaved = userViewModel::restoreSampleSavedItems,
              )
            }
            composable(AppRoutes.EDIT_PROFILE) {
              val savedMessage = stringResource(R.string.edit_profile_saved_msg)
              EditProfileScreen(
                profile = userUiState.profile,
                onSaveProfile = { name, bio, village, email, phone, style ->
                  userViewModel.updateProfile(name, bio, village, email, phone, style)
                  scope.launch { snackbarHostState.showSnackbar(savedMessage) }
                },
                onNavigateBack = { navController.popBackStack() },
              )
            }
            composable(AppRoutes.FOOD) {
              FoodListScreen(
                uiState = foodUiState,
                onBack = { navController.popBackStack() },
                onSearchQueryChange = foodViewModel::setSearchQuery,
                onSelectCategory = foodViewModel::selectCategory,
                onApplyFilters = foodViewModel::applyFilters,
                onResetFilters = foodViewModel::resetFilters,
                onToggleGridView = foodViewModel::toggleGridView,
                onRefresh = foodViewModel::refreshFood,
                onToggleFoodSaved = foodViewModel::toggleFoodSaved,
                onOpenFoodDetail = { foodId ->
                  navController.navigate(AppRoutes.foodDetail(foodId)) { launchSingleTop = true }
                },
                onOpenRecipeDetail = { recipeId ->
                  navController.navigate(AppRoutes.recipeDetail(recipeId)) { launchSingleTop = true }
                },
              )
            }
            composable(
              route = AppRoutes.FOOD_DETAIL,
              arguments = listOf(navArgument("foodId") { type = NavType.StringType }),
            ) { entry ->
              val foodId = entry.arguments?.getString("foodId").orEmpty()
              val foodItem = foodUiState.allFoodItems.firstOrNull { it.id == foodId }
              if (foodItem != null) {
                FoodDetailScreen(
                  item = foodItem,
                  onBack = { navController.popBackStack() },
                  onToggleSaved = { foodViewModel.toggleFoodSaved(foodItem.id) },
                  onOpenRecipe = { recipeId ->
                    navController.navigate(AppRoutes.recipeDetail(recipeId)) {
                      launchSingleTop = true
                    }
                  },
                  onOpenMap = { navigateModule(AppRoutes.MAP) },
                  onSubmitReview = { rating, comment ->
                    foodViewModel.addFoodReview(
                      foodId = foodItem.id,
                      authorName = userUiState.profile.name,
                      rating = rating,
                      comment = comment,
                    )
                    scope.launch { snackbarHostState.showSnackbar("Review added!") }
                  },
                )
              }
            }
            composable(
              route = AppRoutes.RECIPE_DETAIL,
              arguments = listOf(navArgument("recipeId") { type = NavType.StringType }),
            ) { entry ->
              val recipeId = entry.arguments?.getString("recipeId").orEmpty()
              val recipeItem = foodUiState.recipes.firstOrNull { it.id == recipeId }
              val triedMsg = stringResource(R.string.recipe_tried_msg)
              if (recipeItem != null) {
                RecipeDetailScreen(
                  recipe = recipeItem,
                  onBack = { navController.popBackStack() },
                  onToggleSaved = { foodViewModel.toggleRecipeSaved(recipeItem.id) },
                  onTryIt = {
                    val wasTried = recipeItem.hasTried
                    foodViewModel.toggleRecipeTried(recipeItem.id)
                    if (!wasTried) {
                      scope.launch { snackbarHostState.showSnackbar(triedMsg) }
                    }
                  },
                )
              }
            }
            composable(AppRoutes.CULTURE) {
              val storyPostedMsg = stringResource(R.string.culture_story_posted)
              CultureListScreen(
                uiState = cultureUiState,
                onBack = { navController.popBackStack() },
                onSearchQueryChange = cultureViewModel::setSearchQuery,
                onSelectCategory = cultureViewModel::selectCategory,
                onResetFilters = cultureViewModel::resetFilters,
                onRefresh = cultureViewModel::refreshCulture,
                onToggleCultureSaved = cultureViewModel::toggleCultureSaved,
                onOpenCultureDetail = { cultureId ->
                  navController.navigate(AppRoutes.cultureDetail(cultureId)) {
                    launchSingleTop = true
                  }
                },
                onShareStory = { title, body, tag ->
                  cultureViewModel.addCommunityStory(
                    title = title,
                    authorName = userUiState.profile.name,
                    village = userUiState.profile.village,
                    body = body,
                    tag = tag,
                  )
                  scope.launch { snackbarHostState.showSnackbar(storyPostedMsg) }
                },
              )
            }
            composable(
              route = AppRoutes.CULTURE_DETAIL,
              arguments = listOf(navArgument("cultureId") { type = NavType.StringType }),
            ) { entry ->
              val cultureId = entry.arguments?.getString("cultureId").orEmpty()
              val cultureItem = cultureUiState.allCultureItems.firstOrNull { it.id == cultureId }
              if (cultureItem != null) {
                val relatedItems =
                  cultureUiState.allCultureItems.filter { it.id in cultureItem.relatedItemIds }
                CultureDetailScreen(
                  item = cultureItem,
                  relatedItems = relatedItems,
                  onBack = { navController.popBackStack() },
                  onToggleSaved = { cultureViewModel.toggleCultureSaved(cultureItem.id) },
                  onOpenRelatedItem = { relatedId ->
                    navController.navigate(AppRoutes.cultureDetail(relatedId)) {
                      launchSingleTop = true
                    }
                  },
                  onOpenEvents = { navigateModule(AppRoutes.EVENTS) },
                  onSubmitReview = { rating, comment ->
                    cultureViewModel.addCultureReview(
                      cultureId = cultureItem.id,
                      authorName = userUiState.profile.name,
                      rating = rating,
                      comment = comment,
                    )
                    scope.launch { snackbarHostState.showSnackbar("Review added!") }
                  },
                )
              }
            }
            composable(AppRoutes.HANDICRAFTS) {
              HandicraftsListScreen(
                uiState = handicraftsUiState,
                onBack = { navController.popBackStack() },
                onSearchQueryChange = handicraftsViewModel::setSearchQuery,
                onSelectCategory = handicraftsViewModel::selectCategory,
                onResetFilters = handicraftsViewModel::resetFilters,
                onRefresh = handicraftsViewModel::refreshCrafts,
                onToggleSaved = handicraftsViewModel::toggleHandicraftSaved,
                onOpenCraftDetail = { craftId ->
                  navController.navigate(AppRoutes.handicraftDetail(craftId)) {
                    launchSingleTop = true
                  }
                },
              )
            }
            composable(
              route = AppRoutes.HANDICRAFT_DETAIL,
              arguments = listOf(navArgument("craftId") { type = NavType.StringType }),
            ) { entry ->
              val craftId = entry.arguments?.getString("craftId").orEmpty()
              val craftItem = handicraftsUiState.allCrafts.firstOrNull { it.id == craftId }
              if (craftItem != null) {
                HandicraftDetailScreen(
                  item = craftItem,
                  onBack = { navController.popBackStack() },
                  onToggleSaved = { handicraftsViewModel.toggleHandicraftSaved(craftItem.id) },
                  onOpenMap = { navigateModule(AppRoutes.MAP) },
                  onSubmitReview = { rating, comment ->
                    handicraftsViewModel.addHandicraftReview(
                      craftId = craftItem.id,
                      authorName = userUiState.profile.name,
                      rating = rating,
                      comment = comment,
                    )
                    scope.launch { snackbarHostState.showSnackbar("Review added!") }
                  },
                )
              }
            }
            composable(AppRoutes.EVENTS) {
              val remindRemoved = stringResource(R.string.event_remind_removed_msg)
              EventsHomeScreen(
                uiState = eventsUiState,
                onBack = { navController.popBackStack() },
                onSearchQueryChange = eventsViewModel::setSearchQuery,
                onSelectCategory = eventsViewModel::selectCategory,
                onToggleCalendarView = eventsViewModel::toggleCalendarView,
                onSelectDay = eventsViewModel::selectDayOfMonth,
                onResetFilters = eventsViewModel::resetFilters,
                onRefresh = eventsViewModel::refreshEvents,
                onToggleReminder = { eventId ->
                  val eventTitle =
                    eventsUiState.allEvents.firstOrNull { it.id == eventId }?.title.orEmpty()
                  val added = eventsViewModel.toggleEventReminder(eventId)
                  scope.launch {
                    snackbarHostState.showSnackbar(
                      if (added) "Reminder added for $eventTitle" else remindRemoved
                    )
                  }
                },
                onToggleSaved = eventsViewModel::toggleEventSaved,
                onOpenEventDetail = { eventId ->
                  navController.navigate(AppRoutes.eventDetail(eventId)) { launchSingleTop = true }
                },
                onOpenWorkshops = { navigateModule(AppRoutes.WORKSHOPS) },
              )
            }
            composable(
              route = AppRoutes.EVENT_DETAIL,
              arguments = listOf(navArgument("eventId") { type = NavType.StringType }),
            ) { entry ->
              val eventId = entry.arguments?.getString("eventId").orEmpty()
              val eventItem = eventsUiState.allEvents.firstOrNull { it.id == eventId }
              val remindRemoved = stringResource(R.string.event_remind_removed_msg)
              val sharedMsg = stringResource(R.string.event_shared_msg)
              if (eventItem != null) {
                EventDetailScreen(
                  event = eventItem,
                  onBack = { navController.popBackStack() },
                  onToggleSaved = { eventsViewModel.toggleEventSaved(eventItem.id) },
                  onToggleReminder = {
                    val added = eventsViewModel.toggleEventReminder(eventItem.id)
                    scope.launch {
                      snackbarHostState.showSnackbar(
                        if (added) "Reminder added for ${eventItem.title}" else remindRemoved
                      )
                    }
                  },
                  onShareEvent = {
                    scope.launch { snackbarHostState.showSnackbar(sharedMsg) }
                  },
                  onOpenMap = { navigateModule(AppRoutes.MAP) },
                  onSubmitReview = { rating, comment ->
                    eventsViewModel.addEventReview(
                      eventId = eventItem.id,
                      authorName = userUiState.profile.name,
                      rating = rating,
                      comment = comment,
                    )
                    scope.launch { snackbarHostState.showSnackbar("Review added!") }
                  },
                )
              }
            }
            composable(AppRoutes.WORKSHOPS) {
              WorkshopsScreen(
                uiState = workshopsUiState,
                onBack = { navController.popBackStack() },
                onSearchQueryChange = workshopsViewModel::setSearchQuery,
                onSelectCategory = workshopsViewModel::selectCategory,
                onResetFilters = workshopsViewModel::resetFilters,
                onRefresh = workshopsViewModel::refreshWorkshops,
                onToggleSaved = workshopsViewModel::toggleWorkshopSaved,
                onBookWorkshop = { workshopId ->
                  navController.navigate(AppRoutes.workshopBooking(workshopId)) {
                    launchSingleTop = true
                  }
                },
              )
            }
            composable(
              route = AppRoutes.WORKSHOP_BOOKING,
              arguments = listOf(navArgument("workshopId") { type = NavType.StringType }),
            ) { entry ->
              val workshopId = entry.arguments?.getString("workshopId").orEmpty()
              val workshopItem = workshopsUiState.allWorkshops.firstOrNull { it.id == workshopId }
              if (workshopItem != null) {
                WorkshopBookingScreen(
                  workshop = workshopItem,
                  defaultName = userUiState.profile.name,
                  defaultPhone = userUiState.profile.phone,
                  onBack = { navController.popBackStack() },
                  onConfirmBooking = { name, phone, seats ->
                    workshopsViewModel.bookWorkshop(
                      workshopId = workshopItem.id,
                      attendeeName = name,
                      phone = phone,
                      seats = seats,
                    )
                  },
                )
              }
            }
            composable(AppRoutes.REELS) {
              val shareSuccess = stringResource(R.string.feed_shared_msg)
              ReelsScreen(
                reels = communityUiState.reels,
                onBack = { navController.popBackStack() },
                onToggleLike = communityViewModel::toggleReelLike,
                onToggleSave = communityViewModel::toggleReelSave,
                onToggleFollow = communityViewModel::toggleReelFollow,
                onShareReel = {
                  scope.launch { snackbarHostState.showSnackbar(shareSuccess) }
                },
                onAddComment = { reelId, text ->
                  communityViewModel.addCommentToReel(
                    reelId = reelId,
                    authorName = userUiState.profile.name,
                    authorHandle = userUiState.profile.handle,
                    text = text,
                  )
                },
                onToggleCommentLike = communityViewModel::toggleReelCommentLike,
              )
            }
            composable(AppRoutes.MAP) {
              val nearMeMsg = stringResource(R.string.map_near_me_msg)
              MapScreen(
                uiState = sharedUiState,
                onBack = { navController.popBackStack() },
                onSelectCategory = sharedViewModel::selectMapCategory,
                onToggleNearMe = {
                  val enabled = sharedViewModel.toggleNearMe()
                  if (enabled) {
                    scope.launch { snackbarHostState.showSnackbar(nearMeMsg) }
                  }
                },
                onSelectPin = sharedViewModel::selectMapPin,
                onOpenPinTarget = { pin ->
                  val route =
                    when (pin.category) {
                      MapPinCategory.FOOD -> AppRoutes.foodDetail(pin.targetId)
                      MapPinCategory.EVENTS -> AppRoutes.eventDetail(pin.targetId)
                      MapPinCategory.HANDICRAFTS -> AppRoutes.handicraftDetail(pin.targetId)
                      MapPinCategory.CULTURE -> AppRoutes.cultureDetail(pin.targetId)
                      MapPinCategory.ALL -> AppRoutes.HOME
                    }
                  navController.navigate(route) { launchSingleTop = true }
                },
              )
            }
            composable(AppRoutes.SAVED) {
              SavedScreen(
                uiState = sharedUiState,
                onBack = { navController.popBackStack() },
                onExploreFood = { navigateModule(AppRoutes.FOOD) },
                onOpenFoodDetail = { foodId ->
                  navController.navigate(AppRoutes.foodDetail(foodId)) { launchSingleTop = true }
                },
                onToggleFoodSaved = sharedViewModel::toggleFoodSaved,
                onOpenRecipeDetail = { recipeId ->
                  navController.navigate(AppRoutes.recipeDetail(recipeId)) { launchSingleTop = true }
                },
                onToggleRecipeSaved = sharedViewModel::toggleRecipeSaved,
                onOpenCultureDetail = { cultureId ->
                  navController.navigate(AppRoutes.cultureDetail(cultureId)) {
                    launchSingleTop = true
                  }
                },
                onToggleCultureSaved = sharedViewModel::toggleCultureSaved,
                onOpenHandicraftDetail = { craftId ->
                  navController.navigate(AppRoutes.handicraftDetail(craftId)) {
                    launchSingleTop = true
                  }
                },
                onToggleHandicraftSaved = sharedViewModel::toggleHandicraftSaved,
                onOpenEventDetail = { eventId ->
                  navController.navigate(AppRoutes.eventDetail(eventId)) { launchSingleTop = true }
                },
                onToggleEventSaved = sharedViewModel::toggleEventSaved,
                onOpenWorkshops = { navigateModule(AppRoutes.WORKSHOPS) },
                onToggleWorkshopSaved = sharedViewModel::toggleWorkshopSaved,
              )
            }
            composable(AppRoutes.SELLER) {
              val storeProfile = sellerUiState.profile
              if (storeProfile == null) {
                SellerRegistrationScreen(
                  existingProfile = null,
                  onBack = { navController.popBackStack() },
                  onSaveProfile = { profile ->
                    sellerViewModel.registerOrUpdateSeller(profile)
                    scope.launch { snackbarHostState.showSnackbar("Store registered!") }
                  },
                  onActivateDemoStore = sellerViewModel::activateDemoStore,
                )
              } else {
                SellerDashboardScreen(
                  profile = storeProfile,
                  uiState = sellerUiState,
                  onBack = { navController.popBackStack() },
                  onOpenProducts = { navigateModule(AppRoutes.SELLER_PRODUCTS) },
                  onOpenOffers = { navigateModule(AppRoutes.SELLER_OFFERS) },
                  onOpenChat = { navigateModule(AppRoutes.SELLER_CHAT_LIST) },
                  onOpenAnalytics = { navigateModule(AppRoutes.SELLER_ANALYTICS) },
                  onOpenNotifications = { navigateModule(AppRoutes.SELLER_NOTIFICATIONS) },
                  onEditStore = { navigateModule(AppRoutes.SELLER_EDIT_STORE) },
                )
              }
            }
            composable(AppRoutes.SELLER_EDIT_STORE) {
              SellerRegistrationScreen(
                existingProfile = sellerUiState.profile,
                onBack = { navController.popBackStack() },
                onSaveProfile = { profile ->
                  sellerViewModel.registerOrUpdateSeller(profile)
                  scope.launch { snackbarHostState.showSnackbar("Store details updated!") }
                  navController.popBackStack()
                },
                onActivateDemoStore = sellerViewModel::activateDemoStore,
              )
            }
            composable(AppRoutes.SELLER_PRODUCTS) {
              SellerProductsListScreen(
                products = sellerUiState.products,
                onBack = { navController.popBackStack() },
                onAddProduct = { navigateModule(AppRoutes.SELLER_PRODUCT_NEW) },
                onEditProduct = { productId ->
                  navController.navigate(AppRoutes.sellerProductEdit(productId)) {
                    launchSingleTop = true
                  }
                },
                onDeleteProduct = { productId ->
                  sellerViewModel.deleteProduct(productId)
                  scope.launch { snackbarHostState.showSnackbar("Product removed") }
                },
              )
            }
            composable(AppRoutes.SELLER_PRODUCT_NEW) {
              SellerProductFormScreen(
                existingProduct = null,
                onBack = { navController.popBackStack() },
                onSaveProduct = { id, name, category, price, stock, desc, uri, drawable ->
                  sellerViewModel.addOrUpdateProduct(
                    id = id,
                    name = name,
                    category = category,
                    priceInr = price,
                    stock = stock,
                    description = desc,
                    imageUri = uri,
                    imageDrawable = drawable,
                  )
                  scope.launch { snackbarHostState.showSnackbar("Product added!") }
                  navController.popBackStack()
                },
              )
            }
            composable(
              route = AppRoutes.SELLER_PRODUCT_EDIT,
              arguments = listOf(navArgument("productId") { type = NavType.StringType }),
            ) { entry ->
              val productId = entry.arguments?.getString("productId").orEmpty()
              val product = sellerUiState.products.firstOrNull { it.id == productId }
              if (product != null) {
                SellerProductFormScreen(
                  existingProduct = product,
                  onBack = { navController.popBackStack() },
                  onSaveProduct = { id, name, category, price, stock, desc, uri, drawable ->
                    sellerViewModel.addOrUpdateProduct(
                      id = id,
                      name = name,
                      category = category,
                      priceInr = price,
                      stock = stock,
                      description = desc,
                      imageUri = uri,
                      imageDrawable = drawable,
                    )
                    scope.launch { snackbarHostState.showSnackbar("Product updated!") }
                    navController.popBackStack()
                  },
                )
              }
            }
            composable(AppRoutes.SELLER_OFFERS) {
              SellerOffersScreen(
                offers = sellerUiState.offers,
                onBack = { navController.popBackStack() },
                onCreateOffer = { title, code, pct, valid ->
                  sellerViewModel.createOffer(title, code, pct, valid)
                  scope.launch { snackbarHostState.showSnackbar("Offer $code published!") }
                },
                onToggleOffer = sellerViewModel::toggleOfferActive,
                onDeleteOffer = sellerViewModel::deleteOffer,
              )
            }
            composable(AppRoutes.SELLER_CHAT_LIST) {
              SellerInquiryListScreen(
                inquiries = sellerUiState.inquiries,
                onBack = { navController.popBackStack() },
                onOpenChat = { inquiryId ->
                  sellerViewModel.markInquiryRead(inquiryId)
                  navController.navigate(AppRoutes.sellerChatThread(inquiryId)) {
                    launchSingleTop = true
                  }
                },
              )
            }
            composable(
              route = AppRoutes.SELLER_CHAT_THREAD,
              arguments = listOf(navArgument("inquiryId") { type = NavType.StringType }),
            ) { entry ->
              val inquiryId = entry.arguments?.getString("inquiryId").orEmpty()
              val inquiry = sellerUiState.inquiries.firstOrNull { it.id == inquiryId }
              if (inquiry != null) {
                SellerChatThreadScreen(
                  inquiry = inquiry,
                  onBack = { navController.popBackStack() },
                  onSendMessage = { text -> sellerViewModel.sendChatReply(inquiry.id, text) },
                )
              }
            }
            composable(AppRoutes.SELLER_ANALYTICS) {
              SellerAnalyticsScreen(
                analytics = sellerUiState.analytics,
                onBack = { navController.popBackStack() },
              )
            }
            composable(AppRoutes.SELLER_NOTIFICATIONS) {
              SellerNotificationsScreen(
                notifications = sellerUiState.notifications,
                onBack = { navController.popBackStack() },
                onMarkRead = sellerViewModel::markSellerNotificationRead,
                onMarkAllRead = sellerViewModel::markAllSellerNotificationsRead,
              )
            }
            composable(AppRoutes.SETTINGS) {
              SettingsScreen(
                selectedLanguage = userUiState.selectedLanguage,
                notificationPrefs = userUiState.notificationPrefs,
                onSelectLanguage = { language ->
                  userViewModel.setLanguage(language)
                  scope.launch {
                    snackbarHostState.showSnackbar("Language set to ${language.displayName}")
                  }
                },
                onUpdateNotifications = userViewModel::updateNotificationPrefs,
                onEditProfile = { navigateModule(AppRoutes.EDIT_PROFILE) },
                onOpenSaved = { navigateModule(AppRoutes.SAVED) },
                onLogout = {
                  userViewModel.logout()
                  navController.navigate(AppRoutes.SPLASH) {
                    popUpTo(0) { inclusive = true }
                    launchSingleTop = true
                  }
                },
                onNavigateBack = { navController.popBackStack() },
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun routeTitle(route: String?): String =
  when (route) {
    AppRoutes.SEARCH -> stringResource(R.string.nav_search)
    AppRoutes.CREATE_POST -> stringResource(R.string.nav_create)
    AppRoutes.NOTIFICATIONS -> stringResource(R.string.nav_notifications)
    AppRoutes.PROFILE -> stringResource(R.string.nav_profile)
    AppRoutes.EDIT_PROFILE -> stringResource(R.string.edit_profile_title)
    AppRoutes.FOOD -> stringResource(R.string.module_food)
    AppRoutes.FOOD_DETAIL -> stringResource(R.string.module_food)
    AppRoutes.RECIPE_DETAIL -> stringResource(R.string.recipe_title)
    AppRoutes.CULTURE -> stringResource(R.string.module_culture)
    AppRoutes.CULTURE_DETAIL -> stringResource(R.string.module_culture)
    AppRoutes.HANDICRAFTS -> stringResource(R.string.module_handicrafts)
    AppRoutes.HANDICRAFT_DETAIL -> stringResource(R.string.module_handicrafts)
    AppRoutes.EVENTS -> stringResource(R.string.module_events)
    AppRoutes.EVENT_DETAIL -> stringResource(R.string.module_events)
    AppRoutes.WORKSHOPS -> stringResource(R.string.module_workshops)
    AppRoutes.WORKSHOP_BOOKING -> stringResource(R.string.workshop_booking_title)
    AppRoutes.REELS -> stringResource(R.string.module_reels)
    AppRoutes.MAP -> stringResource(R.string.module_map)
    AppRoutes.SAVED -> stringResource(R.string.module_saved)
    AppRoutes.SELLER -> stringResource(R.string.module_seller)
    AppRoutes.SELLER_EDIT_STORE -> stringResource(R.string.seller_action_edit_store)
    AppRoutes.SELLER_PRODUCTS -> stringResource(R.string.seller_action_products)
    AppRoutes.SELLER_PRODUCT_NEW -> stringResource(R.string.seller_product_add_title)
    AppRoutes.SELLER_PRODUCT_EDIT -> stringResource(R.string.seller_product_edit_title)
    AppRoutes.SELLER_OFFERS -> stringResource(R.string.seller_action_offers)
    AppRoutes.SELLER_CHAT_LIST -> stringResource(R.string.seller_action_chat)
    AppRoutes.SELLER_CHAT_THREAD -> stringResource(R.string.seller_action_chat)
    AppRoutes.SELLER_ANALYTICS -> stringResource(R.string.seller_action_analytics)
    AppRoutes.SELLER_NOTIFICATIONS -> stringResource(R.string.seller_action_notifications)
    AppRoutes.SETTINGS -> stringResource(R.string.module_settings)
    else -> stringResource(R.string.app_name)
  }
