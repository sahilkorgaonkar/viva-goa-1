package com.example.features.shell

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.CategoryChips
import com.example.core.widgets.EmptyState
import com.example.core.widgets.ItemBadgeTone
import com.example.core.widgets.ItemCard
import com.example.core.widgets.ItemCardSkeleton
import com.example.core.widgets.RatingStars
import com.example.core.widgets.ReviewTile
import com.example.core.widgets.SearchBarField
import com.example.core.widgets.SectionHeader
import com.example.ui.theme.VivaGoaTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private data class Step1PreviewItem(
  val id: String,
  val title: String,
  val subtitle: String,
  val category: String,
  val location: String,
  val priceText: String?,
  val rating: Double,
  val reviewCount: Int,
  val badgeTone: ItemBadgeTone,
  val icon: ImageVector,
)

private val step1PreviewItems =
  listOf(
    Step1PreviewItem(
      id = "food_fish_curry",
      title = "Goan Fish Curry Rice",
      subtitle = "Tangy coconut-tamarind xitt-kodi cooked fresh in a traditional clay pot.",
      category = "Food",
      location = "Panjim, North Goa",
      priceText = "₹280",
      rating = 4.9,
      reviewCount = 142,
      badgeTone = ItemBadgeTone.TEAL,
      icon = Icons.Outlined.Restaurant,
    ),
    Step1PreviewItem(
      id = "craft_kunbi_saree",
      title = "Handwoven Kunbi Saree",
      subtitle = "Authentic red-and-white checkered heritage cotton weave by local artisans.",
      category = "Handicrafts",
      location = "Margao, South Goa",
      priceText = "₹2,450",
      rating = 4.8,
      reviewCount = 64,
      badgeTone = ItemBadgeTone.MARIGOLD,
      icon = Icons.Outlined.Palette,
    ),
    Step1PreviewItem(
      id = "event_sao_joao",
      title = "Sao Joao Monsoon Festival",
      subtitle = "Kopel flower crowns, folk songs, and community feasts celebrating the rains.",
      category = "Events",
      location = "Siolim, Bardez",
      priceText = "Free Entry",
      rating = 4.9,
      reviewCount = 210,
      badgeTone = ItemBadgeTone.PRIMARY,
      icon = Icons.Outlined.Celebration,
    ),
  )

