package com.example.core.widgets

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.StarHalf
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.VivaGoaTheme
import java.util.Locale

@Composable
fun RatingStars(
  rating: Double,
  modifier: Modifier = Modifier,
  maxStars: Int = 5,
  starSize: Dp = 16.dp,
  reviewCount: Int? = null,
  showNumericRating: Boolean = true,
  onRatingSelected: ((Int) -> Unit)? = null,
  testTagPrefix: String = "rating_star",
) {
  val extended = VivaGoaTheme.extendedColors
  Row(
    modifier = modifier,
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(if (onRatingSelected != null) 4.dp else 2.dp),
  ) {
    for (index in 1..maxStars) {
      val icon =
        when {
          rating >= index -> Icons.Filled.Star
          rating >= index - 0.5 -> Icons.AutoMirrored.Filled.StarHalf
          else -> Icons.Outlined.StarOutline
        }
      val tint =
        if (rating >= index - 0.5) extended.marigold else MaterialTheme.colorScheme.outlineVariant

      val starModifier =
        if (onRatingSelected != null) {
          Modifier.minimumInteractiveComponentSize()
            .clip(CircleShape)
            .clickable { onRatingSelected(index) }
            .padding(4.dp)
            .testTag("${testTagPrefix}_$index")
        } else {
          Modifier.size(starSize)
        }

      Icon(
        imageVector = icon,
        contentDescription = if (onRatingSelected != null) "Rate $index stars" else null,
        tint = tint,
        modifier = if (onRatingSelected != null) starModifier.size(starSize) else starModifier,
      )
    }

    if (showNumericRating && onRatingSelected == null) {
      Spacer(modifier = Modifier.width(4.dp))
      Text(
        text = String.format(Locale.US, "%.1f", rating),
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurface,
      )
    }

    if (reviewCount != null && onRatingSelected == null) {
      Spacer(modifier = Modifier.width(2.dp))
      Text(
        text = stringResource(R.string.reviews_count_format, reviewCount),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
