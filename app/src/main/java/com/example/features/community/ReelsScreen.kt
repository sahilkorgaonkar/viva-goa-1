package com.example.features.community

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
import com.example.models.ReelItem
import com.example.ui.theme.VivaGoaTheme
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ReelsScreen(
  reels: List<ReelItem>,
  onBack: () -> Unit,
  onToggleLike: (String) -> Unit,
  onToggleSave: (String) -> Unit,
  onToggleFollow: (String) -> Unit,
  onShareReel: (ReelItem) -> Unit,
  onAddComment: (reelId: String, text: String) -> Unit,
  onToggleCommentLike: (reelId: String, commentId: String) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  val pagerState = rememberPagerState(pageCount = { reels.size.coerceAtLeast(1) })
  var isPlaying by remember { mutableStateOf(true) }
  var progress by remember { mutableFloatStateOf(0f) }
  var activeCommentReelId by remember { mutableStateOf<String?>(null) }

  val activeCommentReel =
    remember(activeCommentReelId, reels) { reels.firstOrNull { it.id == activeCommentReelId } }

  LaunchedEffect(pagerState.currentPage, isPlaying) {
    if (isPlaying) {
      while (true) {
        delay(80)
        progress = if (progress >= 1f) 0f else progress + 0.012f
      }
    }
  }

  LaunchedEffect(pagerState.currentPage) {
    progress = 0f
    isPlaying = true
  }

  Box(modifier = modifier.fillMaxSize().background(extended.sunsetDeep)) {
    VerticalPager(
      state = pagerState,
      modifier = Modifier.fillMaxSize(),
    ) { page ->
      val reel = reels[page]
      val initials =
        reel.authorName
          .trim()
          .split(" ")
          .filter { it.isNotBlank() }
          .take(2)
          .joinToString("") { it.first().uppercaseChar().toString() }
          .ifBlank { "VG" }

      Box(
        modifier =
          Modifier.fillMaxSize().clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
          ) {
            isPlaying = !isPlaying
          }
      ) {
        if (reel.drawableRes != null) {
          Image(
            painter = painterResource(id = reel.drawableRes),
            contentDescription = reel.caption,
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
                      extended.sunsetDeep.copy(alpha = 0.65f),
                      extended.sunsetDeep.copy(alpha = 0.1f),
                      extended.sunsetDeep.copy(alpha = 0.88f),
                    )
                )
              )
        )

        if (!isPlaying) {
          Surface(
            shape = CircleShape,
            color = extended.sunsetDeep.copy(alpha = 0.65f),
            modifier = Modifier.align(Alignment.Center).size(74.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Outlined.PlayArrow,
                contentDescription = stringResource(R.string.reels_paused),
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(38.dp),
              )
            }
          }
        }

        // Right-side action column
        Column(
          modifier =
            Modifier.align(Alignment.BottomEnd)
              .windowInsetsPadding(WindowInsets.navigationBars)
              .padding(end = 14.dp, bottom = 28.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          ReelSideAction(
            icon = if (reel.isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
            label = reel.likesCount.toString(),
            contentDescription = stringResource(R.string.feed_like_cd),
            tint =
              if (reel.isLiked) MaterialTheme.colorScheme.error
              else MaterialTheme.colorScheme.onPrimary,
            onClick = { onToggleLike(reel.id) },
            testTag = "reel_like_${reel.id}",
          )
          ReelSideAction(
            icon = Icons.Outlined.ChatBubbleOutline,
            label = reel.comments.size.toString(),
            contentDescription = stringResource(R.string.feed_comment_cd),
            tint = MaterialTheme.colorScheme.onPrimary,
            onClick = { activeCommentReelId = reel.id },
            testTag = "reel_comment_${reel.id}",
          )
          ReelSideAction(
            icon = if (reel.isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
            label = if (reel.isSaved) "Saved" else "Save",
            contentDescription = stringResource(R.string.feed_save_cd),
            tint =
              if (reel.isSaved) extended.marigold else MaterialTheme.colorScheme.onPrimary,
            onClick = { onToggleSave(reel.id) },
            testTag = "reel_save_${reel.id}",
          )
          ReelSideAction(
            icon = Icons.Outlined.Share,
            label = "Share",
            contentDescription = stringResource(R.string.feed_share_cd),
            tint = MaterialTheme.colorScheme.onPrimary,
            onClick = { onShareReel(reel) },
            testTag = "reel_share_${reel.id}",
          )
        }

        // Bottom-left metadata overlay
        Column(
          modifier =
            Modifier.align(Alignment.BottomStart)
              .fillMaxWidth(0.78f)
              .windowInsetsPadding(WindowInsets.navigationBars)
              .padding(start = 16.dp, bottom = 24.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Box(
              modifier =
                Modifier.size(40.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.primary),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = initials,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary,
              )
            }

            Column(modifier = Modifier.weight(1f, fill = false)) {
              Text(
                text = reel.authorName,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary,
              )
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Outlined.LocationOn,
                  contentDescription = null,
                  tint = extended.marigold,
                  modifier = Modifier.size(13.dp),
                )
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                  text = reel.location,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                )
              }
            }

            OutlinedButton(
              onClick = { onToggleFollow(reel.id) },
              shape = RoundedCornerShape(20.dp),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)),
              modifier = Modifier.height(34.dp).testTag("reel_follow_${reel.id}"),
            ) {
              Text(
                text =
                  stringResource(
                    if (reel.isFollowing) R.string.feed_following else R.string.feed_follow
                  ),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary,
              )
            }
          }

          Text(
            text = reel.caption,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onPrimary,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
          )

          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            reel.hashtags.forEach { tag ->
              Text(
                text = tag,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = extended.marigold,
              )
            }
          }

          Surface(
            shape = CircleShape,
            color = extended.sunsetDeep.copy(alpha = 0.55f),
            border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.25f)),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.MusicNote,
                contentDescription = null,
                tint = extended.marigold,
                modifier = Modifier.size(15.dp),
              )
              Text(
                text = reel.audioTitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }

        LinearProgressIndicator(
          progress = { progress },
          color = extended.marigold,
          trackColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.25f),
          modifier =
            Modifier.align(Alignment.BottomCenter)
              .fillMaxWidth()
              .windowInsetsPadding(WindowInsets.navigationBars)
              .height(3.dp),
        )
      }
    }

    // Top Overlay Bar
    Row(
      modifier =
        Modifier.align(Alignment.TopStart)
          .fillMaxWidth()
          .windowInsetsPadding(WindowInsets.statusBars)
          .padding(horizontal = 12.dp, vertical = 10.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(
          onClick = onBack,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("reels_back_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = stringResource(R.string.cd_navigate_back),
            tint = MaterialTheme.colorScheme.onPrimary,
          )
        }
        Text(
          text = stringResource(R.string.reels_title),
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onPrimary,
        )
      }

      Surface(
        onClick = { isPlaying = !isPlaying },
        shape = CircleShape,
        color = extended.sunsetDeep.copy(alpha = 0.55f),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          Icon(
            imageVector = if (isPlaying) Icons.Outlined.Pause else Icons.Outlined.PlayArrow,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = stringResource(if (isPlaying) R.string.reels_playing else R.string.reels_paused),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onPrimary,
          )
        }
      }
    }
  }

  if (activeCommentReel != null) {
    CommentsBottomSheet(
      comments = activeCommentReel.comments,
      onDismiss = { activeCommentReelId = null },
      onSendComment = { text -> onAddComment(activeCommentReel.id, text) },
      onToggleCommentLike = { commentId ->
        onToggleCommentLike(activeCommentReel.id, commentId)
      },
    )
  }
}

@Composable
private fun ReelSideAction(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  label: String,
  contentDescription: String,
  tint: androidx.compose.ui.graphics.Color,
  onClick: () -> Unit,
  testTag: String,
) {
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    IconButton(
      onClick = onClick,
      modifier = Modifier.minimumInteractiveComponentSize().testTag(testTag),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = contentDescription,
        tint = tint,
        modifier = Modifier.size(28.dp),
      )
    }
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      fontWeight = FontWeight.SemiBold,
      color = MaterialTheme.colorScheme.onPrimary,
    )
  }
}
