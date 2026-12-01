package com.example.features.food

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.ViewAgenda
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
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
import com.example.core.widgets.FavouriteButton
import com.example.core.widgets.ItemCardSkeleton
import com.example.core.widgets.RatingStars
import com.example.core.widgets.SearchBarField
import com.example.core.widgets.SectionHeader
import com.example.models.FoodCategory
import com.example.models.FoodItem
import com.example.models.FoodPriceFilter
import com.example.models.FoodRatingFilter
import com.example.models.RecipeItem
import com.example.ui.theme.VivaGoaTheme

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FoodListScreen(
  uiState: FoodUiState,
  onBack: () -> Unit,
  onSearchQueryChange: (String) -> Unit,
  onSelectCategory: (FoodCategory) -> Unit,
  onApplyFilters: (FoodPriceFilter, FoodRatingFilter) -> Unit,
  onResetFilters: () -> Unit,
  onToggleGridView: () -> Unit,
  onRefresh: () -> Unit,
  onToggleFoodSaved: (String) -> Unit,
  onOpenFoodDetail: (String) -> Unit,
  onOpenRecipeDetail: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  var showFilterSheet by remember { mutableStateOf(false) }

  PullToRefreshBox(
    isRefreshing = uiState.isRefreshing,
    onRefresh = onRefresh,
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
  ) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
      LazyColumn(
        modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        // Search + Grid/List + Filter Bar
        item {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            SearchBarField(
              query = uiState.searchQuery,
              onQueryChange = onSearchQueryChange,
              placeholder = stringResource(R.string.food_search_hint),
              onFilterClick = { showFilterSheet = true },
              modifier = Modifier.weight(1f),
              testTag = "food_search_bar",
            )

            Surface(
              shape = CircleShape,
              color = MaterialTheme.colorScheme.surface,
              border = BorderStroke(1.dp, extended.subtleBorder),
            ) {
              IconButton(
                onClick = onToggleGridView,
                modifier =
                  Modifier.minimumInteractiveComponentSize().testTag("food_grid_list_toggle"),
              ) {
                Icon(
                  imageVector =
                    if (uiState.isGridView) Icons.Outlined.ViewAgenda
                    else Icons.Outlined.GridView,
                  contentDescription =
                    stringResource(
                      if (uiState.isGridView) R.string.food_view_list_cd
                      else R.string.food_view_grid_cd
                    ),
                  tint = MaterialTheme.colorScheme.primary,
                )
              }
            }
          }
        }

        // Category Chips
        item {
          CategoryChips(
            categories = FoodCategory.entries.map { it.label },
            selectedCategory = uiState.selectedCategory.label,
            onCategorySelected = { label ->
              val cat = FoodCategory.entries.firstOrNull { it.label == label } ?: FoodCategory.ALL
              onSelectCategory(cat)
            },
            testTagPrefix = "food_category",
          )
        }

        // Active Filter Indicator Strip
        if (uiState.activeFilterCount > 0) {
          item {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Surface(
                onClick = { showFilterSheet = true },
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Icon(
                    imageVector = Icons.Outlined.Tune,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(15.dp),
                  )
                  Text(
                    text =
                      listOf(uiState.ratingFilter, uiState.priceFilter)
                        .filter { it != FoodRatingFilter.ALL && it != FoodPriceFilter.ALL }
                        .joinToString(" · ") {
                          when (it) {
                            is FoodRatingFilter -> it.label
                            is FoodPriceFilter -> it.label
                            else -> ""
                          }
                        },
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                  )
                }
              }

              OutlinedButton(
                onClick = onResetFilters,
                shape = CircleShape,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                modifier = Modifier.height(32.dp).testTag("food_clear_filters"),
              ) {
                Text(
                  text = stringResource(R.string.food_filter_reset),
                  style = MaterialTheme.typography.labelSmall,
                )
              }
            }
          }
        }

        // Heritage Goan Recipes Horizontal Strip
        item {
          SectionHeader(
            title = stringResource(R.string.food_recipes_section),
            subtitle = stringResource(R.string.food_recipes_sub),
          )
          Spacer(modifier = Modifier.height(8.dp))
          LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            items(items = uiState.recipes, key = { it.id }) { recipe ->
              RecipeMiniCard(
                recipe = recipe,
                onClick = { onOpenRecipeDetail(recipe.id) },
              )
            }
          }
        }

        item {
          SectionHeader(
            title = stringResource(R.string.food_dishes_section),
            subtitle = "${uiState.filteredFoodItems.size} authentic dishes",
          )
        }

        if (uiState.isRefreshing) {
          items(3) {
            ItemCardSkeleton(modifier = Modifier.padding(horizontal = 16.dp))
          }
        } else if (uiState.filteredFoodItems.isEmpty()) {
          item {
            EmptyState(
              icon = Icons.Outlined.RestaurantMenu,
              title = stringResource(R.string.food_empty_title),
              subtitle = stringResource(R.string.food_empty_sub),
              actionLabel = stringResource(R.string.empty_reset_action),
              onActionClick = onResetFilters,
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        } else if (uiState.isGridView) {
          val rows = uiState.filteredFoodItems.chunked(2)
          items(items = rows, key = { pair -> pair.joinToString("_") { it.id } }) { rowItems ->
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              rowItems.forEach { item ->
                FoodGridCard(
                  item = item,
                  onClick = { onOpenFoodDetail(item.id) },
                  onToggleSaved = { onToggleFoodSaved(item.id) },
                  modifier = Modifier.weight(1f),
                )
              }
              if (rowItems.size == 1) {
                Spacer(modifier = Modifier.weight(1f))
              }
            }
          }
        } else {
          items(items = uiState.filteredFoodItems, key = { it.id }) { item ->
            FoodListCard(
              item = item,
              onClick = { onOpenFoodDetail(item.id) },
              onToggleSaved = { onToggleFoodSaved(item.id) },
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        }
      }
    }
  }

  if (showFilterSheet) {
    FoodFilterBottomSheet(
      currentPrice = uiState.priceFilter,
      currentRating = uiState.ratingFilter,
      onDismiss = { showFilterSheet = false },
      onReset = {
        onApplyFilters(FoodPriceFilter.ALL, FoodRatingFilter.ALL)
        showFilterSheet = false
      },
      onApply = { price, rating ->
        onApplyFilters(price, rating)
        showFilterSheet = false
      },
    )
  }
}