private val step1Categories = listOf("All", "Food", "Culture", "Handicrafts", "Events")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeShellScreen(
  onOpenModule: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  var query by remember { mutableStateOf("") }
  var selectedCategory by remember { mutableStateOf("All") }
  var showSkeletons by remember { mutableStateOf(false) }
  var isRefreshing by remember { mutableStateOf(false) }
  var userSelectedRating by remember { mutableIntStateOf(5) }
  val favouriteMap = remember {
    mutableStateMapOf("food_fish_curry" to true, "craft_kunbi_saree" to false, "event_sao_joao" to true)
  }
  val scope = rememberCoroutineScope()

  val filteredItems =
    remember(query, selectedCategory) {
      step1PreviewItems.filter { item ->
        val matchesCategory =
          selectedCategory == "All" || item.category.equals(selectedCategory, ignoreCase = true)
        val matchesQuery =
          query.isBlank() ||
            item.title.contains(query, ignoreCase = true) ||
            item.subtitle.contains(query, ignoreCase = true) ||
            item.location.contains(query, ignoreCase = true)
        matchesCategory && matchesQuery
      }
    }

  PullToRefreshBox(
    isRefreshing = isRefreshing,
    onRefresh = {
      scope.launch {
        isRefreshing = true
        showSkeletons = true
        delay(650)
        showSkeletons = false
        isRefreshing = false
      }
    },
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
  ) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
      LazyColumn(
        modifier = Modifier.widthIn(max = 600.dp).fillMaxSize(),
        contentPadding = PaddingValues(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        item {
          Surface(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, extended.subtleBorder),
          ) {
            Column(
              modifier =
                Modifier.fillMaxWidth()
                  .background(
                    Brush.linearGradient(
                      colors = listOf(extended.sunsetDeep, extended.sunsetMid, extended.sunsetWarm)
                    )
                  )
                  .padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.16f),
              ) {
                Text(
                  text = stringResource(R.string.step1_banner_badge),
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onPrimary,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
              }
              Text(
                text = stringResource(R.string.step1_welcome_title),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary,
              )
              Text(
                text = stringResource(R.string.step1_welcome_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.88f),
              )
              OutlinedButton(
                onClick = { showSkeletons = !showSkeletons },
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.55f)),
                colors =
                  ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.onPrimary
                  ),
                modifier = Modifier.padding(top = 4.dp).testTag("toggle_skeleton_button"),
              ) {
                Text(
                  text = stringResource(R.string.step1_toggle_skeleton),
                  style = MaterialTheme.typography.labelMedium,
                )
              }
            }
          }
        }

        item {
          SearchBarField(
            query = query,
            onQueryChange = { query = it },
            modifier = Modifier.padding(horizontal = 16.dp),
            testTag = "home_shell_search",
          )
        }

        item {
          CategoryChips(
            categories = step1Categories,
            selectedCategory = selectedCategory,
            onCategorySelected = { selectedCategory = it },
            testTagPrefix = "home_shell_chip",
          )
        }

        item {
          SectionHeader(
            title = stringResource(R.string.step1_section_featured),
            subtitle = stringResource(R.string.step1_section_featured_sub),
            onActionClick = { onOpenModule("food") },
            testTag = "home_shell_see_all",
          )
        }

        if (showSkeletons) {
          items(2) {
            ItemCardSkeleton(modifier = Modifier.padding(horizontal = 16.dp))
          }
        } else if (filteredItems.isEmpty()) {
          item {
            EmptyState(
              icon = Icons.Outlined.SearchOff,
              actionLabel = stringResource(R.string.empty_reset_action),
              onActionClick = {
                query = ""
                selectedCategory = "All"
              },
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        } else {
          items(items = filteredItems, key = { it.id }) { item ->
            val isFav = favouriteMap[item.id] == true
            ItemCard(
              title = item.title,
              subtitle = item.subtitle,
              onClick = { onOpenModule(item.category.lowercase()) },
              fallbackIcon = item.icon,
              location = item.location,
              badgeText = item.category,
              badgeTone = item.badgeTone,
              priceText = item.priceText,
              rating = item.rating,
              reviewCount = item.reviewCount,
              isFavourite = isFav,
              onToggleFavourite = { favouriteMap[item.id] = !isFav },
              modifier = Modifier.padding(horizontal = 16.dp),
              testTag = "preview_card_${item.id}",
            )
          }
        }

        item {
          SectionHeader(
            title = stringResource(R.string.step1_section_reviews),
            modifier = Modifier.padding(top = 4.dp),
          )
        }

        item {
          Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            ReviewTile(
              authorName = "Maria Fernandes",
              dateLabel = "2 days ago · Panaji",
              rating = userSelectedRating.toDouble(),
              comment =
                "Authentic Goan flavours and warm community spirit! Love seeing local recipes and artisans in one place.",
              tagLabel = "Verified Local",
            )
            Surface(
              shape = MaterialTheme.shapes.medium,
              color = MaterialTheme.colorScheme.surface,
              border = BorderStroke(0.75.dp, extended.subtleBorder),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text(
                  text = "Tap stars to test RatingStars:",
                  style = MaterialTheme.typography.labelLarge,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                RatingStars(
                  rating = userSelectedRating.toDouble(),
                  starSize = 24.dp,
                  onRatingSelected = { userSelectedRating = it },
                  testTagPrefix = "demo_rating_star",
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun ModuleShellPlaceholderScreen(
  title: String,
  icon: ImageVector,
  onBackToHome: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(24.dp),
    contentAlignment = Alignment.Center,
  ) {
    Surface(
      modifier = Modifier.widthIn(max = 520.dp).fillMaxWidth(),
      shape = MaterialTheme.shapes.large,
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, extended.subtleBorder),
    ) {
      Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Box(
          modifier =
            Modifier.size(72.dp)
              .clip(CircleShape)
              .background(MaterialTheme.colorScheme.primaryContainer),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = icon,
            contentDescription = title,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(34.dp),
          )
        }

        Surface(
          shape = CircleShape,
          color = extended.tealContainer,
        ) {
          Text(
            text = stringResource(R.string.step1_placeholder_badge),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = extended.onTealContainer,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
          )
        }

        Text(
          text = title,
          style = MaterialTheme.typography.headlineSmall,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
          textAlign = TextAlign.Center,
        )

        Text(
          text = stringResource(R.string.step1_placeholder_desc, title),
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(4.dp))

        Button(
          onClick = onBackToHome,
          shape = RoundedCornerShape(24.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primary,
              contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
          modifier = Modifier.testTag("placeholder_back_home"),
        ) {
          Text(
            text = stringResource(R.string.step1_back_to_home),
            style = MaterialTheme.typography.labelLarge,
          )
        }
      }
    }
  }
}
