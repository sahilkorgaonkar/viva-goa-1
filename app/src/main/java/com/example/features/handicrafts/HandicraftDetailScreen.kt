package com.example.features.handicrafts

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.RateReview
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.FavouriteButton
import com.example.core.widgets.RatingStars
import com.example.core.widgets.ReviewTile
import com.example.core.widgets.SectionHeader
import com.example.models.CraftAvailability
import com.example.models.HandicraftItem
import com.example.ui.theme.VivaGoaTheme
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HandicraftDetailScreen(
  item: HandicraftItem,
  onBack: () -> Unit,
  onToggleSaved: () -> Unit,
  onOpenMap: () -> Unit,
  onSubmitReview: (rating: Double, comment: String) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  val pagerState = rememberPagerState(pageCount = { item.drawableList.size.coerceAtLeast(1) })
  var showArtisanDialog by remember { mutableStateOf(false) }
  var showReviewSheet by remember { mutableStateOf(false) }
  var isVideoPlaying by remember { mutableStateOf(false) }
  var videoProgress by remember { mutableFloatStateOf(0.22f) }

  LaunchedEffect(isVideoPlaying) {
    if (isVideoPlaying) {
      while (true) {
        delay(100)
        videoProgress = if (videoProgress >= 1f) 0f else videoProgress + 0.015f
      }
    }
  }

  val (availBg, availFg) =
    when (item.availability) {
      CraftAvailability.IN_STOCK -> extended.tealContainer to extended.onTealContainer
      CraftAvailability.MADE_TO_ORDER ->
        MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
      CraftAvailability.LIMITED_BATCH -> extended.marigoldContainer to extended.onMarigoldContainer
    }

  val artisanInitials =
    item.artisan.name
      .trim()
      .split(" ")
      .filter { it.isNotBlank() }
      .take(2)
      .joinToString("") { it.first().uppercaseChar().toString() }
      .ifBlank { "VG" }

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 620.dp).fillMaxSize(),
      contentPadding = PaddingValues(bottom = 32.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Image Carousel
      item {
        Box(modifier = Modifier.fillMaxWidth().aspectRatio(4f / 3f)) {
          HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
            Image(
              painter = painterResource(id = item.drawableList[page]),
              contentDescription = item.name,
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxSize(),
            )
          }

          Surface(
            shape = CircleShape,
            color = availBg.copy(alpha = 0.95f),
            modifier = Modifier.align(Alignment.TopStart).padding(14.dp),
          ) {
            Text(
              text = item.availability.label,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = availFg,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
            )
          }

          FavouriteButton(
            isFavourite = item.isSaved,
            onToggle = onToggleSaved,
            modifier = Modifier.align(Alignment.TopEnd).padding(10.dp),
            testTag = "craft_detail_fav",
          )

          if (item.drawableList.size > 1) {
            Surface(
              shape = CircleShape,
              color = extended.sunsetDeep.copy(alpha = 0.75f),
              modifier = Modifier.align(Alignment.BottomEnd).padding(14.dp),
            ) {
              Text(
                text = "${pagerState.currentPage + 1}/${item.drawableList.size}",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
              )
            }
          }
        }
      }

      // Main Craft Info: Title, Price Range, Origin, Materials, Making Process
      item {
        Surface(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
          shape = MaterialTheme.shapes.large,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.Top,
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = item.category.label,
                  style = MaterialTheme.typography.labelMedium,
                  fontWeight = FontWeight.SemiBold,
                  color = extended.teal,
                )
                Text(
                  text = item.name,
                  style = MaterialTheme.typography.headlineSmall,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onSurface,
                )
              }
              Spacer(modifier = Modifier.width(12.dp))
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
              ) {
                Text(
                  text = "₹${item.priceInr}",
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                )
              }
            }

            RatingStars(rating = item.rating, reviewCount = item.reviewCount, starSize = 18.dp)

            Text(
              text = item.shortDescription,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Surface(
              shape = MaterialTheme.shapes.small,
              color = MaterialTheme.colorScheme.background,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = stringResource(R.string.craft_price_range_label),
                  style = MaterialTheme.typography.labelMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                  text = item.priceRangeText,
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.primary,
                )
              }
            }

            CraftSpecBlock(label = stringResource(R.string.craft_origin_label), value = item.origin)
            CraftSpecBlock(
              label = stringResource(R.string.craft_materials_label),
              value = item.materials,
            )
            CraftSpecBlock(
              label = stringResource(R.string.craft_process_label),
              value = item.makingProcess,
            )
          }
        }
      }

      // Artisan Card
      item {
        SectionHeader(title = stringResource(R.string.craft_artisan_section))
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
          shape = MaterialTheme.shapes.large,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Box(
                modifier =
                  Modifier.size(52.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center,
              ) {
                Text(
                  text = artisanInitials,
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onPrimary,
                )
              }
              Column(modifier = Modifier.weight(1f)) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Text(
                    text = item.artisan.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                  )
                  Icon(
                    imageVector = Icons.Outlined.Verified,
                    contentDescription = "Verified Artisan",
                    tint = extended.teal,
                    modifier = Modifier.size(16.dp),
                  )
                }
                Text(
                  text = "${item.artisan.village} · ${item.artisan.yearsActive}",
                  style = MaterialTheme.typography.labelMedium,
                  color = MaterialTheme.colorScheme.primary,
                )
              }
            }

            Text(
              text = item.artisan.story,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            OutlinedButton(
              onClick = { showArtisanDialog = true },
              shape = RoundedCornerShape(24.dp),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
              modifier = Modifier.fillMaxWidth().height(48.dp).testTag("craft_view_artisan_btn"),
            ) {
              Text(
                text = stringResource(R.string.craft_view_artisan_btn),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
              )
            }
          }
        }
      }

      // Studio Video Clip Card
      item {
        Surface(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
          shape = MaterialTheme.shapes.large,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Text(
              text = stringResource(R.string.craft_video_title),
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
            )
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Surface(
                onClick = { isVideoPlaying = !isVideoPlaying },
                shape = CircleShape,
                color = extended.teal,
                modifier = Modifier.size(48.dp).testTag("craft_video_play_btn"),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector =
                      if (isVideoPlaying) Icons.Outlined.Pause else Icons.Outlined.PlayArrow,
                    contentDescription = if (isVideoPlaying) "Pause" else "Play",
                    tint = MaterialTheme.colorScheme.onSecondary,
                  )
                }
              }
              Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                  text = item.videoTitle,
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.SemiBold,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                LinearProgressIndicator(
                  progress = { videoProgress },
                  color = extended.teal,
                  trackColor = MaterialTheme.colorScheme.surfaceVariant,
                  modifier = Modifier.fillMaxWidth().height(5.dp).clip(CircleShape),
                )
              }
              Text(
                text = item.videoDuration,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }

      // Workshop Location Card
      item {
        Surface(
          onClick = onOpenMap,
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
          shape = MaterialTheme.shapes.large,
          border = BorderStroke(1.dp, extended.teal.copy(alpha = 0.3f)),
        ) {
          Box(
            modifier =
              Modifier.fillMaxWidth()
                .height(108.dp)
                .background(
                  Brush.linearGradient(
                    colors =
                      listOf(
                        extended.tealContainer,
                        MaterialTheme.colorScheme.background,
                        extended.marigoldContainer.copy(alpha = 0.65f),
                      )
                  )
                )
                .padding(16.dp)
          ) {
            Column(
              modifier = Modifier.align(Alignment.CenterStart),
              verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
              Text(
                text = stringResource(R.string.craft_location_title),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = extended.onTealContainer,
              )
              Text(
                text = item.location,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
              )
              Text(
                text = item.landmark,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            Surface(
              shape = CircleShape,
              color = MaterialTheme.colorScheme.primary,
              modifier = Modifier.align(Alignment.TopEnd),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Icon(
                  imageVector = Icons.Outlined.LocationOn,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.onPrimary,
                  modifier = Modifier.size(14.dp),
                )
                Text(
                  text = stringResource(R.string.food_detail_open_map),
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onPrimary,
                )
              }
            }
            Icon(
              imageVector = Icons.Outlined.Map,
              contentDescription = null,
              tint = extended.teal.copy(alpha = 0.22f),
              modifier = Modifier.align(Alignment.BottomEnd).size(44.dp),
            )
          }
        }
      }

      // Reviews
      item {
        SectionHeader(
          title = stringResource(R.string.food_detail_reviews),
          subtitle = "${item.reviewCount} buyer ratings",
          actionLabel = stringResource(R.string.food_detail_write_review),
          onActionClick = { showReviewSheet = true },
          testTag = "craft_write_review_btn",
        )
      }

      items(items = item.reviews, key = { it.id }) { review ->
        ReviewTile(
          authorName = review.authorName,
          dateLabel = review.dateLabel,
          rating = review.rating,
          comment = review.comment,
          modifier = Modifier.padding(horizontal = 16.dp),
        )
      }
    }
  }

  if (showArtisanDialog) {
    AlertDialog(
      onDismissRequest = { showArtisanDialog = false },
      containerColor = MaterialTheme.colorScheme.surface,
      title = {
        Text(
          text = item.artisan.name,
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
        )
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Text(
            text = "${item.artisan.village} · ${item.landmark}",
            style = MaterialTheme.typography.labelLarge,
            color = extended.teal,
          )
          Text(
            text = item.artisan.story,
            style = MaterialTheme.typography.bodyMedium,
          )
          Surface(
            shape = MaterialTheme.shapes.small,
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text(
                text = "${stringResource(R.string.craft_artisan_lineage)}: ${item.artisan.yearsActive}",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
              )
              Text(
                text = "${stringResource(R.string.craft_artisan_hours)}: ${item.artisan.workshopHours}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      },
      confirmButton = {
        TextButton(onClick = { showArtisanDialog = false }) {
          Text(stringResource(R.string.craft_artisan_close))
        }
      },
    )
  }

  if (showReviewSheet) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var selectedStars by remember { mutableIntStateOf(5) }
    var draftText by remember { mutableStateOf("") }

    ModalBottomSheet(
      onDismissRequest = { showReviewSheet = false },
      sheetState = sheetState,
      containerColor = MaterialTheme.colorScheme.surface,
      shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
    ) {
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .navigationBarsPadding()
            .imePadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = Icons.Outlined.RateReview,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = stringResource(R.string.food_detail_write_review),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
          )
        }
        RatingStars(
          rating = selectedStars.toDouble(),
          starSize = 30.dp,
          onRatingSelected = { selectedStars = it },
          testTagPrefix = "craft_review_star",
        )
        OutlinedTextField(
          value = draftText,
          onValueChange = { draftText = it },
          placeholder = { Text(stringResource(R.string.review_hint)) },
          minLines = 3,
          maxLines = 4,
          shape = MaterialTheme.shapes.small,
          colors =
            OutlinedTextFieldDefaults.colors(
              focusedBorderColor = MaterialTheme.colorScheme.primary,
              unfocusedBorderColor = extended.subtleBorder,
              cursorColor = MaterialTheme.colorScheme.primary,
            ),
          modifier = Modifier.fillMaxWidth().testTag("craft_review_input"),
        )
        Button(
          onClick = {
            if (draftText.isNotBlank()) {
              onSubmitReview(selectedStars.toDouble(), draftText)
              showReviewSheet = false
            }
          },
          enabled = draftText.isNotBlank(),
          shape = RoundedCornerShape(24.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primary,
              contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
          modifier = Modifier.fillMaxWidth().height(50.dp).testTag("craft_review_submit_btn"),
        ) {
          Text(stringResource(R.string.review_submit))
        }
      }
    }
  }
}

@Composable
private fun CraftSpecBlock(label: String, value: String) {
  Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelMedium,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.primary,
    )
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}
