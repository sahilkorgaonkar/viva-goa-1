package com.example.features.shared

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.DoneAll
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.EmptyState
import com.example.models.AppNotification
import com.example.models.NotificationType
import com.example.ui.theme.VivaGoaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
  uiState: SharedUiState,
  onRefresh: () -> Unit,
  onNotificationClick: (AppNotification) -> Unit,
  onMarkAllRead: () -> Unit,
  modifier: Modifier = Modifier,
) {
  PullToRefreshBox(
    isRefreshing = uiState.isRefreshing,
    onRefresh = onRefresh,
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
  ) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
      LazyColumn(
        modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        item {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text =
                if (uiState.unreadNotificationCount > 0) {
                  stringResource(R.string.notifications_title_sub, uiState.unreadNotificationCount)
                } else {
                  stringResource(R.string.notifications_all_caught_up)
                },
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.SemiBold,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            if (uiState.unreadNotificationCount > 0) {
              TextButton(
                onClick = onMarkAllRead,
                modifier =
                  Modifier.minimumInteractiveComponentSize().testTag("notifications_mark_all_btn"),
              ) {
                Icon(
                  imageVector = Icons.Outlined.DoneAll,
                  contentDescription = null,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = stringResource(R.string.notifications_mark_all_read))
              }
            }
          }
        }

        if (uiState.notifications.isEmpty()) {
          item {
            EmptyState(
              icon = Icons.Outlined.NotificationsNone,
              title = stringResource(R.string.notifications_empty_title),
              subtitle = stringResource(R.string.notifications_empty_sub),
            )
          }
        } else {
          items(items = uiState.notifications, key = { it.id }) { notification ->
            NotificationCard(
              notification = notification,
              onClick = { onNotificationClick(notification) },
            )
          }
        }
      }
    }
  }
}

@Composable
private fun NotificationCard(
  notification: AppNotification,
  onClick: () -> Unit,
) {
  val extended = VivaGoaTheme.extendedColors
  val icon =
    when (notification.type) {
      NotificationType.EVENT_REMINDER -> Icons.Outlined.EventAvailable
      NotificationType.LIKE -> Icons.Outlined.FavoriteBorder
      NotificationType.COMMENT -> Icons.Outlined.ChatBubbleOutline
      NotificationType.SELLER_UPDATE -> Icons.Outlined.Storefront
    }
  val containerTint =
    when (notification.type) {
      NotificationType.EVENT_REMINDER -> extended.marigoldContainer
      NotificationType.LIKE -> MaterialTheme.colorScheme.errorContainer
      NotificationType.COMMENT -> extended.tealContainer
      NotificationType.SELLER_UPDATE -> MaterialTheme.colorScheme.primaryContainer
    }
  val iconTint =
    when (notification.type) {
      NotificationType.EVENT_REMINDER -> extended.onMarigoldContainer
      NotificationType.LIKE -> MaterialTheme.colorScheme.error
      NotificationType.COMMENT -> MaterialTheme.colorScheme.secondary
      NotificationType.SELLER_UPDATE -> MaterialTheme.colorScheme.primary
    }

  Surface(
    modifier =
      Modifier.fillMaxWidth()
        .clip(MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
        .testTag("notification_item_${notification.id}"),
    shape = MaterialTheme.shapes.medium,
    color =
      if (notification.isRead) MaterialTheme.colorScheme.surface
      else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f),
    border =
      BorderStroke(
        width = if (notification.isRead) 0.75.dp else 1.2.dp,
        color =
          if (notification.isRead) extended.subtleBorder
          else MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
      ),
  ) {
    Row(
      modifier = Modifier.padding(14.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      verticalAlignment = Alignment.Top,
    ) {
      Box(
        modifier = Modifier.size(44.dp).clip(CircleShape).background(containerTint),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = notification.type.label,
          tint = iconTint,
          modifier = Modifier.size(22.dp),
        )
      }

      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = notification.type.label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = iconTint,
          )
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Text(
              text = notification.timeAgo,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (!notification.isRead) {
              Box(
                modifier =
                  Modifier.size(8.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
              )
            }
          }
        }

        Text(
          text = notification.title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = if (notification.isRead) FontWeight.SemiBold else FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
        )

        Text(
          text = notification.message,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}
