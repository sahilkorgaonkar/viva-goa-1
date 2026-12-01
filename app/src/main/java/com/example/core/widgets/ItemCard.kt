package com.example.core.widgets

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.theme.VivaGoaTheme

enum class ItemBadgeTone {
  PRIMARY,
  TEAL,
  MARIGOLD,
}

@Composable
fun ItemCard(
  title: String,
  subtitle: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  imageUrl: String? = null,
  fallbackIcon: ImageVector = Icons.Outlined.Storefront,
  location: String? = null,
  badgeText: String? = null,
  badgeTone: ItemBadgeTone = ItemBadgeTone.TEAL,
  priceText: String? = null,
  rating: Double? = null,
  reviewCount: Int? = null,
  isFavourite: Boolean? = null,
  onToggleFavourite: (() -> Unit)? = null,
  testTag: String = "item_card",
) {
  val extended = VivaGoaTheme.extendedColors
  val cardShape = MaterialTheme.shapes.medium

  val (badgeBg, badgeFg) =
    when (badgeTone) {
      ItemBadgeTone.PRIMARY ->
        MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
      ItemBadgeTone.TEAL -> extended.tealContainer to extended.onTealContainer
      ItemBadgeTone.MARIGOLD -> extended.marigoldContainer to extended.onMarigoldContainer
    }

  Surface(
    modifier =
      modifier
        .fillMaxWidth()
        .shadow(
          elevation = 5.dp,
          shape = cardShape,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        )
        .clip(cardShape)
        .clickable(onClick = onClick)
        .testTag(testTag),
    shape = cardShape,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder.copy(alpha = 0.6f)),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().height(164.dp)) {
        VivaGoaImage(
          imageUrl = imageUrl,
          contentDescription = title,
          fallbackIcon = fallbackIcon,
          modifier = Modifier.fillMaxWidth().height(164.dp),
        )

        if (!badgeText.isNullOrBlank()) {
          Surface(
            modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
            shape = RoundedCornerShape(20.dp),
            color = badgeBg.copy(alpha = 0.95f),
          ) {
            Text(
              text = badgeText,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.SemiBold,
              color = badgeFg,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            )
          }
        }

        if (isFavourite != null && onToggleFavourite != null) {
          FavouriteButton(
            isFavourite = isFavourite,
            onToggle = onToggleFavourite,
            modifier = Modifier.align(Alignment.TopEnd).padding(6.dp),
            testTag = "${testTag}_favourite",
          )
        }
      }

      Column(
        modifier = Modifier.fillMaxWidth().padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.Top,
        ) {
          Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
          )
          if (!priceText.isNullOrBlank()) {
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = priceText,
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
            )
          }
        }

        Text(
          text = subtitle,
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
          if (!location.isNullOrBlank()) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.weight(1f, fill = false),
            ) {
              Icon(
                imageVector = Icons.Outlined.LocationOn,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(15.dp),
              )
              Spacer(modifier = Modifier.width(3.dp))
              Text(
                text = location,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          } else {
            Spacer(modifier = Modifier.width(1.dp))
          }

          if (rating != null) {
            RatingStars(rating = rating, reviewCount = reviewCount, starSize = 15.dp)
          }
        }
      }
    }
  }
}