@Composable
private fun RecipeMiniCard(
  recipe: RecipeItem,
  onClick: () -> Unit,
) {
  val extended = VivaGoaTheme.extendedColors
  Surface(
    modifier =
      Modifier.width(230.dp)
        .shadow(
          elevation = 4.dp,
          shape = MaterialTheme.shapes.medium,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        )
        .clip(MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
        .testTag("recipe_card_${recipe.id}"),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder.copy(alpha = 0.7f)),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().height(112.dp)) {
        Image(
          painter = painterResource(id = recipe.drawableRes),
          contentDescription = recipe.title,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        Surface(
          shape = CircleShape,
          color = extended.marigoldContainer.copy(alpha = 0.94f),
          modifier = Modifier.align(Alignment.TopStart).padding(8.dp),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.MenuBook,
              contentDescription = null,
              tint = extended.onMarigoldContainer,
              modifier = Modifier.size(13.dp),
            )
            Text(
              text = "${recipe.prepTime} + ${recipe.cookTime}",
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.SemiBold,
              color = extended.onMarigoldContainer,
            )
          }
        }
      }

      Column(
        modifier = Modifier.padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Text(
          text = recipe.title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Text(
          text = stringResource(R.string.recipe_by_author, recipe.authorName),
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.primary,
        )
        RatingStars(
          rating = recipe.rating,
          reviewCount = recipe.reviewCount,
          starSize = 14.dp,
        )
      }
    }
  }
}

