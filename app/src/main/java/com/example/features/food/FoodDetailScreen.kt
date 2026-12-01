package com.example.features.food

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
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.RateReview
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.FavouriteButton
import com.example.core.widgets.RatingStars
import com.example.core.widgets.ReviewTile
import com.example.core.widgets.SectionHeader
import com.example.models.FoodItem
import com.example.ui.theme.VivaGoaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodDetailScreen(
  item: FoodItem,
  onBack: () -> Unit,
  onToggleSaved: () -> Unit,
  onOpenRecipe: (String) -> Unit,
  onOpenMap: () -> Unit,
  onSubmitReview: (rating: Double, comment: String) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  val pagerState = rememberPagerState(pageCount = { item.drawableList.size.coerceAtLeast(1) })
  var showReviewSheet by remember { mutableStateOf(false) }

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
            color = extended.tealContainer.copy(alpha = 0.94f),
            modifier = Modifier.align(Alignment.TopStart).padding(14.dp),
          ) {
            Text(
              text = item.category.label,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = extended.onTealContainer,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
            )
          }

          FavouriteButton(
            isFavourite = item.isSaved,
            onToggle = onToggleSaved,
            modifier = Modifier.align(Alignment.TopEnd).padding(10.dp),
            testTag = "food_detail_fav",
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

      // Title, Price, Rating, Description & Action CTAs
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
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.Top,
            ) {
              Text(
                text = item.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
              )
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

            RatingStars(
              rating = item.rating,
              reviewCount = item.reviewCount,
              starSize = 18.dp,
            )

            Text(
              text = item.description,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Row(
              modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Button(
                onClick = onToggleSaved,
                shape = RoundedCornerShape(24.dp),
                colors =
                  ButtonDefaults.buttonColors(
                    containerColor =
                      if (item.isSaved) extended.tealContainer else MaterialTheme.colorScheme.primary,
                    contentColor =
                      if (item.isSaved) extended.onTealContainer else MaterialTheme.colorScheme.onPrimary,
                  ),
                modifier = Modifier.weight(1f).height(48.dp).testTag("food_detail_save_btn"),
              ) {
                Icon(
                  imageVector = Icons.Outlined.FavoriteBorder,
                  contentDescription = null,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text =
                    stringResource(
                      if (item.isSaved) R.string.food_detail_saved else R.string.food_detail_save
                    ),
                  style = MaterialTheme.typography.labelLarge,
                )
              }

              if (item.recipeId != null) {
                OutlinedButton(
                  onClick = { onOpenRecipe(item.recipeId) },
                  shape = RoundedCornerShape(24.dp),
                  border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                  modifier = Modifier.weight(1f).height(48.dp).testTag("food_detail_recipe_btn"),
                ) {
                  Icon(
                    imageVector = Icons.Outlined.MenuBook,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp),
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = stringResource(R.string.food_detail_view_recipe),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                  )
                }
              }
            }
          }
        }
      }

      // Vendor & Location Map Card
      item {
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
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Box(
                modifier =
                  Modifier.size(42.dp)
                    .clip(CircleShape)
                    .background(extended.marigoldContainer),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Outlined.Storefront,
                  contentDescription = null,
                  tint = extended.onMarigoldContainer,
                )
              }
              Column {
                Text(
                  text = stringResource(R.string.food_detail_vendor),
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                  text = item.vendorName,
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onSurface,
                )
              }
            }

            // Stylized Goan Location Map Card
            Surface(
              onClick = onOpenMap,
              shape = MaterialTheme.shapes.medium,
              border = BorderStroke(1.dp, extended.teal.copy(alpha = 0.3f)),
              modifier = Modifier.fillMaxWidth().testTag("food_detail_map_card"),
            ) {
              Box(
                modifier =
                  Modifier.fillMaxWidth()
                    .height(116.dp)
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
                    .padding(14.dp)
              ) {
                Column(
                  modifier = Modifier.align(Alignment.CenterStart),
                  verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Text(
                    text = stringResource(R.string.food_detail_location),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = extended.onTealContainer,
                  )
                  Text(
                    text = item.location,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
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
                      modifier = Modifier.size(15.dp),
                    )
                    Text(
                      text = stringResource(R.string.food_detail_open_map),
                      style = MaterialTheme.typography.labelSmall,
                      fontWeight = FontWeight.SemiBold,
                      color = MaterialTheme.colorScheme.onPrimary,
                    )
                  }
                }

                Icon(
                  imageVector = Icons.Outlined.Map,
                  contentDescription = null,
                  tint = extended.teal.copy(alpha = 0.22f),
                  modifier = Modifier.align(Alignment.BottomEnd).size(48.dp),
                )
              }
            }
          }
        }
      }

      // Reviews Section
      item {
        SectionHeader(
          title = stringResource(R.string.food_detail_reviews),
          subtitle = "${item.reviewCount} community ratings",
          actionLabel = stringResource(R.string.food_detail_write_review),
          onActionClick = { showReviewSheet = true },
          testTag = "food_write_review_btn",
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
          testTagPrefix = "food_review_star",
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
          modifier = Modifier.fillMaxWidth().testTag("food_review_input"),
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
          modifier = Modifier.fillMaxWidth().height(50.dp).testTag("food_review_submit_btn"),
        ) {
          Text(stringResource(R.string.review_submit))
        }
      }
    }
  }
}
