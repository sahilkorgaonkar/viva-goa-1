package com.example.features.culture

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.RateReview
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.example.models.CultureItem
import com.example.ui.theme.VivaGoaTheme
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CultureDetailScreen(
  item: CultureItem,
  relatedItems: List<CultureItem>,
  onBack: () -> Unit,
  onToggleSaved: () -> Unit,
  onOpenRelatedItem: (String) -> Unit,
  onOpenEvents: () -> Unit,
  onSubmitReview: (rating: Double, comment: String) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  val pagerState = rememberPagerState(pageCount = { item.drawableList.size.coerceAtLeast(1) })
  var isMediaPlaying by remember { mutableStateOf(false) }
  var mediaProgress by remember { mutableFloatStateOf(0.28f) }
  var showReviewSheet by remember { mutableStateOf(false) }

  LaunchedEffect(isMediaPlaying) {
    if (isMediaPlaying) {
      while (true) {
        delay(100)
        mediaProgress = if (mediaProgress >= 1f) 0f else mediaProgress + 0.015f
      }
    }
  }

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
              contentDescription = item.title,
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxSize(),
            )
          }

          Surface(
            shape = CircleShape,
            color = extended.marigoldContainer.copy(alpha = 0.94f),
            modifier = Modifier.align(Alignment.TopStart).padding(14.dp),
          ) {
            Text(
              text = item.category.label,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = extended.onMarigoldContainer,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
            )
          }

          FavouriteButton(
            isFavourite = item.isSaved,
            onToggle = onToggleSaved,
            modifier = Modifier.align(Alignment.TopEnd).padding(10.dp),
            testTag = "culture_detail_fav",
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

      // Overview + History & Significance
      item {
        Surface(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
          shape = MaterialTheme.shapes.large,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Text(
              text = item.title,
              style = MaterialTheme.typography.headlineSmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )

            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.LocationOn,
                contentDescription = null,
                tint = extended.teal,
                modifier = Modifier.size(16.dp),
              )
              Text(
                text = item.location,
                style = MaterialTheme.typography.labelLarge,
                color = extended.teal,
              )
            }

            RatingStars(rating = item.rating, reviewCount = item.reviewCount, starSize = 18.dp)

            Text(
              text = stringResource(R.string.culture_history_title),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
              modifier = Modifier.padding(top = 4.dp),
            )
            Text(
              text = item.historySignificance,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }
      }

      // Interesting Facts
      item {
        Surface(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
          shape = MaterialTheme.shapes.large,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.AutoAwesome,
                contentDescription = null,
                tint = extended.marigold,
              )
              Text(
                text = stringResource(R.string.culture_facts_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
              )
            }

            item.interestingFacts.forEach { fact ->
              Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.background,
                modifier = Modifier.fillMaxWidth(),
              ) {
                Text(
                  text = "• $fact",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                  modifier = Modifier.padding(12.dp),
                )
              }
            }
          }
        }
      }

      // Heritage Media / Video Card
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
              text = stringResource(R.string.culture_media_title),
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
            )
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Surface(
                onClick = { isMediaPlaying = !isMediaPlaying },
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(48.dp).testTag("culture_media_play_btn"),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector =
                      if (isMediaPlaying) Icons.Outlined.Pause else Icons.Outlined.PlayArrow,
                    contentDescription = if (isMediaPlaying) "Pause" else "Play",
                    tint = MaterialTheme.colorScheme.onPrimary,
                  )
                }
              }
              Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                  text = item.mediaTitle,
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.SemiBold,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                LinearProgressIndicator(
                  progress = { mediaProgress },
                  color = MaterialTheme.colorScheme.primary,
                  trackColor = MaterialTheme.colorScheme.surfaceVariant,
                  modifier = Modifier.fillMaxWidth().height(5.dp).clip(CircleShape),
                )
              }
              Text(
                text = item.mediaDuration,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }

      // Related Event Card
      item {
        Surface(
          onClick = onOpenEvents,
          modifier =
            Modifier.fillMaxWidth()
              .padding(horizontal = 16.dp)
              .testTag("culture_related_event_card"),
          shape = MaterialTheme.shapes.large,
          color = extended.tealContainer,
          border = BorderStroke(1.dp, extended.teal.copy(alpha = 0.3f)),
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              modifier = Modifier.weight(1f),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.CalendarMonth,
                contentDescription = null,
                tint = extended.onTealContainer,
              )
              Column {
                Text(
                  text = stringResource(R.string.culture_related_event_title),
                  style = MaterialTheme.typography.labelSmall,
                  color = extended.onTealContainer.copy(alpha = 0.8f),
                )
                Text(
                  text = item.relatedEvent.title,
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.Bold,
                  color = extended.onTealContainer,
                )
                Text(
                  text = "${item.relatedEvent.dateLabel} · ${item.relatedEvent.location}",
                  style = MaterialTheme.typography.bodySmall,
                  color = extended.onTealContainer,
                )
              }
            }
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
              contentDescription = null,
              tint = extended.onTealContainer,
            )
          }
        }
      }

      // Related Items
      if (relatedItems.isNotEmpty()) {
        item {
          SectionHeader(title = stringResource(R.string.culture_related_items_title))
          Spacer(modifier = Modifier.height(8.dp))
          LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            items(items = relatedItems, key = { it.id }) { related ->
              Surface(
                modifier =
                  Modifier.width(200.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .clickable { onOpenRelatedItem(related.id) },
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(0.75.dp, extended.subtleBorder),
              ) {
                Column {
                  Image(
                    painter = painterResource(id = related.drawableList.first()),
                    contentDescription = related.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().height(96.dp),
                  )
                  Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                      text = related.title,
                      style = MaterialTheme.typography.titleSmall,
                      fontWeight = FontWeight.Bold,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                      text = related.category.label,
                      style = MaterialTheme.typography.labelSmall,
                      color = MaterialTheme.colorScheme.primary,
                    )
                  }
                }
              }
            }
          }
        }
      }

      // Reviews
      item {
        SectionHeader(
          title = stringResource(R.string.food_detail_reviews),
          subtitle = "${item.reviewCount} community notes",
          actionLabel = stringResource(R.string.food_detail_write_review),
          onActionClick = { showReviewSheet = true },
          testTag = "culture_write_review_btn",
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
          testTagPrefix = "culture_review_star",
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
          modifier = Modifier.fillMaxWidth().testTag("culture_review_input"),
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
          modifier = Modifier.fillMaxWidth().height(50.dp).testTag("culture_review_submit_btn"),
        ) {
          Text(stringResource(R.string.review_submit))
        }
      }
    }
  }
}
