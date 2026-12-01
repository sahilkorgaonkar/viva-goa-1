package com.example.core.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import com.example.ui.theme.VivaGoaTheme

@Composable
fun VivaGoaImage(
  imageUrl: String?,
  contentDescription: String?,
  modifier: Modifier = Modifier,
  contentScale: ContentScale = ContentScale.Crop,
  fallbackIcon: ImageVector = Icons.Outlined.PhotoCamera,
) {
  if (imageUrl.isNullOrBlank()) {
    WarmImagePlaceholder(
      contentDescription = contentDescription,
      fallbackIcon = fallbackIcon,
      modifier = modifier,
    )
    return
  }

  SubcomposeAsyncImage(
    model = imageUrl,
    contentDescription = contentDescription,
    contentScale = contentScale,
    modifier = modifier,
    loading = { ShimmerBox(modifier = Modifier.fillMaxSize()) },
    error = {
      WarmImagePlaceholder(
        contentDescription = contentDescription,
        fallbackIcon = fallbackIcon,
        modifier = Modifier.fillMaxSize(),
      )
    },
  )
}

@Composable
private fun WarmImagePlaceholder(
  contentDescription: String?,
  fallbackIcon: ImageVector,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  Box(
    modifier =
      modifier.background(
        brush =
          Brush.linearGradient(
            colors =
              listOf(
                MaterialTheme.colorScheme.primaryContainer,
                extended.marigoldContainer,
                extended.tealContainer,
              )
          )
      ),
    contentAlignment = Alignment.Center,
  ) {
    Icon(
      imageVector = fallbackIcon,
      contentDescription = contentDescription,
      tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.65f),
      modifier = Modifier.size(34.dp),
    )
  }
}
