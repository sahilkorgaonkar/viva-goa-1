package com.example.core.widgets

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.example.ui.theme.VivaGoaTheme

@Composable
fun rememberShimmerBrush(): Brush {
  val extended = VivaGoaTheme.extendedColors
  val transition = rememberInfiniteTransition(label = "shimmer")
  val translateAnim by
    transition.animateFloat(
      initialValue = 0f,
      targetValue = 900f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(durationMillis = 1100, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "shimmer_translate",
    )

  return Brush.linearGradient(
    colors = listOf(extended.shimmerBase, extended.shimmerHighlight, extended.shimmerBase),
    start = Offset(translateAnim - 300f, translateAnim - 300f),
    end = Offset(translateAnim, translateAnim),
  )
}

@Composable
fun ShimmerBox(
  modifier: Modifier = Modifier,
  shape: Shape = RoundedCornerShape(12.dp),
) {
  val brush = rememberShimmerBrush()
  Box(modifier = modifier.clip(shape).background(brush))
}

@Composable
fun ItemCardSkeleton(modifier: Modifier = Modifier) {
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
        ),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
  ) {
    Column {
      ShimmerBox(
        modifier = Modifier.fillMaxWidth().height(160.dp),
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
      )
      Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        ShimmerBox(modifier = Modifier.fillMaxWidth(0.7f).height(18.dp))
        ShimmerBox(modifier = Modifier.fillMaxWidth(0.5f).height(14.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
          ShimmerBox(modifier = Modifier.width(96.dp).height(14.dp))
          ShimmerBox(modifier = Modifier.width(64.dp).height(18.dp))
        }
      }
    }
  }
}

@Composable
fun ReviewTileSkeleton(modifier: Modifier = Modifier) {
  Surface(
    modifier = modifier.fillMaxWidth(),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
  ) {
    Row(
      modifier = Modifier.padding(16.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      ShimmerBox(
        modifier = Modifier.width(42.dp).height(42.dp),
        shape = RoundedCornerShape(21.dp),
      )
      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        ShimmerBox(modifier = Modifier.fillMaxWidth(0.45f).height(14.dp))
        ShimmerBox(modifier = Modifier.width(88.dp).height(12.dp))
        Spacer(modifier = Modifier.height(2.dp))
        ShimmerBox(modifier = Modifier.fillMaxWidth().height(12.dp))
        ShimmerBox(modifier = Modifier.fillMaxWidth(0.8f).height(12.dp))
      }
    }
  }
}
