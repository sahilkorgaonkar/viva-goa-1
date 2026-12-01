package com.example.features.seller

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.SectionHeader
import com.example.core.widgets.VivaGoaImage
import com.example.models.SellerProfile
import com.example.ui.theme.VivaGoaTheme

@Composable
fun SellerDashboardScreen(
  profile: SellerProfile,
  uiState: SellerUiState,
  onBack: () -> Unit,
  onOpenProducts: () -> Unit,
  onOpenOffers: () -> Unit,
  onOpenChat: () -> Unit,
  onOpenAnalytics: () -> Unit,
  onOpenNotifications: () -> Unit,
  onEditStore: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Store Identity Banner
      item {
        Surface(
          modifier =
            Modifier.fillMaxWidth()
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
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            if (!profile.logoUri.isNullOrBlank()) {
              VivaGoaImage(
                imageUrl = profile.logoUri,
                contentDescription = profile.businessName,
                modifier = Modifier.size(56.dp).clip(CircleShape),
              )
            } else {
              Image(
                painter = painterResource(profile.logoPresetDrawable),
                contentDescription = profile.businessName,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(56.dp).clip(CircleShape),
              )
            }

            Column(
              modifier = Modifier.weight(1f),
              verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
              Surface(shape = CircleShape, color = extended.tealContainer) {
                Text(
                  text = profile.category.label,
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.SemiBold,
                  color = extended.onTealContainer,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                )
              }
              Text(
                text = profile.businessName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              Text(
                text = "${profile.address} • ${profile.hours}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }
      }

      // 3 Stat Cards: Views, Inquiries, Products
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          SellerStatCard(
            value = uiState.totalViews.toString(),
            label = stringResource(R.string.seller_stat_views),
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.weight(1f).testTag("seller_stat_views"),
          )
          SellerStatCard(
            value = uiState.totalInquiriesCount.toString(),
            label = stringResource(R.string.seller_stat_inquiries),
            containerColor = extended.tealContainer,
            contentColor = extended.onTealContainer,
            modifier = Modifier.weight(1f).testTag("seller_stat_inquiries"),
          )
          SellerStatCard(
            value = uiState.products.size.toString(),
            label = stringResource(R.string.seller_stat_products),
            containerColor = extended.marigoldContainer,
            contentColor = extended.onMarigoldContainer,
            modifier = Modifier.weight(1f).testTag("seller_stat_products"),
          )
        }
      }

      item {
        SectionHeader(
          title = stringResource(R.string.seller_quick_actions),
          modifier = Modifier.padding(horizontal = 0.dp),
        )
      }

      // Quick Actions Grid-like Pairs
      item {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            SellerQuickActionCard(
              icon = Icons.Outlined.Inventory2,
              title = stringResource(R.string.seller_action_products),
              subtitle = "${uiState.products.size} listed",
              onClick = onOpenProducts,
              modifier = Modifier.weight(1f),
              testTag = "seller_action_products",
            )
            SellerQuickActionCard(
              icon = Icons.Outlined.LocalOffer,
              title = stringResource(R.string.seller_action_offers),
              subtitle = "${uiState.offers.count { it.isActive }} active",
              onClick = onOpenOffers,
              modifier = Modifier.weight(1f),
              testTag = "seller_action_offers",
            )
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            SellerQuickActionCard(
              icon = Icons.Outlined.ChatBubbleOutline,
              title = stringResource(R.string.seller_action_chat),
              subtitle =
                if (uiState.unreadInquiryCount > 0) "${uiState.unreadInquiryCount} unread"
                else "${uiState.inquiries.size} threads",
              badgeCount = uiState.unreadInquiryCount,
              onClick = onOpenChat,
              modifier = Modifier.weight(1f),
              testTag = "seller_action_chat",
            )
            SellerQuickActionCard(
              icon = Icons.Outlined.BarChart,
              title = stringResource(R.string.seller_action_analytics),
              subtitle = "7-day charts",
              onClick = onOpenAnalytics,
              modifier = Modifier.weight(1f),
              testTag = "seller_action_analytics",
            )
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            SellerQuickActionCard(
              icon = Icons.Outlined.NotificationsActive,
              title = stringResource(R.string.seller_action_notifications),
              subtitle =
                if (uiState.unreadNotificationCount > 0) "${uiState.unreadNotificationCount} new"
                else "All read",
              badgeCount = uiState.unreadNotificationCount,
              onClick = onOpenNotifications,
              modifier = Modifier.weight(1f),
              testTag = "seller_action_notifications",
            )
            SellerQuickActionCard(
              icon = Icons.Outlined.Edit,
              title = stringResource(R.string.seller_action_edit_store),
              subtitle = "Hours & details",
              onClick = onEditStore,
              modifier = Modifier.weight(1f),
              testTag = "seller_action_edit_store",
            )
          }
        }
      }

      // Disabled Payments, Payouts & Shipping (Coming soon) tile
      item {
        Surface(
          modifier =
            Modifier.fillMaxWidth()
              .alpha(0.6f)
              .testTag("seller_payments_disabled_tile"),
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surfaceVariant,
          border = BorderStroke(1.dp, extended.subtleBorder),
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Surface(
              shape = CircleShape,
              color = MaterialTheme.colorScheme.surface,
              modifier = Modifier.size(40.dp),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Outlined.Lock,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.size(20.dp),
                )
              }
            }
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = stringResource(R.string.seller_payments_coming_soon),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Text(
                text = stringResource(R.string.seller_payments_coming_soon_sub),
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

@Composable
private fun SellerStatCard(
  value: String,
  label: String,
  containerColor: Color,
  contentColor: Color,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = MaterialTheme.shapes.medium,
    color = containerColor,
  ) {
    Column(
      modifier = Modifier.padding(vertical = 14.dp, horizontal = 10.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
      Text(
        text = value,
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
        color = contentColor,
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        color = contentColor.copy(alpha = 0.85f),
      )
    }
  }
}

@Composable
private fun SellerQuickActionCard(
  icon: ImageVector,
  title: String,
  subtitle: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  badgeCount: Int = 0,
  testTag: String,
) {
  val extended = VivaGoaTheme.extendedColors
  Surface(
    modifier =
      modifier
        .shadow(
          elevation = 3.dp,
          shape = MaterialTheme.shapes.medium,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        )
        .clip(MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
        .testTag(testTag),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder),
  ) {
    Column(
      modifier = Modifier.padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Box(
          modifier =
            Modifier.size(38.dp)
              .clip(CircleShape)
              .background(MaterialTheme.colorScheme.primaryContainer),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = icon,
            contentDescription = title,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp),
          )
        }
        if (badgeCount > 0) {
          Surface(shape = CircleShape, color = MaterialTheme.colorScheme.error) {
            Text(
              text = badgeCount.toString(),
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onError,
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
            )
          }
        } else {
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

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
      Spacer(modifier = Modifier.size(0.dp))
    }
  }
}
