package com.example.core.widgets

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R

@Composable
fun FavouriteButton(
  isFavourite: Boolean,
  onToggle: () -> Unit,
  modifier: Modifier = Modifier,
  showBackdrop: Boolean = true,
  testTag: String = "favourite_button",
) {
  val scale by
    animateFloatAsState(
      targetValue = if (isFavourite) 1.15f else 1f,
      animationSpec =
        spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
      label = "favourite_scale",
    )

  val containerModifier =
    if (showBackdrop) {
      modifier
        .minimumInteractiveComponentSize()
        .clip(CircleShape)
        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
    } else {
      modifier.minimumInteractiveComponentSize()
    }

  IconButton(
    onClick = onToggle,
    modifier = containerModifier.testTag(testTag),
  ) {
    Icon(
      imageVector = if (isFavourite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
      contentDescription =
        stringResource(
          if (isFavourite) R.string.cd_favourite_remove else R.string.cd_favourite_add
        ),
      tint =
        if (isFavourite) MaterialTheme.colorScheme.error
        else MaterialTheme.colorScheme.onSurfaceVariant,
      modifier = Modifier.size(22.dp).scale(scale),
    )
  }
}
