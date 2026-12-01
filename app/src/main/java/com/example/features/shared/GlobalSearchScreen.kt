package com.example.features.shared

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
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
import com.example.core.widgets.CategoryChips
import com.example.core.widgets.EmptyState
import com.example.core.widgets.RatingStars
import com.example.core.widgets.SearchBarField
import com.example.core.widgets.SectionHeader
import com.example.models.SearchModuleFilter
import com.example.ui.theme.VivaGoaTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GlobalSearchScreen(
  uiState: SharedUiState,
  onSearchQueryChange: (String) -> Unit,
  onSubmitSearch: () -> Unit,
  onApplyRecentSearch: (String) -> Unit,
  onRemoveRecentSearch: (String) -> Unit,
  onClearRecentSearches: () -> Unit,
  onSelectFilter: (SearchModuleFilter) -> Unit,
  onResetSearch: () -> Unit,
  onOpenFoodDetail: (String) -> Unit,
  onOpenRecipeDetail: (String) -> Unit,
  onOpenCultureDetail: (String) -> Unit,
  onOpenHandicraftDetail: (String) -> Unit,
  onOpenEventDetail: (String) -> Unit,
  onOpenWorkshops: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
      contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        SearchBarField(
          query = uiState.searchQuery,
          onQueryChange = onSearchQueryChange,
          onSearch = onSubmitSearch,
          placeholder = stringResource(R.string.search_global_hint),
          modifier = Modifier.padding(horizontal = 16.dp),
          testTag = "global_search_bar",
        )
      }

      item {
        CategoryChips(
          categories = SearchModuleFilter.entries.map { it.label },
          selectedCategory = uiState.selectedSearchFilter.label,
          onCategorySelected = { label ->
            val filter =
              SearchModuleFilter.entries.firstOrNull { it.label == label }
                ?: SearchModuleFilter.ALL
            onSelectFilter(filter)
          },
          testTagPrefix = "global_search_filter",
        )
      }

      if (uiState.searchQuery.isBlank() && uiState.recentSearches.isNotEmpty()) {
        item {
          Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = stringResource(R.string.search_recent_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
              )
              TextButton(
                onClick = onClearRecentSearches,
                modifier =
                  Modifier.minimumInteractiveComponentSize().testTag("search_clear_recent_btn"),
              ) {
                Text(text = stringResource(R.string.search_clear_all))
              }
            }

            FlowRow(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              uiState.recentSearches.forEach { term ->
                InputChip(
                  selected = false,
                  onClick = { onApplyRecentSearch(term) },
                  label = { Text(term, style = MaterialTheme.typography.labelLarge) },
                  leadingIcon = {
                    Icon(
                      imageVector = Icons.Outlined.History,
                      contentDescription = null,
                      modifier = Modifier.size(16.dp),
                    )
                  },
                  trailingIcon = {
                    IconButton(
                      onClick = { onRemoveRecentSearch(term) },
                      modifier = Modifier.size(20.dp).testTag("remove_recent_$term"),
                    ) {
                      Icon(
                        imageVector = Icons.Outlined.Close,
                        contentDescription = "Remove $term",
                        modifier = Modifier.size(14.dp),
                      )
                    }
                  },
                  colors =
                    InputChipDefaults.inputChipColors(
                      containerColor = MaterialTheme.colorScheme.surface,
                      labelColor = MaterialTheme.colorScheme.onSurface,
                    ),
                  modifier = Modifier.testTag("recent_chip_$term"),
                )
              }
            }
          }
        }
      }

      if (!uiState.hasAnySearchResults) {
        item {
          EmptyState(
            icon = Icons.Outlined.SearchOff,
            title = stringResource(R.string.search_empty_title),
            subtitle = stringResource(R.string.search_empty_sub),
            actionLabel = stringResource(R.string.food_filter_reset),
            onActionClick = onResetSearch,
            testTag = "global_search_reset_btn",
          )
        }
      } else {
        if (uiState.matchedFood.isNotEmpty()) {
          item {
            SectionHeader(
              title = stringResource(R.string.search_group_food),
              subtitle = "${uiState.matchedFood.size} matches",
            )
          }
          items(items = uiState.matchedFood, key = { "sf_${it.id}" }) { dish ->
            SearchResultRowCard(
              title = dish.name,
              subtitle = "${dish.vendorName} • ${dish.location}",
              badge = "₹${dish.priceInr}",
              rating = dish.rating,
              imageRes = dish.drawableList.first(),
              onClick = {
                onSubmitSearch()
                onOpenFoodDetail(dish.id)
              },
              testTag = "search_result_food_${dish.id}",
            )
          }
        }

        if (uiState.matchedRecipes.isNotEmpty()) {
          item {
            SectionHeader(
              title = stringResource(R.string.search_group_recipes),
              subtitle = "${uiState.matchedRecipes.size} matches",
            )
          }
          items(items = uiState.matchedRecipes, key = { "sr_${it.id}" }) { recipe ->
            SearchResultRowCard(
              title = recipe.title,
              subtitle = "By ${recipe.authorName} • ${recipe.cookTime}",
              badge = recipe.servings,
              rating = recipe.rating,
              imageRes = recipe.drawableRes,
              onClick = {
                onSubmitSearch()
                onOpenRecipeDetail(recipe.id)
              },
              testTag = "search_result_recipe_${recipe.id}",
            )
          }
        }

        if (uiState.matchedCulture.isNotEmpty()) {
          item {
            SectionHeader(
              title = stringResource(R.string.search_group_culture),
              subtitle = "${uiState.matchedCulture.size} matches",
            )
          }
          items(items = uiState.matchedCulture, key = { "sc_${it.id}" }) { culture ->
            SearchResultRowCard(
              title = culture.title,
              subtitle = "${culture.category.label} • ${culture.location}",
              badge = culture.category.label,
              rating = culture.rating,
              imageRes = culture.drawableList.first(),
              onClick = {
                onSubmitSearch()
                onOpenCultureDetail(culture.id)
              },
              testTag = "search_result_culture_${culture.id}",
            )
          }
        }

        if (uiState.matchedHandicrafts.isNotEmpty()) {
          item {
            SectionHeader(
              title = stringResource(R.string.search_group_handicrafts),
              subtitle = "${uiState.matchedHandicrafts.size} matches",
            )
          }
          items(items = uiState.matchedHandicrafts, key = { "sh_${it.id}" }) { craft ->
            SearchResultRowCard(
              title = craft.name,
              subtitle = "${craft.artisan.name} • ${craft.location}",
              badge = "₹${craft.priceInr}",
              rating = craft.rating,
              imageRes = craft.drawableList.first(),
              onClick = {
                onSubmitSearch()
                onOpenHandicraftDetail(craft.id)
              },
              testTag = "search_result_craft_${craft.id}",
            )
          }
        }

        if (uiState.matchedEvents.isNotEmpty()) {
          item {
            SectionHeader(
              title = stringResource(R.string.search_group_events),
              subtitle = "${uiState.matchedEvents.size} matches",
            )
          }
          items(items = uiState.matchedEvents, key = { "se_${it.id}" }) { event ->
            SearchResultRowCard(
              title = event.title,
              subtitle = "${event.dateLabel} • ${event.village}",
              badge = event.category.label,
              rating = event.rating,
              imageRes = event.posterDrawable,
              onClick = {
                onSubmitSearch()
                onOpenEventDetail(event.id)
              },
              testTag = "search_result_event_${event.id}",
            )
          }
        }

        if (uiState.matchedWorkshops.isNotEmpty()) {
          item {
            SectionHeader(
              title = stringResource(R.string.search_group_workshops),
              subtitle = "${uiState.matchedWorkshops.size} matches",
            )
          }
          items(items = uiState.matchedWorkshops, key = { "sw_${it.id}" }) { ws ->
            SearchResultRowCard(
              title = ws.title,
              subtitle = "${ws.host} • ${ws.place}",
              badge = "₹${ws.priceInr}",
              rating = null,
              imageRes = ws.imageDrawable,
              onClick = {
                onSubmitSearch()
                onOpenWorkshops()
              },
              testTag = "search_result_ws_${ws.id}",
            )
          }
        }
      }
    }
  }
}

@Composable
private fun SearchResultRowCard(
  title: String,
  subtitle: String,
  badge: String,
  rating: Double?,
  imageRes: Int,
  onClick: () -> Unit,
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
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
            Text(
              text = badge,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.SemiBold,
              color = MaterialTheme.colorScheme.onPrimaryContainer,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
            )
          }
          if (rating != null) {
            RatingStars(rating = rating, showNumericRating = true, starSize = 13.dp)
          }
        }
      }

      Spacer(modifier = Modifier.width(4.dp))
      Icon(
        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
