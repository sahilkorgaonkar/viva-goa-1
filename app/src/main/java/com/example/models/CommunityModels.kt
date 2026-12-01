package com.example.models

import androidx.annotation.DrawableRes

enum class PostType(val label: String) {
  PHOTO("Photo"),
  VIDEO("Video"),
  REEL("Reel"),
  RECIPE("Recipe"),
}

enum class FeedTab(val label: String) {
  FOR_YOU("For You"),
  FOLLOWING("Following"),
  TRENDING("Trending"),
}

data class StoryItem(
  val id: String,
  val userName: String,
  val village: String,
  val avatarInitials: String,
  val isYourStory: Boolean = false,
  val hasUnseen: Boolean = true,
  val highlightTitle: String,
  val highlightCaption: String,
  @DrawableRes val drawableRes: Int? = null,
)

data class PostMedia(
  val id: String,
  val imageUrl: String? = null,
  @DrawableRes val drawableRes: Int? = null,
  val localUriString: String? = null,
  val label: String = "",
)

data class CommentItem(
  val id: String,
  val authorName: String,
  val authorHandle: String,
  val text: String,
  val timeAgo: String,
  val likesCount: Int = 0,
  val isLiked: Boolean = false,
)

data class FeedPost(
  val id: String,
  val authorName: String,
  val authorHandle: String,
  val isVerified: Boolean = true,
  val location: String,
  val postType: PostType,
  val feedTabs: Set<FeedTab>,
  val mediaList: List<PostMedia>,
  val caption: String,
  val hashtags: List<String>,
  val timeAgo: String,
  val likesCount: Int,
  val isLiked: Boolean = false,
  val isSaved: Boolean = false,
  val isFollowingAuthor: Boolean = false,
  val comments: List<CommentItem> = emptyList(),
)

data class ReelItem(
  val id: String,
  val authorName: String,
  val authorHandle: String,
  val location: String,
  val caption: String,
  val hashtags: List<String>,
  val audioTitle: String,
  @DrawableRes val drawableRes: Int? = null,
  val likesCount: Int,
  val isLiked: Boolean = false,
  val isSaved: Boolean = false,
  val isFollowing: Boolean = false,
  val comments: List<CommentItem> = emptyList(),
)
