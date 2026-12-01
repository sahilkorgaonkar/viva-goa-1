package com.example.data

import com.example.models.FeedPost
import com.example.models.PostMedia
import com.example.models.PostType
import com.example.models.ReelItem
import com.example.models.StoryItem
import kotlinx.coroutines.flow.StateFlow

interface CommunityRepository {
  val stories: StateFlow<List<StoryItem>>
  val posts: StateFlow<List<FeedPost>>
  val reels: StateFlow<List<ReelItem>>

  fun markStorySeen(storyId: String)

  fun togglePostLike(postId: String)

  fun togglePostSave(postId: String)

  fun toggleFollowAuthor(authorHandle: String)

  fun addCommentToPost(postId: String, authorName: String, authorHandle: String, text: String)

  fun togglePostCommentLike(postId: String, commentId: String)

  fun createPost(
    authorName: String,
    authorHandle: String,
    postType: PostType,
    caption: String,
    location: String,
    hashtags: List<String>,
    media: PostMedia,
  ): FeedPost

  fun toggleReelLike(reelId: String)

  fun toggleReelSave(reelId: String)

  fun toggleReelFollow(reelId: String)

  fun addCommentToReel(reelId: String, authorName: String, authorHandle: String, text: String)

  fun toggleReelCommentLike(reelId: String, commentId: String)
}
