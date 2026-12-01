package com.example.features.shared

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.EmptyState
import com.example.core.widgets.FavouriteButton
import com.example.core.widgets.RatingStars
import com.example.core.widgets.SectionHeader
import com.example.ui.theme.VivaGoaTheme

@Composable
fun SavedScreen(
  uiState: SharedUiState,
  onBack: () -> Unit,
  onExploreFood: () -> Unit,
  onOpenFoodDetail: (String) -> Unit,
  onToggleFoodSaved: (String) -> Unit,
  onOpenRecipeDetail: (String) -> Unit,
  onToggleRecipeSaved: (String) -> Unit,
  onOpenCultureDetail: (String) -> Unit,
  onToggleCultureSaved: (String) -> Unit,
  onOpenHandicraftDetail: (String) -> Unit,
  onToggleHandicraftSaved: (String) -> Unit,
  onOpenEventDetail: (String) -> Unit,
  onToggleEventSaved: (String) -> Unit,
  onOpenWorkshops: () -> Unit,
  onToggleWorkshopSaved: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
      contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        Text(
          text = stringResource(R.string.saved_screen_subtitle, uiState.totalSavedCount),
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.SemiBold,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.padding(horizontal = 16.dp),
        )
      }

      if (uiState.totalSavedCount == 0) {
        item {
          EmptyState(
            icon = Icons.Outlined.BookmarkBorder,
            title = stringResource(R.string.saved_empty_title),
            subtitle = stringResource(R.string.saved_empty_sub),
            actionLabel = stringResource(R.string.saved_explore_food),
            onActionClick = onExploreFood,
            testTag = "saved_explore_food_btn",
          )
        }
      } else {
        if (uiState.savedFood.isNotEmpty()) {
          item { SectionHeader(title = stringResource(R.string.search_group_food)) }
          items(items = uiState.savedFood, key = { "saved_food_${it.id}" }) { dish ->
            SavedRowCard(
              title = dish.name,
              subtitle = "${dish.vendorName} • ₹${dish.priceInr}",
              rating = dish.rating,
              imageRes = dish.drawableList.first(),
              onClick = { onOpenFoodDetail(dish.id) },
              onToggleSaved = { onToggleFoodSaved(dish.id) },
              testTag = "saved_food_card_${dish.id}",
            )
          }
        }

        if (uiState.savedRecipes.isNotEmpty()) {
          item { SectionHeader(title = stringResource(R.string.search_group_recipes)) }
          items(items = uiState.savedRecipes, key = { "saved_recipe_${it.id}" }) { recipe ->
            SavedRowCard(
              title = recipe.title,
              subtitle = "By ${recipe.authorName} • ${recipe.cookTime}",
              rating = recipe.rating,
              imageRes = recipe.drawableRes,
              onClick = { onOpenRecipeDetail(recipe.id) },
              onToggleSaved = { onToggleRecipeSaved(recipe.id) },
              testTag = "saved_recipe_card_${recipe.id}",
            )
          }
        }

        if (uiState.savedCulture.isNotEmpty()) {
          item { SectionHeader(title = stringResource(R.string.search_group_culture)) }
          items(items = uiState.savedCulture, key = { "saved_cult_${it.id}" }) { culture ->
            SavedRowCard(
              title = culture.title,
              subtitle = "${culture.category.label} • ${culture.location}",
              rating = culture.rating,
              imageRes = culture.drawableList.first(),
              onClick = { onOpenCultureDetail(culture.id) },
              onToggleSaved = { onToggleCultureSaved(culture.id) },
              testTag = "saved_culture_card_${culture.id}",
            )
          }
        }

        if (uiState.savedHandicrafts.isNotEmpty()) {
          item { SectionHeader(title = stringResource(R.string.search_group_handicrafts)) }
          items(items = uiState.savedHandicrafts, key = { "saved_craft_${it.id}" }) { craft ->
            SavedRowCard(
              title = craft.name,
              subtitle = "${craft.artisan.name} • ₹${craft.priceInr}",
              rating = craft.rating,
              imageRes = craft.drawableList.first(),
              onClick = { onOpenHandicraftDetail(craft.id) },
              onToggleSaved = { onToggleHandicraftSaved(craft.id) },
              testTag = "saved_craft_card_${craft.id}",
            )
          }
        }

        if (uiState.savedEvents.isNotEmpty()) {
          item { SectionHeader(title = stringResource(R.string.search_group_events)) }
          items(items = uiState.savedEvents, key = { "saved_event_${it.id}" }) { event ->
            SavedRowCard(
              title = event.title,
              subtitle = "${event.dateLabel} • ${event.village}",
              rating = event.rating,
              imageRes = event.posterDrawable,
              onClick = { onOpenEventDetail(event.id) },
              onToggleSaved = { onToggleEventSaved(event.id) },
              testTag = "saved_event_card_${event.id}",
            )
          }
        }

        if (uiState.savedWorkshops.isNotEmpty()) {
          item { SectionHeader(title = stringResource(R.string.search_group_workshops)) }
          items(items = uiState.savedWorkshops, key = { "saved_ws_${it.id}" }) { ws ->
            SavedRowCard(
              title = ws.title,
              subtitle = "${ws.host} • ₹${ws.priceInr}",
              rating = null,
              imageRes = ws.imageDrawable,
              onClick = onOpenWorkshops,
              onToggleSaved = { onToggleWorkshopSaved(ws.id) },
              testTag = "saved_ws_card_${ws.id}",
            )
          }
        }
      }
    }
  }
}

@Composable
private fun SavedRowCard(
  title: String,
  subtitle: String,
  rating: Double?,
  imageRes: Int,
  onClick: () -> Unit,
  onToggleSaved: () -> Unit,
  testTag: String,
) {
  val extended = VivaGoaTheme.extendedColors
  Surface(
    modifier =
      Modifier.fillMaxWidth()
        .padding(horizontal = 16.dp)
        .clip(MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
        .testTag(testTag),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder),
  ) {
    Row(
      modifier = Modifier.padding(12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Image(
        painter = painterResource(imageRes),
        contentDescription = title,
        contentScale = ContentScale.Crop,
        modifier = Modifier.size(64.dp).clip(RoundedCornerShape(12.dp)),
      )

      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        if (rating != null) {
          RatingStars(rating = rating, starSize = 13.dp)
        }
      }

      FavouriteButton(
        isFavourite = true,
        onToggle = onToggleSaved,
        showBackdrop = false,
        testTag = "${testTag}_unsave",
      )
    }
  }
}
