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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Museum
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.CategoryChips
import com.example.core.widgets.EmptyState
import com.example.core.widgets.FavouriteButton
import com.example.core.widgets.ItemCardSkeleton
import com.example.core.widgets.RatingStars
import com.example.core.widgets.SearchBarField
import com.example.core.widgets.SectionHeader
import com.example.models.CommunityStory
import com.example.models.CultureCategory
import com.example.models.CultureItem
import com.example.ui.theme.VivaGoaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CultureListScreen(
  uiState: CultureUiState,
  onBack: () -> Unit,
  onSearchQueryChange: (String) -> Unit,
  onSelectCategory: (CultureCategory) -> Unit,
  onResetFilters: () -> Unit,
  onRefresh: () -> Unit,
  onToggleCultureSaved: (String) -> Unit,
  onOpenCultureDetail: (String) -> Unit,
  onShareStory: (title: String, body: String, tag: String) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  var showShareStorySheet by remember { mutableStateOf(false) }

  PullToRefreshBox(
    isRefreshing = uiState.isRefreshing,
    onRefresh = onRefresh,
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
  ) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
      LazyColumn(
        modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        // Featured Carousel at top
        if (uiState.featuredItems.isNotEmpty() && uiState.searchQuery.isBlank()) {
          item {
            SectionHeader(title = stringResource(R.string.culture_featured_section))
            Spacer(modifier = Modifier.height(8.dp))
            FeaturedCultureCarousel(
              items = uiState.featuredItems,
              onOpenDetail = onOpenCultureDetail,
            )
          }
        }

        // Search + Categories
        item {
          SearchBarField(
            query = uiState.searchQuery,
            onQueryChange = onSearchQueryChange,
            placeholder = stringResource(R.string.culture_search_hint),
            modifier = Modifier.padding(horizontal = 16.dp),
            testTag = "culture_search_bar",
          )
        }

        item {
          CategoryChips(
            categories = CultureCategory.entries.map { it.label },
            selectedCategory = uiState.selectedCategory.label,
            onCategorySelected = { label ->
              val cat = CultureCategory.entries.firstOrNull { it.label == label } ?: CultureCategory.ALL
              onSelectCategory(cat)
            },
            testTagPrefix = "culture_category",
          )
        }

        item {
          SectionHeader(
            title = stringResource(R.string.culture_explore_section),
            subtitle = "${uiState.filteredItems.size} heritage entries",
          )
        }

        if (uiState.isRefreshing) {
          items(2) {
            ItemCardSkeleton(modifier = Modifier.padding(horizontal = 16.dp))
          }
        } else if (uiState.filteredItems.isEmpty()) {
          item {
            EmptyState(
              icon = Icons.Outlined.Museum,
              title = stringResource(R.string.culture_empty_title),
              subtitle = stringResource(R.string.culture_empty_sub),
              actionLabel = stringResource(R.string.empty_reset_action),
              onActionClick = onResetFilters,
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        } else {
          items(items = uiState.filteredItems, key = { it.id }) { item ->
            CultureItemCard(
              item = item,
              onClick = { onOpenCultureDetail(item.id) },
              onToggleSaved = { onToggleCultureSaved(item.id) },
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        }

        // Community Stories Section
        item {
          Spacer(modifier = Modifier.height(4.dp))
          SectionHeader(
            title = stringResource(R.string.culture_stories_section),
            subtitle = stringResource(R.string.culture_stories_sub),
            actionLabel = stringResource(R.string.culture_share_story_btn),
            onActionClick = { showShareStorySheet = true },
            testTag = "culture_share_story_btn",
          )
        }

        items(items = uiState.communityStories, key = { it.id }) { story ->
          CommunityStoryCard(
            story = story,
            modifier = Modifier.padding(horizontal = 16.dp),
          )
        }
      }
    }
  }

  if (showShareStorySheet) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var storyTitle by remember { mutableStateOf("") }
    var storyBody by remember { mutableStateOf("") }
    var storyTag by remember { mutableStateOf("Traditions") }

    ModalBottomSheet(
      onDismissRequest = { showShareStorySheet = false },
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
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = Icons.Outlined.AutoStories,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = stringResource(R.string.culture_story_sheet_title),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
          )
        }

        CategoryChips(
          categories = listOf("Traditions", "Festivals", "Food Heritage", "Music", "Arts"),
          selectedCategory = storyTag,
          onCategorySelected = { storyTag = it },
          contentPadding = PaddingValues(0.dp),
        )

        OutlinedTextField(
          value = storyTitle,
          onValueChange = { storyTitle = it },
          label = { Text(stringResource(R.string.culture_story_title_label)) },
          singleLine = true,
          shape = MaterialTheme.shapes.small,
          colors =
            OutlinedTextFieldDefaults.colors(
              focusedBorderColor = MaterialTheme.colorScheme.primary,
              unfocusedBorderColor = extended.subtleBorder,
              cursorColor = MaterialTheme.colorScheme.primary,
            ),
          modifier = Modifier.fillMaxWidth().testTag("culture_story_title_input"),
        )

        OutlinedTextField(
          value = storyBody,
          onValueChange = { storyBody = it },
          label = { Text(stringResource(R.string.culture_story_body_label)) },
          minLines = 3,
          maxLines = 5,
          shape = MaterialTheme.shapes.small,
          colors =
            OutlinedTextFieldDefaults.colors(
              focusedBorderColor = MaterialTheme.colorScheme.primary,
              unfocusedBorderColor = extended.subtleBorder,
              cursorColor = MaterialTheme.colorScheme.primary,
            ),
          modifier = Modifier.fillMaxWidth().testTag("culture_story_body_input"),
        )

        Button(
          onClick = {
            if (storyTitle.isNotBlank() && storyBody.isNotBlank()) {
              onShareStory(storyTitle, storyBody, storyTag)
              showShareStorySheet = false
            }
          },
          enabled = storyTitle.isNotBlank() && storyBody.isNotBlank(),
          shape = RoundedCornerShape(24.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primary,
              contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
          modifier = Modifier.fillMaxWidth().height(50.dp).testTag("culture_story_submit_btn"),
        ) {
          Text(stringResource(R.string.culture_story_submit))
        }
      }
    }
  }
}

