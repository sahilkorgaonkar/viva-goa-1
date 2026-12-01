package com.example.features.community

import android.net.Uri
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.PeopleOutline
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.example.R
import com.example.core.widgets.EmptyState
import com.example.core.widgets.ItemCardSkeleton
import com.example.core.widgets.VivaGoaImage
import com.example.models.FeedPost
import com.example.models.FeedTab
import com.example.models.PostMedia
import com.example.models.StoryItem
import com.example.ui.theme.VivaGoaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeFeedScreen(
  uiState: CommunityUiState,
  currentUserName: String,
  currentUserHandle: String,
  onSelectTab: (FeedTab) -> Unit,
  onRefresh: () -> Unit,
  onOpenCreatePost: () -> Unit,
  onOpenReels: () -> Unit,
  onMarkStorySeen: (String) -> Unit,
  onToggleLike: (String) -> Unit,
  onToggleSave: (String) -> Unit,
  onToggleFollow: (String) -> Unit,
  onSharePost: (FeedPost) -> Unit,
  onAddComment: (postId: String, text: String) -> Unit,
  onToggleCommentLike: (postId: String, commentId: String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  var activeCommentPostId by remember { mutableStateOf<String?>(null) }
  var activeStory by remember { mutableStateOf<StoryItem?>(null) }

  val activeCommentPost =
    remember(activeCommentPostId, uiState.allPosts) {
      uiState.allPosts.firstOrNull { it.id == activeCommentPostId }
    }

  PullToRefreshBox(
    isRefreshing = uiState.isRefreshing,
    onRefresh = onRefresh,
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
  ) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
      LazyColumn(
        modifier = Modifier.widthIn(max = 600.dp).fillMaxSize(),
        contentPadding = PaddingValues(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        // Stories Row
        item {
          StoriesRow(
            stories = uiState.stories,
            onStoryClick = { story ->
              if (story.isYourStory) {
                onOpenCreatePost()
              } else {
                onMarkStorySeen(story.id)
                activeStory = story
              }
            },
          )
        }

        // Feed Tabs + Quick Reels Pill
        item {
          Column(modifier = Modifier.fillMaxWidth()) {
            val selectedIndex = FeedTab.entries.indexOf(uiState.selectedTab).coerceAtLeast(0)
            TabRow(
              selectedTabIndex = selectedIndex,
              containerColor = MaterialTheme.colorScheme.surface,
              contentColor = MaterialTheme.colorScheme.primary,
              indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                  modifier = Modifier.tabIndicatorOffset(tabPositions[selectedIndex]),
                  color = MaterialTheme.colorScheme.primary,
                )
              },
            ) {
              FeedTab.entries.forEach { tab ->
                val selected = tab == uiState.selectedTab
                Tab(
                  selected = selected,
                  onClick = { onSelectTab(tab) },
                  text = {
                    Text(
                      text = tab.label,
                      style = MaterialTheme.typography.labelLarge,
                      fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    )
                  },
                  modifier = Modifier.testTag("feed_tab_${tab.name.lowercase()}"),
                )
              }
            }

            Surface(
              onClick = onOpenReels,
              shape = RoundedCornerShape(24.dp),
              color = extended.tealContainer,
              border = BorderStroke(0.75.dp, extended.teal.copy(alpha = 0.35f)),
              modifier =
                Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                  .fillMaxWidth()
                  .testTag("home_watch_reels_button"),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Icon(
                    imageVector = Icons.Outlined.PlayCircle,
                    contentDescription = null,
                    tint = extended.onTealContainer,
                  )
                  Text(
                    text = stringResource(R.string.feed_watch_reels),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = extended.onTealContainer,
                  )
                }
                Text(
                  text = "${uiState.reels.size} reels",
                  style = MaterialTheme.typography.labelSmall,
                  color = extended.onTealContainer,
                )
              }
            }
          }
        }

        if (uiState.isRefreshing) {
          items(2) {
            ItemCardSkeleton(modifier = Modifier.padding(horizontal = 16.dp))
          }
        } else if (uiState.visiblePosts.isEmpty()) {
          item {
            EmptyState(
              icon = Icons.Outlined.PeopleOutline,
              title = stringResource(R.string.feed_empty_following),
              subtitle = stringResource(R.string.feed_empty_following_sub),
              actionLabel = stringResource(R.string.feed_explore_for_you),
              onActionClick = { onSelectTab(FeedTab.FOR_YOU) },
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        } else {
          items(items = uiState.visiblePosts, key = { it.id }) { post ->
            FeedPostCard(
              post = post,
              isOwnPost = post.authorHandle == currentUserHandle,
              onToggleLike = { onToggleLike(post.id) },
              onOpenComments = { activeCommentPostId = post.id },
              onShare = { onSharePost(post) },
              onToggleSave = { onToggleSave(post.id) },
              onToggleFollow = { onToggleFollow(post.authorHandle) },
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        }
      }
    }
  }

  if (activeCommentPost != null) {
    CommentsBottomSheet(
      comments = activeCommentPost.comments,
      onDismiss = { activeCommentPostId = null },
      onSendComment = { text -> onAddComment(activeCommentPost.id, text) },
      onToggleCommentLike = { commentId ->
        onToggleCommentLike(activeCommentPost.id, commentId)
      },
    )
  }

  if (activeStory != null) {
    val story = activeStory!!
    Dialog(onDismissRequest = { activeStory = null }) {
      Surface(
        shape = MaterialTheme.shapes.large,
        color = extended.sunsetDeep,
        modifier = Modifier.fillMaxWidth().testTag("story_viewer_dialog"),
      ) {
        Box(modifier = Modifier.fillMaxWidth().aspectRatio(3f / 4f)) {
          if (story.drawableRes != null) {
            Image(
              painter = painterResource(id = story.drawableRes),
              contentDescription = story.highlightTitle,
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxSize(),
            )
          }
          Box(
            modifier =
              Modifier.fillMaxSize()
                .background(
                  Brush.verticalGradient(
                    colors =
                      listOf(
                        extended.sunsetDeep.copy(alpha = 0.72f),
                        extended.sunsetDeep.copy(alpha = 0.12f),
                        extended.sunsetDeep.copy(alpha = 0.88f),
                      )
                  )
                )
          )

          Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Box(
                modifier =
                  Modifier.size(34.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center,
              ) {
                Text(
                  text = story.avatarInitials,
                  style = MaterialTheme.typography.labelMedium,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onPrimary,
                )
              }
              Column {
                Text(
                  text = story.userName,
                  style = MaterialTheme.typography.labelLarge,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onPrimary,
                )
                Text(
                  text = story.village,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                )
              }
            }
            IconButton(
              onClick = { activeStory = null },
              modifier = Modifier.minimumInteractiveComponentSize(),
            ) {
              Icon(
                imageVector = Icons.Outlined.Close,
                contentDescription = "Close story",
                tint = MaterialTheme.colorScheme.onPrimary,
              )
            }
          }

          Column(
            modifier = Modifier.align(Alignment.BottomStart).padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Text(
              text = story.highlightTitle,
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onPrimary,
            )
            Text(
              text = story.highlightCaption,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun StoriesRow(
  stories: List<StoryItem>,
  onStoryClick: (StoryItem) -> Unit,
) {
  val extended = VivaGoaTheme.extendedColors
  LazyRow(
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
    horizontalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    items(items = stories, key = { it.id }) { story ->
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier =
          Modifier.width(72.dp)
            .clip(MaterialTheme.shapes.small)
            .clickable { onStoryClick(story) }
            .padding(vertical = 4.dp)
            .testTag("story_item_${story.id}"),
      ) {
        Box(contentAlignment = Alignment.BottomEnd) {
          val ringModifier =
            if (story.hasUnseen) {
              Modifier.border(
                width = 2.5.dp,
                brush =
                  Brush.linearGradient(
                    colors = listOf(MaterialTheme.colorScheme.primary, extended.marigold, extended.teal)
                  ),
                shape = CircleShape,
              )
            } else {
              Modifier.border(
                width = 1.5.dp,
                color = extended.subtleBorder,
                shape = CircleShape,
              )
            }

          Box(
            modifier =
              Modifier.size(64.dp)
                .then(ringModifier)
                .padding(4.dp)
                .clip(CircleShape)
                .background(
                  if (story.isYourStory) MaterialTheme.colorScheme.primaryContainer
                  else MaterialTheme.colorScheme.surface
                ),
            contentAlignment = Alignment.Center,
          ) {
            if (story.drawableRes != null && !story.isYourStory) {
              Image(
                painter = painterResource(id = story.drawableRes),
                contentDescription = story.userName,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().clip(CircleShape),
              )
            } else {
              Text(
                text = story.avatarInitials,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
              )
            }
          }

          if (story.isYourStory) {
            Box(
              modifier =
                Modifier.size(22.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.primary)
                  .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Rounded.Add,
                contentDescription = stringResource(R.string.story_your_story),
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(14.dp),
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = story.userName,
          style = MaterialTheme.typography.labelSmall,
          fontWeight = if (story.hasUnseen) FontWeight.SemiBold else FontWeight.Normal,
          color = MaterialTheme.colorScheme.onBackground,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FeedPostCard(
  post: FeedPost,
  isOwnPost: Boolean,
  onToggleLike: () -> Unit,
  onOpenComments: () -> Unit,
  onShare: () -> Unit,
  onToggleSave: () -> Unit,
  onToggleFollow: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  val pagerState = rememberPagerState(pageCount = { post.mediaList.size.coerceAtLeast(1) })
  val likeScale by
    animateFloatAsState(
      targetValue = if (post.isLiked) 1.15f else 1f,
      animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
      label = "post_like_scale",
    )

  val initials =
    post.authorName
      .trim()
      .split(" ")
      .filter { it.isNotBlank() }
      .take(2)
      .joinToString("") { it.first().uppercaseChar().toString() }
      .ifBlank { "VG" }

  Surface(
    modifier =
      modifier
        .fillMaxWidth()
        .shadow(
          elevation = 5.dp,
          shape = MaterialTheme.shapes.medium,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        ),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder.copy(alpha = 0.7f)),
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      // Card Header
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Box(
          modifier =
            Modifier.size(40.dp)
              .clip(CircleShape)
              .background(MaterialTheme.colorScheme.primaryContainer),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = initials,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
          )
        }

        Spacer(modifier = Modifier.width(10.dp))

        Column(modifier = Modifier.weight(1f)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Text(
              text = post.authorName,
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            if (post.isVerified) {
              Icon(
                imageVector = Icons.Outlined.Verified,
                contentDescription = "Verified Goan Creator",
                tint = extended.teal,
                modifier = Modifier.size(15.dp),
              )
            }
            Text(
              text = "· ${post.timeAgo}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.LocationOn,
              contentDescription = null,
              tint = extended.teal,
              modifier = Modifier.size(13.dp),
            )
            Text(
              text = post.location,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }

        if (!isOwnPost) {
          TextButton(
            onClick = onToggleFollow,
            modifier = Modifier.testTag("post_follow_${post.id}"),
          ) {
            Text(
              text =
                stringResource(
                  if (post.isFollowingAuthor) R.string.feed_following else R.string.feed_follow
                ),
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color =
                if (post.isFollowingAuthor) MaterialTheme.colorScheme.onSurfaceVariant
                else MaterialTheme.colorScheme.primary,
            )
          }
        }
      }

      // Media Carousel with 1/3 counter
      Box(modifier = Modifier.fillMaxWidth().aspectRatio(4f / 3f)) {
        HorizontalPager(
          state = pagerState,
          modifier = Modifier.fillMaxSize(),
        ) { pageIndex ->
          val media = post.mediaList[pageIndex]
          PostMediaView(media = media, contentDescription = post.caption)
        }

        Surface(
          shape = CircleShape,
          color = extended.marigoldContainer.copy(alpha = 0.94f),
          modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
        ) {
          Text(
            text = post.postType.label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = extended.onMarigoldContainer,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }

        if (post.mediaList.size > 1) {
          Surface(
            shape = CircleShape,
            color = extended.sunsetDeep.copy(alpha = 0.75f),
            modifier = Modifier.align(Alignment.TopEnd).padding(12.dp),
          ) {
            Text(
              text = "${pagerState.currentPage + 1}/${post.mediaList.size}",
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onPrimary,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
        }
      }

      if (post.mediaList.size > 1) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
          horizontalArrangement = Arrangement.Center,
        ) {
          repeat(post.mediaList.size) { index ->
            val active = index == pagerState.currentPage
            Box(
              modifier =
                Modifier.padding(horizontal = 3.dp)
                  .size(if (active) 7.dp else 5.dp)
                  .clip(CircleShape)
                  .background(
                    if (active) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.outline
                  )
            )
          }
        }
      }

      // Action Bar (Like, Comment, Share, Save)
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(
            onClick = onToggleLike,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("post_like_${post.id}"),
          ) {
            Icon(
              imageVector =
                if (post.isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
              contentDescription = stringResource(R.string.feed_like_cd),
              tint =
                if (post.isLiked) MaterialTheme.colorScheme.error
                else MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.scale(likeScale),
            )
          }
          Text(
            text = post.likesCount.toString(),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
          )

          Spacer(modifier = Modifier.width(8.dp))

          IconButton(
            onClick = onOpenComments,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("post_comment_${post.id}"),
          ) {
            Icon(
              imageVector = Icons.Outlined.ChatBubbleOutline,
              contentDescription = stringResource(R.string.feed_comment_cd),
              tint = MaterialTheme.colorScheme.onSurface,
            )
          }
          Text(
            text = post.comments.size.toString(),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
          )

          Spacer(modifier = Modifier.width(6.dp))

          IconButton(
            onClick = onShare,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("post_share_${post.id}"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Share,
              contentDescription = stringResource(R.string.feed_share_cd),
              tint = MaterialTheme.colorScheme.onSurface,
            )
          }
        }

        IconButton(
          onClick = onToggleSave,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("post_save_${post.id}"),
        ) {
          Icon(
            imageVector =
              if (post.isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
            contentDescription = stringResource(R.string.feed_save_cd),
            tint =
              if (post.isSaved) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.onSurface,
          )
        }
      }

      // Caption & Hashtags
      Column(
        modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Text(
          text = post.caption,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )

        if (post.hashtags.isNotEmpty()) {
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            post.hashtags.forEach { hashtag ->
              Text(
                text = hashtag,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = extended.teal,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun PostMediaView(
  media: PostMedia,
  contentDescription: String,
) {
  when {
    !media.localUriString.isNullOrBlank() -> {
      AsyncImage(
        model = Uri.parse(media.localUriString),
        contentDescription = contentDescription,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize(),
      )
    }
    media.drawableRes != null -> {
      Image(
        painter = painterResource(id = media.drawableRes),
        contentDescription = contentDescription,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize(),
      )
    }
    else -> {
      VivaGoaImage(
        imageUrl = media.imageUrl,
        contentDescription = contentDescription,
        modifier = Modifier.fillMaxSize(),
      )
    }
  }
}
