package com.example.features.community

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CommunityRepository
import com.example.data.MockCommunityRepository
import com.example.models.FeedPost
import com.example.models.FeedTab
import com.example.models.PostMedia
import com.example.models.PostType
import com.example.models.ReelItem
import com.example.models.StoryItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CommunityUiState(
  val stories: List<StoryItem>,
  val allPosts: List<FeedPost>,
  val reels: List<ReelItem>,
  val selectedTab: FeedTab = FeedTab.FOR_YOU,
  val isRefreshing: Boolean = false,
) {
  val visiblePosts: List<FeedPost>
    get() =
      when (selectedTab) {
        FeedTab.FOR_YOU -> allPosts
        FeedTab.FOLLOWING -> allPosts.filter { it.isFollowingAuthor }
        FeedTab.TRENDING ->
          allPosts
            .filter { FeedTab.TRENDING in it.feedTabs || it.likesCount >= 200 }
            .sortedByDescending { it.likesCount }
      }
}

class CommunityViewModel(
  private val repository: CommunityRepository = MockCommunityRepository,
) : ViewModel() {

  private val selectedTab = MutableStateFlow(FeedTab.FOR_YOU)
  private val isRefreshing = MutableStateFlow(false)

  val uiState: StateFlow<CommunityUiState> =
    combine(
        repository.stories,
        repository.posts,
        repository.reels,
        selectedTab,
        isRefreshing,
      ) { stories, posts, reels, tab, refreshing ->
        CommunityUiState(
          stories = stories,
          allPosts = posts,
          reels = reels,
          selectedTab = tab,
          isRefreshing = refreshing,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue =
          CommunityUiState(
            stories = repository.stories.value,
            allPosts = repository.posts.value,
            reels = repository.reels.value,
          ),
      )

  fun selectTab(tab: FeedTab) {
    selectedTab.value = tab
  }

  fun refreshFeed() {
    if (isRefreshing.value) return
    viewModelScope.launch {
      isRefreshing.value = true
      delay(600)
      isRefreshing.value = false
    }
  }

  fun markStorySeen(storyId: String) = repository.markStorySeen(storyId)

  fun togglePostLike(postId: String) = repository.togglePostLike(postId)

  fun togglePostSave(postId: String) = repository.togglePostSave(postId)

  fun toggleFollowAuthor(authorHandle: String) = repository.toggleFollowAuthor(authorHandle)

  fun addCommentToPost(postId: String, authorName: String, authorHandle: String, text: String) {
    repository.addCommentToPost(postId, authorName, authorHandle, text)
  }

  fun togglePostCommentLike(postId: String, commentId: String) {
    repository.togglePostCommentLike(postId, commentId)
  }

  fun createPost(
    authorName: String,
    authorHandle: String,
    postType: PostType,
    caption: String,
    location: String,
    hashtags: List<String>,
    media: PostMedia,
  ) {
    repository.createPost(authorName, authorHandle, postType, caption, location, hashtags, media)
    selectedTab.value = FeedTab.FOR_YOU
  }

  fun toggleReelLike(reelId: String) = repository.toggleReelLike(reelId)

  fun toggleReelSave(reelId: String) = repository.toggleReelSave(reelId)

  fun toggleReelFollow(reelId: String) = repository.toggleReelFollow(reelId)

  fun addCommentToReel(reelId: String, authorName: String, authorHandle: String, text: String) {
    repository.addCommentToReel(reelId, authorName, authorHandle, text)
  }

  fun toggleReelCommentLike(reelId: String, commentId: String) {
    repository.toggleReelCommentLike(reelId, commentId)
  }
}
