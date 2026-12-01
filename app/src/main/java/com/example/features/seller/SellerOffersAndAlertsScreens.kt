package com.example.features.seller

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.DoneAll
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.EmptyState
import com.example.core.widgets.SectionHeader
import com.example.models.SellerNotification
import com.example.models.SellerOffer
import com.example.ui.theme.VivaGoaTheme

@Composable
fun SellerOffersScreen(
  offers: List<SellerOffer>,
  onBack: () -> Unit,
  onCreateOffer: (title: String, code: String, discountPercent: Int, validUntil: String) -> Unit,
  onToggleOffer: (String) -> Unit,
  onDeleteOffer: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  var title by remember { mutableStateOf("") }
  var code by remember { mutableStateOf("") }
  var discountText by remember { mutableStateOf("15") }
  var validUntil by remember { mutableStateOf("30 Apr 2027") }

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Text(
              text = stringResource(R.string.seller_offers_create_title),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )

            OutlinedTextField(
              value = title,
              onValueChange = { title = it },
              label = { Text(stringResource(R.string.seller_offer_title)) },
              singleLine = true,
              shape = MaterialTheme.shapes.medium,
              modifier = Modifier.fillMaxWidth().testTag("offer_title_input"),
            )

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              OutlinedTextField(
                value = code,
                onValueChange = { code = it.uppercase() },
                label = { Text(stringResource(R.string.seller_offer_code)) },
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.weight(1f).testTag("offer_code_input"),
              )
              OutlinedTextField(
                value = discountText,
                onValueChange = { discountText = it.filter { ch -> ch.isDigit() } },
                label = { Text(stringResource(R.string.seller_offer_discount)) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.weight(0.75f).testTag("offer_discount_input"),
              )
            }

            OutlinedTextField(
              value = validUntil,
              onValueChange = { validUntil = it },
              label = { Text(stringResource(R.string.seller_offer_valid)) },
              singleLine = true,
              shape = MaterialTheme.shapes.medium,
              modifier = Modifier.fillMaxWidth().testTag("offer_valid_input"),
            )

            Button(
              onClick = {
                val pct = discountText.toIntOrNull() ?: 10
                onCreateOffer(title, code, pct, validUntil)
                title = ""
                code = ""
              },
              enabled = title.isNotBlank() && code.isNotBlank(),
              shape = RoundedCornerShape(24.dp),
              modifier = Modifier.fillMaxWidth().testTag("offer_publish_btn"),
            ) {
              Text(stringResource(R.string.seller_offer_create_btn))
            }
          }
        }
      }

      item {
        SectionHeader(
          title = stringResource(R.string.seller_offers_active_title),
          subtitle = "${offers.count { it.isActive }} live for Viva Goa community",
          modifier = Modifier.padding(horizontal = 0.dp),
        )
      }

      if (offers.isEmpty()) {
        item {
          EmptyState(
            icon = Icons.Outlined.LocalOffer,
            title = "No active offers yet",
            subtitle = "Create a local festival discount or combo code above.",
          )
        }
      } else {
        items(items = offers, key = { it.id }) { offer ->
          Surface(
            modifier = Modifier.fillMaxWidth().testTag("seller_offer_card_${offer.id}"),
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(0.75.dp, extended.subtleBorder),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Surface(shape = RoundedCornerShape(10.dp), color = extended.marigoldContainer) {
                Text(
                  text = "${offer.discountPercent}% OFF",
                  style = MaterialTheme.typography.labelLarge,
                  fontWeight = FontWeight.Bold,
                  color = extended.onMarigoldContainer,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                )
              }

              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = offer.title,
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = "Code: ${offer.code} • Valid till ${offer.validUntil}",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }

              Switch(
                checked = offer.isActive,
                onCheckedChange = { onToggleOffer(offer.id) },
                modifier = Modifier.testTag("offer_toggle_${offer.id}"),
              )

              IconButton(
                onClick = { onDeleteOffer(offer.id) },
                modifier =
                  Modifier.minimumInteractiveComponentSize().testTag("offer_delete_${offer.id}"),
              ) {
                Icon(
                  imageVector = Icons.Outlined.DeleteOutline,
                  contentDescription = "Delete offer",
                  tint = MaterialTheme.colorScheme.error,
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
fun SellerNotificationsScreen(
  notifications: List<SellerNotification>,
  onBack: () -> Unit,
  onMarkRead: (String) -> Unit,
  onMarkAllRead: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  val unreadCount = notifications.count { !it.isRead }

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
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
              if (unreadCount > 0) "$unreadCount unread seller alerts"
              else "All store alerts read",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          if (unreadCount > 0) {
            TextButton(
              onClick = onMarkAllRead,
              modifier =
                Modifier.minimumInteractiveComponentSize().testTag("seller_alerts_mark_all_btn"),
            ) {
              Icon(
                imageVector = Icons.Outlined.DoneAll,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(stringResource(R.string.notifications_mark_all_read))
            }
          }
        }
      }

      if (notifications.isEmpty()) {
        item {
          EmptyState(
            icon = Icons.Outlined.NotificationsActive,
            title = stringResource(R.string.seller_notifications_empty),
            subtitle = "Customer inquiries and stock reminders will show up here.",
          )
        }
      } else {
        items(items = notifications, key = { it.id }) { alert ->
          Surface(
            modifier =
              Modifier.fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .clickable { onMarkRead(alert.id) }
                .testTag("seller_alert_${alert.id}"),
            shape = MaterialTheme.shapes.medium,
            color =
              if (alert.isRead) MaterialTheme.colorScheme.surface
              else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f),
            border =
              BorderStroke(
                width = if (alert.isRead) 0.75.dp else 1.2.dp,
                color =
                  if (alert.isRead) extended.subtleBorder
                  else MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
              ),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
              verticalAlignment = Alignment.Top,
            ) {
              Box(
                modifier =
                  Modifier.size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Outlined.NotificationsActive,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(20.dp),
                )
              }
              Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Text(
                    text = alert.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = if (alert.isRead) FontWeight.SemiBold else FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f),
                  )
                  Text(
                    text = alert.timeAgo,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                Text(
                  text = alert.message,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      }
    }
  }
}
