package com.example.features.user

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Museum
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.RateReview
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.EmptyState
import com.example.core.widgets.ItemBadgeTone
import com.example.core.widgets.ItemCard
import com.example.core.widgets.ItemCardSkeleton
import com.example.core.widgets.ReviewTile
import com.example.core.widgets.ReviewTileSkeleton
import com.example.core.widgets.SectionHeader
import com.example.models.ProfileAvatarStyle
import com.example.models.UserPostItem
import com.example.models.UserProfile
import com.example.ui.theme.VivaGoaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
  uiState: UserUiState,
  onRefresh: () -> Unit,
  onEditProfile: () -> Unit,
  onOpenSettings: () -> Unit,
  onToggleSavedItem: (String) -> Unit,
  onRestoreSampleSaved: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  var selectedTabIndex by remember { mutableIntStateOf(0) }
  val tabs =
    listOf(
      stringResource(R.string.profile_tab_posts),
      stringResource(R.string.profile_tab_saved),
      stringResource(R.string.profile_tab_reviews),
    )

  PullToRefreshBox(
    isRefreshing = uiState.isRefreshingProfile,
    onRefresh = onRefresh,
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
  ) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
      LazyColumn(
        modifier = Modifier.widthIn(max = 600.dp).fillMaxSize(),
        contentPadding = PaddingValues(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        item {
          ProfileHeaderCard(
            profile = uiState.profile,
            onEditProfile = onEditProfile,
            onOpenSettings = onOpenSettings,
          )
        }

        item {
          TabRow(
            selectedTabIndex = selectedTabIndex,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
            indicator = { tabPositions ->
              TabRowDefaults.SecondaryIndicator(
                modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                color = MaterialTheme.colorScheme.primary,
              )
            },
          ) {
            tabs.forEachIndexed { index, title ->
              Tab(
                selected = selectedTabIndex == index,
                onClick = { selectedTabIndex = index },
                text = {
                  Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Medium,
                  )
                },
                modifier = Modifier.testTag("profile_tab_${title.lowercase()}"),
              )
            }
          }
        }

        if (uiState.isRefreshingProfile) {
          items(2) {
            if (selectedTabIndex == 2) {
              ReviewTileSkeleton(modifier = Modifier.padding(horizontal = 16.dp))
            } else {
              ItemCardSkeleton(modifier = Modifier.padding(horizontal = 16.dp))
            }
          }
        } else {
          when (selectedTabIndex) {
            0 -> {
              if (uiState.posts.isEmpty()) {
                item {
                  EmptyState(
                    icon = Icons.Outlined.Edit,
                    title = stringResource(R.string.profile_empty_posts),
                    subtitle = stringResource(R.string.empty_default_subtitle),
                  )
                }
              } else {
                items(items = uiState.posts, key = { it.id }) { post ->
                  UserPostSummaryCard(
                    post = post,
                    modifier = Modifier.padding(horizontal = 16.dp),
                  )
                }
              }
            }

            1 -> {
              val grouped = uiState.savedGroupedByModule
              if (grouped.isEmpty()) {
                item {
                  EmptyState(
                    icon = Icons.Outlined.BookmarkBorder,
                    title = stringResource(R.string.profile_empty_saved),
                    subtitle = stringResource(R.string.profile_empty_saved_sub),
                    actionLabel = "Restore Sample Saved",
                    onActionClick = onRestoreSampleSaved,
                    modifier = Modifier.padding(horizontal = 16.dp),
                  )
                }
              } else {
                grouped.forEach { (moduleName, savedList) ->
                  item(key = "header_$moduleName") {
                    SectionHeader(
                      title = moduleName,
                      subtitle = "${savedList.size} saved",
                      modifier = Modifier.padding(top = 4.dp),
                    )
                  }
                  items(items = savedList, key = { it.id }) { saved ->
                    val icon =
                      when (saved.module) {
                        "Food" -> Icons.Outlined.Restaurant
                        "Culture" -> Icons.Outlined.Museum
                        "Handicrafts" -> Icons.Outlined.Palette
                        else -> Icons.Outlined.Celebration
                      }
                    val tone =
                      when (saved.module) {
                        "Food" -> ItemBadgeTone.TEAL
                        "Handicrafts" -> ItemBadgeTone.MARIGOLD
                        else -> ItemBadgeTone.PRIMARY
                      }
                    ItemCard(
                      title = saved.title,
                      subtitle = saved.subtitle,
                      onClick = {},
                      fallbackIcon = icon,
                      location = saved.location,
                      badgeText = saved.module,
                      badgeTone = tone,
                      priceText = saved.priceText,
                      rating = saved.rating,
                      isFavourite = true,
                      onToggleFavourite = { onToggleSavedItem(saved.id) },
                      modifier = Modifier.padding(horizontal = 16.dp),
                      testTag = "profile_saved_${saved.id}",
                    )
                  }
                }
              }
            }

            else -> {
              if (uiState.reviews.isEmpty()) {
                item {
                  EmptyState(
                    icon = Icons.Outlined.RateReview,
                    title = stringResource(R.string.profile_empty_reviews),
                    subtitle = stringResource(R.string.empty_default_subtitle),
                  )
                }
              } else {
                items(items = uiState.reviews, key = { it.id }) { review ->
                  ReviewTile(
                    authorName = review.targetName,
                    dateLabel = "${review.module} · ${review.dateLabel}",
                    rating = review.rating,
                    comment = review.comment,
                    tagLabel = review.module,
                    modifier = Modifier.padding(horizontal = 16.dp),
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

@Composable
private fun ProfileHeaderCard(
  profile: UserProfile,
  onEditProfile: () -> Unit,
  onOpenSettings: () -> Unit,
) {
  val extended = VivaGoaTheme.extendedColors
  val (avatarBg, avatarFg) =
    when (profile.avatarStyle) {
      ProfileAvatarStyle.TERRACOTTA ->
        MaterialTheme.colorScheme.primary to MaterialTheme.colorScheme.onPrimary
      ProfileAvatarStyle.TEAL -> extended.teal to MaterialTheme.colorScheme.onSecondary
      ProfileAvatarStyle.MARIGOLD -> extended.marigold to MaterialTheme.colorScheme.onTertiary
    }

  val initials =
    profile.name
      .trim()
      .split(" ")
      .filter { it.isNotBlank() }
      .take(2)
      .joinToString("") { it.first().uppercaseChar().toString() }
      .ifBlank { "VG" }

  Surface(
    modifier =
      Modifier.fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 8.dp)
        .shadow(
          elevation = 5.dp,
          shape = MaterialTheme.shapes.large,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        ),
    shape = MaterialTheme.shapes.large,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(0.75.dp, extended.subtleBorder),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(18.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Box(
        modifier = Modifier.size(82.dp).clip(CircleShape).background(avatarBg),
        contentAlignment = Alignment.Center,
      ) {
        Text(
          text = initials,
          style = MaterialTheme.typography.headlineMedium,
          fontWeight = FontWeight.Bold,
          color = avatarFg,
        )
      }

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Text(
          text = profile.name,
          style = MaterialTheme.typography.headlineSmall,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
        )
        if (profile.isVerifiedLocal) {
          Icon(
            imageVector = Icons.Outlined.Verified,
            contentDescription = "Verified Goan Local",
            tint = extended.teal,
            modifier = Modifier.size(18.dp),
          )
        }
      }

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Text(
          text = profile.handle,
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
        )
        Text(
          text = "·",
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Icon(
          imageVector = Icons.Outlined.LocationOn,
          contentDescription = null,
          tint = extended.teal,
          modifier = Modifier.size(15.dp),
        )
        Text(
          text = profile.village,
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }

      if (profile.bio.isNotBlank()) {
        Text(
          text = profile.bio,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )
      }

      Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
          horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
          ProfileStatColumn(
            count = profile.postsCount.toString(),
            label = stringResource(R.string.profile_posts),
          )
          ProfileStatColumn(
            count = profile.followersCount.toString(),
            label = stringResource(R.string.profile_followers),
          )
          ProfileStatColumn(
            count = profile.followingCount.toString(),
            label = stringResource(R.string.profile_following),
          )
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Button(
          onClick = onEditProfile,
          shape = RoundedCornerShape(24.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primary,
              contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
          modifier = Modifier.weight(1f).height(48.dp).testTag("profile_edit_button"),
        ) {
          Icon(
            imageVector = Icons.Outlined.Edit,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = stringResource(R.string.profile_edit),
            style = MaterialTheme.typography.labelLarge,
          )
        }

        OutlinedButton(
          onClick = onOpenSettings,
          shape = RoundedCornerShape(24.dp),
          border = BorderStroke(1.dp, extended.subtleBorder),
          modifier =
            Modifier.minimumInteractiveComponentSize()
              .height(48.dp)
              .testTag("profile_settings_button"),
        ) {
          Icon(
            imageVector = Icons.Outlined.Settings,
            contentDescription = stringResource(R.string.profile_settings_cd),
            tint = MaterialTheme.colorScheme.onSurface,
          )
        }
      }
    }
  }
}

@Composable
private fun ProfileStatColumn(count: String, label: String) {
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Text(
      text = count,
      style = MaterialTheme.typography.titleMedium,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onSurface,
    )
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}

@Composable
private fun UserPostSummaryCard(post: UserPostItem, modifier: Modifier = Modifier) {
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
        Surface(
          shape = CircleShape,
          color = extended.marigoldContainer,
        ) {
          Text(
            text = post.category,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = extended.onMarigoldContainer,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }
        Text(
          text = post.timeAgo,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }

      Text(
        text = post.title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
      )

      Text(
        text = post.caption,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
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
            text = post.location,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }

        Row(
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Outlined.FavoriteBorder,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(15.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = post.likesCount.toString(),
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Outlined.ChatBubbleOutline,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(15.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = post.commentsCount.toString(),
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }
  }
}