@Composable
private fun FeaturedCultureCarousel(
  items: List<CultureItem>,
  onOpenDetail: (String) -> Unit,
) {
  val extended = VivaGoaTheme.extendedColors
  val pagerState = rememberPagerState(pageCount = { items.size })

  Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
    HorizontalPager(
      state = pagerState,
      contentPadding = PaddingValues(horizontal = 16.dp),
      pageSpacing = 12.dp,
    ) { page ->
      val item = items[page]
      Surface(
        modifier =
          Modifier.fillMaxWidth()
            .aspectRatio(16f / 9f)
            .shadow(
              elevation = 6.dp,
              shape = MaterialTheme.shapes.large,
              ambientColor = extended.softShadow,
              spotColor = extended.softShadow,
            )
            .clip(MaterialTheme.shapes.large)
            .clickable { onOpenDetail(item.id) }
            .testTag("culture_featured_${item.id}"),
        shape = MaterialTheme.shapes.large,
        color = extended.sunsetDeep,
      ) {
        Box(modifier = Modifier.fillMaxSize()) {
          Image(
            painter = painterResource(id = item.drawableList.first()),
            contentDescription = item.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
          )
          Box(
            modifier =
              Modifier.fillMaxSize()
                .background(
                  Brush.verticalGradient(
                    colors =
                      listOf(
                        extended.sunsetDeep.copy(alpha = 0.2f),
                        extended.sunsetDeep.copy(alpha = 0.88f),
                      )
                  )
                )
          )

          Surface(
            shape = CircleShape,
            color = extended.marigoldContainer.copy(alpha = 0.94f),
            modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
          ) {
            Text(
              text = item.category.label,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = extended.onMarigoldContainer,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }

          Column(
            modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Text(
              text = item.title,
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = item.subtitle,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }
      }
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.Center,
    ) {
      repeat(items.size) { index ->
        val active = index == pagerState.currentPage
        Box(
          modifier =
            Modifier.padding(horizontal = 3.dp)
              .size(if (active) 8.dp else 6.dp)
              .clip(CircleShape)
              .background(
                if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
              )
        )
      }
    }
  }
}

@Composable
private fun CultureItemCard(
  item: CultureItem,
  onClick: () -> Unit,
  onToggleSaved: () -> Unit,
  modifier: Modifier = Modifier,
) {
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
        )
        .clip(MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
        .testTag("culture_card_${item.id}"),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder.copy(alpha = 0.7f)),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().height(156.dp)) {
        Image(
          painter = painterResource(id = item.drawableList.first()),
          contentDescription = item.title,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        Surface(
          shape = CircleShape,
          color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.95f),
          modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
        ) {
          Text(
            text = item.category.label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }
        FavouriteButton(
          isFavourite = item.isSaved,
          onToggle = onToggleSaved,
          modifier = Modifier.align(Alignment.TopEnd).padding(6.dp),
          testTag = "culture_fav_${item.id}",
        )
      }

      Column(
        modifier = Modifier.padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Text(
          text = item.title,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = item.subtitle,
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
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Outlined.LocationOn,
              contentDescription = null,
              tint = extended.teal,
              modifier = Modifier.size(15.dp),
            )
            Spacer(modifier = Modifier.width(3.dp))
            Text(
              text = item.location,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          RatingStars(
            rating = item.rating,
            reviewCount = item.reviewCount,
            starSize = 14.dp,
          )
        }
      }
    }
  }
}

@Composable
private fun CommunityStoryCard(
  story: CommunityStory,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  Surface(
    modifier =
      modifier
        .fillMaxWidth()
        .shadow(
          elevation = 3.dp,
          shape = MaterialTheme.shapes.medium,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        ),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder.copy(alpha = 0.7f)),
  ) {
    Column(
      modifier = Modifier.padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(shape = CircleShape, color = extended.tealContainer) {
          Text(
            text = story.tag,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = extended.onTealContainer,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }
        Text(
          text = story.timeAgo,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
      Text(
        text = story.title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = story.body,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Text(
        text = "${story.authorName} · ${story.village}",
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.primary,
      )
    }
  }
}
