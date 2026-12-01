package com.example.features.seller

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.models.SellerAnalyticsPoint
import com.example.ui.theme.VivaGoaTheme

@Composable
fun SellerAnalyticsScreen(
  analytics: List<SellerAnalyticsPoint>,
  modifier: Modifier = Modifier,
  onBack: () -> Unit,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  val totalViews = analytics.sumOf { it.views }
  val totalInquiries = analytics.sumOf { it.inquiries }
  val barColor = MaterialTheme.colorScheme.primary
  val barAccentColor = extended.marigold
  val lineColor = MaterialTheme.colorScheme.secondary
  val gridLineColor = extended.subtleBorder

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Surface(
            modifier = Modifier.weight(1f),
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.primaryContainer,
          ) {
            Column(modifier = Modifier.padding(14.dp)) {
              Text(
                text = totalViews.toString(),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
              )
              Text(
                text = "7-Day Views",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f),
              )
            }
          }
          Surface(
            modifier = Modifier.weight(1f),
            shape = MaterialTheme.shapes.medium,
            color = extended.tealContainer,
          ) {
            Column(modifier = Modifier.padding(14.dp)) {
              Text(
                text = totalInquiries.toString(),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = extended.onTealContainer,
              )
              Text(
                text = "7-Day Inquiries",
                style = MaterialTheme.typography.labelMedium,
                color = extended.onTealContainer.copy(alpha = 0.85f),
              )
            }
          }
        }
      }

      // Bar Chart: Weekly Store Views
      item {
        Surface(
          modifier = Modifier.fillMaxWidth().testTag("analytics_views_bar_chart"),
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Text(
              text = stringResource(R.string.seller_analytics_views_chart),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )

            val maxViews = (analytics.maxOfOrNull { it.views } ?: 1).coerceAtLeast(1)

            Canvas(modifier = Modifier.fillMaxWidth().height(170.dp)) {
              val count = analytics.size.coerceAtLeast(1)
              val slotWidth = size.width / count
              val barWidth = slotWidth * 0.48f
              val topPad = 14f
              val chartHeight = size.height - topPad

              // Horizontal reference lines
              for (step in 1..3) {
                val y = topPad + chartHeight * (step / 4f)
                drawLine(
                  color = gridLineColor,
                  start = Offset(0f, y),
                  end = Offset(size.width, y),
                  strokeWidth = 1.5f,
                )
              }

              analytics.forEachIndexed { index, point ->
                val ratio = point.views.toFloat() / maxViews.toFloat()
                val h = (chartHeight * ratio).coerceAtLeast(10f)
                val x = index * slotWidth + (slotWidth - barWidth) / 2f
                val y = size.height - h
                drawRoundRect(
                  color = if (point.views == maxViews) barAccentColor else barColor,
                  topLeft = Offset(x, y),
                  size = Size(barWidth, h),
                  cornerRadius = CornerRadius(12f, 12f),
                )
              }
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              analytics.forEach { point ->
                Column(
                  modifier = Modifier.weight(1f),
                  horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                  Text(
                    text = point.views.toString(),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                  )
                  Text(
                    text = point.dayLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                  )
                }
              }
            }
          }
        }
      }

      // Line Chart: Customer Inquiries Trend
      item {
        Surface(
          modifier = Modifier.fillMaxWidth().testTag("analytics_inquiries_line_chart"),
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Text(
              text = stringResource(R.string.seller_analytics_inquiries_chart),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )

            val maxInq = (analytics.maxOfOrNull { it.inquiries } ?: 1).coerceAtLeast(1)

            Canvas(modifier = Modifier.fillMaxWidth().height(160.dp)) {
              val count = analytics.size.coerceAtLeast(1)
              val stepX = if (count > 1) size.width / (count - 1) else size.width
              val topPad = 16f
              val bottomPad = 16f
              val chartHeight = size.height - topPad - bottomPad

              for (step in 1..3) {
                val y = topPad + chartHeight * (step / 4f)
                drawLine(
                  color = gridLineColor,
                  start = Offset(0f, y),
                  end = Offset(size.width, y),
                  strokeWidth = 1.5f,
                )
              }

              val points =
                analytics.mapIndexed { index, pt ->
                  val x = if (count > 1) index * stepX else size.width / 2f
                  val y =
                    topPad + chartHeight * (1f - (pt.inquiries.toFloat() / maxInq.toFloat()))
                  Offset(x, y)
                }

              if (points.size >= 2) {
                val linePath =
                  Path().apply {
                    moveTo(points.first().x, points.first().y)
                    for (i in 1 until points.size) {
                      lineTo(points[i].x, points[i].y)
                    }
                  }
                drawPath(
                  path = linePath,
                  color = lineColor,
                  style = Stroke(width = 7f, cap = StrokeCap.Round),
                )
              }

              points.forEach { center ->
                drawCircle(color = lineColor, radius = 10f, center = center)
                drawCircle(
                  color = barAccentColor,
                  radius = 5f,
                  center = center,
                )
              }
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              analytics.forEach { point ->
                Column(
                  modifier = Modifier.weight(1f),
                  horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                  Text(
                    text = point.inquiries.toString(),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.secondary,
                  )
                  Text(
                    text = point.dayLabel,
                    style = MaterialTheme.typography.labelSmall,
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
}
