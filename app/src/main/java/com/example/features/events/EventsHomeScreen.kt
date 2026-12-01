package com.example.features.events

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.ColorLens
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.ViewAgenda
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
import com.example.models.EventCategory
import com.example.models.GoaEvent
import com.example.ui.theme.VivaGoaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventsHomeScreen(
  uiState: EventsUiState,
  onBack: () -> Unit,
  onSearchQueryChange: (String) -> Unit,
  onSelectCategory: (EventCategory) -> Unit,
  onToggleCalendarView: () -> Unit,
  onSelectDay: (Int?) -> Unit,
  onResetFilters: () -> Unit,
  onRefresh: () -> Unit,
  onToggleReminder: (String) -> Unit,
  onToggleSaved: (String) -> Unit,
  onOpenEventDetail: (String) -> Unit,
  onOpenWorkshops: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors

  PullToRefreshBox(
    isRefreshing = uiState.isRefreshing,
    onRefresh = onRefresh,
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
  ) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
      LazyColumn(
        modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        item {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            SearchBarField(
              query = uiState.searchQuery,
              onQueryChange = onSearchQueryChange,
              placeholder = stringResource(R.string.events_search_hint),
              modifier = Modifier.weight(1f),
              testTag = "events_search_bar",
            )

            FilledTonalButton(
              onClick = onToggleCalendarView,
              shape = RoundedCornerShape(24.dp),
              contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
              modifier =
                Modifier.minimumInteractiveComponentSize().testTag("events_calendar_toggle"),
            ) {
              Icon(
                imageVector =
                  if (uiState.isCalendarView) Icons.Outlined.ViewAgenda
                  else Icons.Outlined.CalendarMonth,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text =
                  stringResource(
                    if (uiState.isCalendarView) R.string.events_calendar_toggle_off
                    else R.string.events_calendar_toggle_on
                  ),
                style = MaterialTheme.typography.labelLarge,
              )
            }
          }
        }

        item {
          CategoryChips(
            categories = EventCategory.entries.map { it.label },
            selectedCategory = uiState.selectedCategory.label,
            onCategorySelected = { label ->
              val cat = EventCategory.entries.firstOrNull { it.label == label } ?: EventCategory.ALL
              onSelectCategory(cat)
            },
            testTagPrefix = "event_cat",
          )
        }

        if (uiState.isCalendarView) {
          item {
            MarchCalendarPanel(
              eventDays = uiState.eventDaysInMarch,
              selectedDay = uiState.selectedDayOfMonth,
              onSelectDay = onSelectDay,
            )
          }
        }

        if (!uiState.isCalendarView && uiState.upcomingEvents.isNotEmpty()) {
          item {
            SectionHeader(
              title = stringResource(R.string.events_upcoming_section),
              subtitle = stringResource(R.string.events_upcoming_sub),
            )
          }

          item {
            LazyRow(
              contentPadding = PaddingValues(horizontal = 16.dp),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              items(items = uiState.upcomingEvents, key = { "up_${it.id}" }) { event ->
                UpcomingEventCard(
                  event = event,
                  onClick = { onOpenEventDetail(event.id) },
                  onToggleReminder = { onToggleReminder(event.id) },
                )
              }
            }
          }
        }

        item {
          WorkshopsBannerCard(
            onOpenWorkshops = onOpenWorkshops,
            modifier = Modifier.padding(horizontal = 16.dp),
          )
        }

        item {
          SectionHeader(
            title =
              if (uiState.isCalendarView && uiState.selectedDayOfMonth != null) {
                "Events on ${uiState.selectedDayOfMonth} Mar 2027"
              } else {
                stringResource(R.string.events_near_you_section)
              },
            subtitle = "${uiState.filteredEvents.size} Goan gatherings & festivals",
          )
        }

        if (uiState.isRefreshing) {
          items(3) {
            ItemCardSkeleton(modifier = Modifier.padding(horizontal = 16.dp))
          }
        } else if (uiState.filteredEvents.isEmpty()) {
          item {
            EmptyState(
              icon = Icons.Outlined.Celebration,
              title = stringResource(R.string.events_empty_title),
              subtitle = stringResource(R.string.events_empty_sub),
              actionLabel = stringResource(R.string.food_filter_reset),
              onActionClick = onResetFilters,
              testTag = "events_reset_empty_button",
            )
          }
        } else {
          items(items = uiState.filteredEvents, key = { it.id }) { event ->
            NearYouEventCard(
              event = event,
              onClick = { onOpenEventDetail(event.id) },
              onToggleReminder = { onToggleReminder(event.id) },
              onToggleSaved = { onToggleSaved(event.id) },
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun MarchCalendarPanel(
  eventDays: Set<Int>,
  selectedDay: Int?,
  onSelectDay: (Int?) -> Unit,
) {
  val extended = VivaGoaTheme.extendedColors
  val daysOfWeek = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
  val totalDays = 31

  Surface(
    modifier =
      Modifier.fillMaxWidth()
        .padding(horizontal = 16.dp)
        .shadow(
          elevation = 4.dp,
          shape = MaterialTheme.shapes.medium,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        ),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column {
          Text(
            text = "March 2027 • Goa Festival Calendar",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = "Highlighted dates host festivals & community workshops",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        if (selectedDay != null) {
          TextButton(
            onClick = { onSelectDay(null) },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("calendar_all_dates_btn"),
          ) {
            Text(stringResource(R.string.events_calendar_all_dates))
          }
        }
      }

      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        daysOfWeek.forEach { day ->
          Text(
            text = day,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f),
          )
        }
      }

      val weeks = (1..totalDays).chunked(7)
      weeks.forEach { week ->
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          for (i in 0 until 7) {
            val dayNum = week.getOrNull(i)
            if (dayNum == null) {
              Spacer(modifier = Modifier.weight(1f).height(40.dp))
            } else {
              val hasEvent = dayNum in eventDays
              val isSelected = selectedDay == dayNum
              Surface(
                onClick = { onSelectDay(dayNum) },
                shape = RoundedCornerShape(10.dp),
                color =
                  when {
                    isSelected -> MaterialTheme.colorScheme.primary
                    hasEvent -> extended.marigoldContainer
                    else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                  },
                modifier = Modifier.weight(1f).height(42.dp).testTag("calendar_day_$dayNum"),
              ) {
                Column(
                  modifier = Modifier.fillMaxSize(),
                  horizontalAlignment = Alignment.CenterHorizontally,
                  verticalArrangement = Arrangement.Center,
                ) {
                  Text(
                    text = dayNum.toString(),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (hasEvent || isSelected) FontWeight.Bold else FontWeight.Normal,
                    color =
                      when {
                        isSelected -> MaterialTheme.colorScheme.onPrimary
                        hasEvent -> extended.onMarigoldContainer
                        else -> MaterialTheme.colorScheme.onSurface
                      },
                  )
                  if (hasEvent) {
                    Box(
                      modifier =
                        Modifier.size(5.dp)
                          .clip(CircleShape)
                          .background(
                            if (isSelected) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.primary
                          )
                    )
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun UpcomingEventCard(
  event: GoaEvent,
  onClick: () -> Unit,
  onToggleReminder: () -> Unit,
) {
  val extended = VivaGoaTheme.extendedColors
  Surface(
    modifier =
      Modifier.width(264.dp)
        .shadow(
          elevation = 5.dp,
          shape = MaterialTheme.shapes.medium,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        )
        .clip(MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
        .testTag("upcoming_event_${event.id}"),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder.copy(alpha = 0.7f)),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().height(144.dp)) {
        Image(
          painter = painterResource(event.posterDrawable),
          contentDescription = event.title,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        Box(
          modifier =
            Modifier.fillMaxSize()
              .background(
                Brush.verticalGradient(
                  colors =
                    listOf(
                      MaterialTheme.colorScheme.scrim.copy(alpha = 0.05f),
                      MaterialTheme.colorScheme.scrim.copy(alpha = 0.7f),
                    )
                )
              )
        )
        Surface(
          shape = CircleShape,
          color = extended.marigold,
          modifier = Modifier.align(Alignment.TopStart).padding(10.dp),
        ) {
          Text(
            text = event.dateLabel,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onTertiary,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }
        IconButton(
          onClick = onToggleReminder,
          modifier =
            Modifier.align(Alignment.TopEnd)
              .padding(6.dp)
              .minimumInteractiveComponentSize()
              .clip(CircleShape)
              .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
              .testTag("upcoming_remind_${event.id}"),
        ) {
          Icon(
            imageVector =
              if (event.isReminded) Icons.Filled.NotificationsActive
              else Icons.Outlined.NotificationsNone,
            contentDescription = stringResource(R.string.event_remind_me),
            tint =
              if (event.isReminded) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        Column(
          modifier = Modifier.align(Alignment.BottomStart).padding(12.dp),
        ) {
          Text(
            text = event.title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
          Text(
            text = "${event.village} • ${event.category.label}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    }
  }
}

@Composable
private fun WorkshopsBannerCard(
  onOpenWorkshops: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  Surface(
    onClick = onOpenWorkshops,
    modifier = modifier.fillMaxWidth().testTag("events_open_workshops_banner"),
    shape = MaterialTheme.shapes.medium,
    color = extended.tealContainer,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(14.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.secondary,
        modifier = Modifier.size(44.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.Outlined.ColorLens,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSecondary,
          )
        }
      }
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = stringResource(R.string.events_view_workshops_banner_title),
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = extended.onTealContainer,
        )
        Text(
          text = stringResource(R.string.events_view_workshops_banner_sub),
          style = MaterialTheme.typography.bodySmall,
          color = extended.onTealContainer.copy(alpha = 0.85f),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
      }
      Button(
        onClick = onOpenWorkshops,
        shape = RoundedCornerShape(20.dp),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
        colors =
          ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.onSecondary,
          ),
        modifier = Modifier.testTag("events_open_workshops_btn"),
      ) {
        Text(text = stringResource(R.string.events_view_workshops_cta))
        Spacer(modifier = Modifier.width(4.dp))
        Icon(
          imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
          contentDescription = null,
          modifier = Modifier.size(16.dp),
        )
      }
    }
  }
}

@Composable
private fun NearYouEventCard(
  event: GoaEvent,
  onClick: () -> Unit,
  onToggleReminder: () -> Unit,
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
        .testTag("event_card_${event.id}"),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder.copy(alpha = 0.6f)),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().height(166.dp)) {
        Image(
          painter = painterResource(event.posterDrawable),
          contentDescription = event.title,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        Row(
          modifier = Modifier.align(Alignment.TopStart).padding(10.dp),
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primary) {
            Text(
              text = event.category.label,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onPrimary,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
          Surface(shape = CircleShape, color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)) {
            Text(
              text = event.distanceLabel,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.SemiBold,
              color = MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
        }
        FavouriteButton(
          isFavourite = event.isSaved,
          onToggle = onToggleSaved,
          modifier = Modifier.align(Alignment.TopEnd).padding(8.dp),
          testTag = "event_save_${event.id}",
        )
      }

      Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
          text = event.title,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Outlined.Schedule,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = "${event.dateLabel} • ${event.timeLabel}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Outlined.LocationOn,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = "${event.venue}, ${event.village}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          RatingStars(rating = event.rating, reviewCount = event.reviewCount)

          FilledTonalButton(
            onClick = onToggleReminder,
            shape = RoundedCornerShape(20.dp),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
            modifier =
              Modifier.minimumInteractiveComponentSize().testTag("event_remind_btn_${event.id}"),
          ) {
            Icon(
              imageVector =
                if (event.isReminded) Icons.Filled.NotificationsActive
                else Icons.Outlined.NotificationsNone,
              contentDescription = null,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text =
                stringResource(
                  if (event.isReminded) R.string.event_reminded else R.string.event_remind_me
                ),
              style = MaterialTheme.typography.labelMedium,
            )
          }
        }
      }
    }
  }
}
