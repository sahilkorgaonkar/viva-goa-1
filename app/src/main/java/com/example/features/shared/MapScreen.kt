package com.example.features.shared

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Museum
import androidx.compose.material.icons.outlined.MyLocation
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.CategoryChips
import com.example.core.widgets.RatingStars
import com.example.models.GoanMapPin
import com.example.models.MapPinCategory
import com.example.ui.theme.VivaGoaTheme
import kotlin.math.roundToInt

@Composable
fun MapScreen(
  uiState: SharedUiState,
  onBack: () -> Unit,
  onSelectCategory: (MapPinCategory) -> Unit,
  onToggleNearMe: () -> Unit,
  onSelectPin: (String) -> Unit,
  onOpenPinTarget: (GoanMapPin) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  val seaColor = extended.tealContainer
  val landColor = MaterialTheme.colorScheme.background
  val riverColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)
  val borderStrokeColor = extended.subtleBorder
  val roadColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.22f)
  val panajiPulseColor = MaterialTheme.colorScheme.primary

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier = Modifier.widthIn(max = 720.dp).fillMaxSize().padding(vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = stringResource(R.string.map_legend_title),
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.SemiBold,
          color = MaterialTheme.colorScheme.onBackground,
          modifier = Modifier.weight(1f),
        )

        FilledTonalButton(
          onClick = onToggleNearMe,
          shape = RoundedCornerShape(24.dp),
          contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
          modifier = Modifier.minimumInteractiveComponentSize().testTag("map_near_me_btn"),
        ) {
          Icon(
            imageVector = Icons.Outlined.MyLocation,
            contentDescription = null,
            tint =
              if (uiState.nearMeOnly) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text =
              stringResource(
                if (uiState.nearMeOnly) R.string.map_near_me_active else R.string.map_near_me
              ),
            style = MaterialTheme.typography.labelLarge,
          )
        }
      }

      CategoryChips(
        categories = MapPinCategory.entries.map { it.label },
        selectedCategory = uiState.selectedMapCategory.label,
        onCategorySelected = { label ->
          val category =
            MapPinCategory.entries.firstOrNull { it.label == label } ?: MapPinCategory.ALL
          onSelectCategory(category)
        },
        testTagPrefix = "map_cat",
      )

      // Interactive Goa Stylized Map Canvas
      Surface(
        modifier =
          Modifier.fillMaxWidth()
            .weight(1f)
            .padding(horizontal = 16.dp)
            .shadow(
              elevation = 4.dp,
              shape = MaterialTheme.shapes.medium,
              ambientColor = extended.softShadow,
              spotColor = extended.softShadow,
            ),
        shape = MaterialTheme.shapes.medium,
        color = seaColor,
        border = BorderStroke(1.dp, borderStrokeColor),
      ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
          val widthPx = constraints.maxWidth.toFloat()
          val heightPx = constraints.maxHeight.toFloat()

          Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Goa landmass polygon along the Arabian Sea coast
            val landPath =
              Path().apply {
                moveTo(w * 0.22f, 0f)
                lineTo(w, 0f)
                lineTo(w, h)
                lineTo(w * 0.44f, h)
                cubicTo(w * 0.36f, h * 0.78f, w * 0.34f, h * 0.62f, w * 0.28f, h * 0.48f)
                cubicTo(w * 0.25f, h * 0.34f, w * 0.18f, h * 0.18f, w * 0.22f, 0f)
                close()
              }
            drawPath(path = landPath, color = landColor)

            // Mandovi River
            val mandovi =
              Path().apply {
                moveTo(w * 0.26f, h * 0.38f)
                quadraticTo(w * 0.55f, h * 0.33f, w * 0.88f, h * 0.36f)
              }
            drawPath(path = mandovi, color = riverColor, style = Stroke(width = 10f, cap = StrokeCap.Round))

            // Zuari River
            val zuari =
              Path().apply {
                moveTo(w * 0.31f, h * 0.53f)
                quadraticTo(w * 0.58f, h * 0.56f, w * 0.90f, h * 0.63f)
              }
            drawPath(path = zuari, color = riverColor, style = Stroke(width = 9f, cap = StrokeCap.Round))

            // North-South coastal highway NH66 line
            drawLine(
              color = roadColor,
              start = Offset(w * 0.38f, h * 0.08f),
              end = Offset(w * 0.56f, h * 0.92f),
              strokeWidth = 5f,
              cap = StrokeCap.Round,
            )

            // User location dot near Panaji
            val panajiCenter = Offset(w * 0.35f, h * 0.41f)
            drawCircle(
              color = panajiPulseColor.copy(alpha = 0.14f),
              radius = if (uiState.nearMeOnly) 52f else 32f,
              center = panajiCenter,
            )
            drawCircle(
              color = panajiPulseColor,
              radius = 9f,
              center = panajiCenter,
            )
          }

          // Subtle coastal town labels
          MapTownLabel(text = "Siolim", x = widthPx * 0.18f, y = heightPx * 0.11f)
          MapTownLabel(text = "Panaji", x = widthPx * 0.22f, y = heightPx * 0.47f)
          MapTownLabel(text = "Ponda", x = widthPx * 0.68f, y = heightPx * 0.50f)
          MapTownLabel(text = "Margao", x = widthPx * 0.58f, y = heightPx * 0.78f)
          MapTownLabel(text = "Arabian\nSea", x = widthPx * 0.04f, y = heightPx * 0.62f)

          // Interactive pins
          uiState.filteredMapPins.forEach { pin ->
            val isSelected = uiState.selectedMapPin?.id == pin.id
            val pinColor =
              when (pin.category) {
                MapPinCategory.FOOD -> MaterialTheme.colorScheme.primary
                MapPinCategory.EVENTS -> extended.marigold
                MapPinCategory.HANDICRAFTS -> MaterialTheme.colorScheme.secondary
                MapPinCategory.CULTURE -> MaterialTheme.colorScheme.error
                MapPinCategory.ALL -> MaterialTheme.colorScheme.primary
              }
            val pinIcon =
              when (pin.category) {
                MapPinCategory.FOOD -> Icons.Outlined.Restaurant
                MapPinCategory.EVENTS -> Icons.Outlined.Celebration
                MapPinCategory.HANDICRAFTS -> Icons.Outlined.Palette
                MapPinCategory.CULTURE -> Icons.Outlined.Museum
                MapPinCategory.ALL -> Icons.Outlined.LocationOn
              }

            val pxX = (widthPx * pin.xFraction).roundToInt() - 22
            val pxY = (heightPx * pin.yFraction).roundToInt() - 22

            Surface(
              onClick = { onSelectPin(pin.id) },
              shape = CircleShape,
              color = if (isSelected) pinColor else MaterialTheme.colorScheme.surface,
              border = BorderStroke(2.dp, pinColor),
              shadowElevation = if (isSelected) 8.dp else 3.dp,
              modifier =
                Modifier.offset { IntOffset(pxX, pxY) }
                  .size(if (isSelected) 46.dp else 38.dp)
                  .testTag("map_pin_${pin.id}"),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = pinIcon,
                  contentDescription = pin.title,
                  tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else pinColor,
                  modifier = Modifier.size(if (isSelected) 22.dp else 18.dp),
                )
              }
            }
          }
        }
      }

      // Selected Pin Preview Card
      val selectedPin = uiState.selectedMapPin
      if (selectedPin != null) {
        Surface(
          modifier =
            Modifier.fillMaxWidth()
              .padding(horizontal = 16.dp)
              .shadow(
                elevation = 5.dp,
                shape = MaterialTheme.shapes.medium,
                ambientColor = extended.softShadow,
                spotColor = extended.softShadow,
              )
              .clip(MaterialTheme.shapes.medium)
              .clickable { onOpenPinTarget(selectedPin) }
              .testTag("map_selected_pin_card"),
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Image(
              painter = painterResource(selectedPin.imageRes),
              contentDescription = selectedPin.title,
              contentScale = ContentScale.Crop,
              modifier = Modifier.size(72.dp).clip(RoundedCornerShape(12.dp)),
            )

            Column(
              modifier = Modifier.weight(1f),
              verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Surface(shape = CircleShape, color = extended.tealContainer) {
                  Text(
                    text = selectedPin.category.label,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = extended.onTealContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                  )
                }
                Text(
                  text = selectedPin.distanceLabel,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }

              Text(
                text = selectedPin.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )

              Text(
                text = "${selectedPin.subtitle} • ${selectedPin.village}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )

              RatingStars(rating = selectedPin.rating, starSize = 14.dp)
            }

            Button(
              onClick = { onOpenPinTarget(selectedPin) },
              shape = RoundedCornerShape(20.dp),
              contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = MaterialTheme.colorScheme.primary,
                  contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
              modifier = Modifier.testTag("map_view_details_btn"),
            ) {
              Text(
                text = stringResource(R.string.map_view_details),
                style = MaterialTheme.typography.labelMedium,
              )
              Spacer(modifier = Modifier.width(4.dp))
              Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(14.dp),
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(4.dp))
    }
  }
}

@Composable
private fun MapTownLabel(text: String, x: Float, y: Float) {
  Text(
    text = text,
    style = MaterialTheme.typography.labelSmall,
    fontWeight = FontWeight.Medium,
    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f),
    modifier = Modifier.offset { IntOffset(x.roundToInt(), y.roundToInt()) },
  )
}