@Composable
private fun FoodListCard(
  item: FoodItem,
  onClick: () -> Unit,
  onToggleSaved: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  Surface(
    modifier =
      modifier
        .fillMaxWidth()
        .shadow(
          elevation = 4.dp,
          shape = MaterialTheme.shapes.medium,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        )
        .clip(MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
        .testTag("food_list_card_${item.id}"),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder.copy(alpha = 0.7f)),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().height(168.dp)) {
        Image(
          painter = painterResource(id = item.drawableList.first()),
          contentDescription = item.name,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        Surface(
          shape = CircleShape,
          color = extended.tealContainer.copy(alpha = 0.94f),
          modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
        ) {
          Text(
            text = item.category.label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = extended.onTealContainer,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }
        FavouriteButton(
          isFavourite = item.isSaved,
          onToggle = onToggleSaved,
          modifier = Modifier.align(Alignment.TopEnd).padding(6.dp),
          testTag = "food_fav_${item.id}",
        )
      }

      Column(
        modifier = Modifier.padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.Top,
        ) {
          Text(
            text = item.name,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "₹${item.priceInr}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
          )
        }

        Text(
          text = item.vendorName,
          style = MaterialTheme.typography.labelMedium,
          color = extended.teal,
          fontWeight = FontWeight.SemiBold,
        )

        Text(
          text = item.description,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )

        Row(
          modifier = Modifier.fillMaxWidth().padding(top = 2.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f, fill = false),
          ) {
            Icon(
              imageVector = Icons.Outlined.LocationOn,
              contentDescription = null,
              tint = extended.teal,
              modifier = Modifier.size(15.dp),
            )
            Spacer(modifier = Modifier.width(3.dp))
            Text(
              text = item.location,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
          RatingStars(
            rating = item.rating,
            reviewCount = item.reviewCount,
            starSize = 15.dp,
          )
        }
      }
    }
  }
}

@Composable
private fun FoodGridCard(
  item: FoodItem,
  onClick: () -> Unit,
  onToggleSaved: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  Surface(
    modifier =
      modifier
        .shadow(
          elevation = 4.dp,
          shape = MaterialTheme.shapes.medium,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        )
        .clip(MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
        .testTag("food_grid_card_${item.id}"),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder.copy(alpha = 0.7f)),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().height(124.dp)) {
        Image(
          painter = painterResource(id = item.drawableList.first()),
          contentDescription = item.name,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        FavouriteButton(
          isFavourite = item.isSaved,
          onToggle = onToggleSaved,
          modifier = Modifier.align(Alignment.TopEnd).padding(4.dp),
          testTag = "food_grid_fav_${item.id}",
        )
      }

      Column(
        modifier = Modifier.padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Text(
          text = item.name,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Text(
          text = item.location,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "₹${item.priceInr}",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
          )
          RatingStars(
            rating = item.rating,
            showNumericRating = true,
            starSize = 13.dp,
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun FoodFilterBottomSheet(
  currentPrice: FoodPriceFilter,
  currentRating: FoodRatingFilter,
  onDismiss: () -> Unit,
  onReset: () -> Unit,
  onApply: (FoodPriceFilter, FoodRatingFilter) -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  var draftPrice by remember { mutableStateOf(currentPrice) }
  var draftRating by remember { mutableStateOf(currentRating) }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = MaterialTheme.colorScheme.surface,
    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 20.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = Icons.Outlined.Restaurant,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = stringResource(R.string.food_filter_sheet_title),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
          )
        }
      }

      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
          text = stringResource(R.string.food_filter_rating),
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.SemiBold,
        )
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          FoodRatingFilter.entries.forEach { option ->
            val selected = draftRating == option
            FilterChip(
              selected = selected,
              onClick = { draftRating = option },
              label = { Text(option.label) },
              shape = CircleShape,
              colors =
                FilterChipDefaults.filterChipColors(
                  selectedContainerColor = MaterialTheme.colorScheme.primary,
                  selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                ),
            )
          }
        }
      }

      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
          text = stringResource(R.string.food_filter_price),
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.SemiBold,
        )
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          FoodPriceFilter.entries.forEach { option ->
            val selected = draftPrice == option
            FilterChip(
              selected = selected,
              onClick = { draftPrice = option },
              label = { Text(option.label) },
              shape = CircleShape,
              colors =
                FilterChipDefaults.filterChipColors(
                  selectedContainerColor = MaterialTheme.colorScheme.primary,
                  selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                ),
            )
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        OutlinedButton(
          onClick = onReset,
          shape = RoundedCornerShape(24.dp),
          modifier = Modifier.weight(1f).height(48.dp).testTag("food_filter_reset_btn"),
        ) {
          Text(stringResource(R.string.food_filter_reset))
        }
        Button(
          onClick = { onApply(draftPrice, draftRating) },
          shape = RoundedCornerShape(24.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primary,
              contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
          modifier = Modifier.weight(1.4f).height(48.dp).testTag("food_filter_apply_btn"),
        ) {
          Text(stringResource(R.string.food_filter_apply))
        }
      }
    }
  }
}
