package com.example.features.events

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ColorLens
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.example.core.widgets.SearchBarField
import com.example.core.widgets.SectionHeader
import com.example.models.GoaWorkshop
import com.example.models.WorkshopCategory
import com.example.ui.theme.VivaGoaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkshopsScreen(
  uiState: WorkshopsUiState,
  onBack: () -> Unit,
  onSearchQueryChange: (String) -> Unit,
  onSelectCategory: (WorkshopCategory) -> Unit,
  onResetFilters: () -> Unit,
  onRefresh: () -> Unit,
  onToggleSaved: (String) -> Unit,
  onBookWorkshop: (String) -> Unit,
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
            placeholder = stringResource(R.string.workshops_search_hint),
            modifier = Modifier.padding(horizontal = 16.dp),
            testTag = "workshops_search_bar",
          )
        }

        item {
          CategoryChips(
            categories = WorkshopCategory.entries.map { it.label },
            selectedCategory = uiState.selectedCategory.label,
            onCategorySelected = { label ->
              val cat =
                WorkshopCategory.entries.firstOrNull { it.label == label } ?: WorkshopCategory.ALL
              onSelectCategory(cat)
            },
            testTagPrefix = "workshop_cat",
          )
        }

        item {
          SectionHeader(
            title = stringResource(R.string.workshops_section_title),
            subtitle = "${uiState.filteredWorkshops.size} local artisan & culinary sessions",
          )
        }

        if (uiState.isRefreshing) {
          items(3) {
            ItemCardSkeleton(modifier = Modifier.padding(horizontal = 16.dp))
          }
        } else if (uiState.filteredWorkshops.isEmpty()) {
          item {
            EmptyState(
              icon = Icons.Outlined.ColorLens,
              title = stringResource(R.string.workshops_empty_title),
              subtitle = stringResource(R.string.workshops_empty_sub),
              actionLabel = stringResource(R.string.food_filter_reset),
              onActionClick = onResetFilters,
              testTag = "workshops_reset_empty_btn",
            )
          }
        } else {
          items(items = uiState.filteredWorkshops, key = { it.id }) { workshop ->
            WorkshopCard(
              workshop = workshop,
              isBooked = workshop.id in uiState.bookedWorkshopIds,
              onToggleSaved = { onToggleSaved(workshop.id) },
              onBookNow = { onBookWorkshop(workshop.id) },
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun WorkshopCard(
  workshop: GoaWorkshop,
  isBooked: Boolean,
  onToggleSaved: () -> Unit,
  onBookNow: () -> Unit,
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
        .testTag("workshop_card_${workshop.id}"),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder.copy(alpha = 0.65f)),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().height(166.dp)) {
        Image(
          painter = painterResource(workshop.imageDrawable),
          contentDescription = workshop.title,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        Row(
          modifier = Modifier.align(Alignment.TopStart).padding(10.dp),
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primary) {
            Text(
              text = workshop.category.label,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onPrimary,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
          if (isBooked) {
            Surface(shape = CircleShape, color = extended.tealContainer) {
              Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Icon(
                  imageVector = Icons.Outlined.CheckCircle,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.secondary,
                  modifier = Modifier.size(14.dp),
                )
                Text(
                  text = stringResource(R.string.workshop_booked_badge),
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = extended.onTealContainer,
                )
              }
            }
          }
        }

        FavouriteButton(
          isFavourite = workshop.isSaved,
          onToggle = onToggleSaved,
          modifier = Modifier.align(Alignment.TopEnd).padding(8.dp),
          testTag = "workshop_save_${workshop.id}",
        )
      }

      Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.Top,
        ) {
          Text(
            text = workshop.title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f).padding(end = 8.dp),
          )
          Surface(shape = RoundedCornerShape(10.dp), color = extended.marigoldContainer) {
            Text(
              text = "₹${workshop.priceInr}",
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
              color = extended.onMarigoldContainer,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
        }

        Text(
          text = workshop.description,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Outlined.Person,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = stringResource(R.string.workshop_host_prefix, workshop.host),
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.Schedule,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.secondary,
              modifier = Modifier.size(15.dp),
            )
            Text(
              text = workshop.dateTimeLabel,
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.LocationOn,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(15.dp),
            )
            Text(
              text = workshop.place,
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Medium,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }

        Spacer(modifier = Modifier.height(2.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = stringResource(R.string.workshop_seats_left, workshop.seatsAvailable),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.secondary,
          )

          Button(
            onClick = onBookNow,
            enabled = workshop.seatsAvailable > 0,
            shape = RoundedCornerShape(24.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
            colors =
              ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
              ),
            modifier = Modifier.testTag("workshop_book_btn_${workshop.id}"),
          ) {
            Text(
              text = stringResource(R.string.workshop_book_now),
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }
      }
    }
  }
}
