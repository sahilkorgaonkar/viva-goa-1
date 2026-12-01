package com.example.features.handicrafts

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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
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
import com.example.models.CraftAvailability
import com.example.models.HandicraftCategory
import com.example.models.HandicraftItem
import com.example.ui.theme.VivaGoaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HandicraftsListScreen(
  uiState: HandicraftsUiState,
  onBack: () -> Unit,
  onSearchQueryChange: (String) -> Unit,
  onSelectCategory: (HandicraftCategory) -> Unit,
  onResetFilters: () -> Unit,
  onRefresh: () -> Unit,
  onToggleSaved: (String) -> Unit,
  onOpenCraftDetail: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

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
        item {
          SearchBarField(
            query = uiState.searchQuery,
            onQueryChange = onSearchQueryChange,
            placeholder = stringResource(R.string.crafts_search_hint),
            modifier = Modifier.padding(horizontal = 16.dp),
            testTag = "crafts_search_bar",
          )
        }

        item {
          CategoryChips(
            categories = HandicraftCategory.entries.map { it.label },
            selectedCategory = uiState.selectedCategory.label,
            onCategorySelected = { label ->
              val cat =
                HandicraftCategory.entries.firstOrNull { it.label == label }
                  ?: HandicraftCategory.ALL
              onSelectCategory(cat)
            },
            testTagPrefix = "crafts_category",
          )
        }

        item {
          SectionHeader(
            title = stringResource(R.string.crafts_section_title),
            subtitle = "${uiState.filteredCrafts.size} handcrafted items",
          )
        }

        if (uiState.isRefreshing) {
          items(2) {
            ItemCardSkeleton(modifier = Modifier.padding(horizontal = 16.dp))
          }
        } else if (uiState.filteredCrafts.isEmpty()) {
          item {
            EmptyState(
              icon = Icons.Outlined.Palette,
              title = stringResource(R.string.crafts_empty_title),
              subtitle = stringResource(R.string.crafts_empty_sub),
              actionLabel = stringResource(R.string.empty_reset_action),
              onActionClick = onResetFilters,
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        } else {
          items(items = uiState.filteredCrafts, key = { it.id }) { item ->
            HandicraftCard(
              item = item,
              onClick = { onOpenCraftDetail(item.id) },
              onToggleSaved = { onToggleSaved(item.id) },
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun HandicraftCard(
  item: HandicraftItem,
  onClick: () -> Unit,
  onToggleSaved: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  val (availBg, availFg) =
    when (item.availability) {
      CraftAvailability.IN_STOCK -> extended.tealContainer to extended.onTealContainer
      CraftAvailability.MADE_TO_ORDER ->
        MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
      CraftAvailability.LIMITED_BATCH -> extended.marigoldContainer to extended.onMarigoldContainer
    }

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
        .testTag("craft_card_${item.id}"),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder.copy(alpha = 0.7f)),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().height(164.dp)) {
        Image(
          painter = painterResource(id = item.drawableList.first()),
          contentDescription = item.name,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )

        Surface(
          shape = CircleShape,
          color = availBg.copy(alpha = 0.95f),
          modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
        ) {
          Text(
            text = item.availability.label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = availFg,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }

        FavouriteButton(
          isFavourite = item.isSaved,
          onToggle = onToggleSaved,
          modifier = Modifier.align(Alignment.TopEnd).padding(6.dp),
          testTag = "craft_fav_${item.id}",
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
          text = "By ${item.artisan.name} · ${item.category.label}",
          style = MaterialTheme.typography.labelMedium,
          color = extended.teal,
          fontWeight = FontWeight.SemiBold,
        )

        Text(
          text = item.shortDescription,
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
          Row(verticalAlignment = Alignment.CenterVertically) {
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
            )
          }
          RatingStars(
            rating = item.rating,
            reviewCount = item.reviewCount,
            starSize = 14.dp,
          )
        }
      }
    }
  }
}
