package com.example.data

import com.example.R
import com.example.models.CommentItem
import com.example.models.FeedPost
import com.example.models.FeedTab
import com.example.models.PostMedia
import com.example.models.PostType
import com.example.models.ReelItem
import com.example.models.StoryItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

object MockCommunityRepository : CommunityRepository {

  private val initialStories =
    listOf(
      StoryItem(
        id = "story_you",
        userName = "Your Story",
        village = "Fontainhas, Panaji",
        avatarInitials = "MF",
        isYourStory = true,
        hasUnseen = false,
        highlightTitle = "Share your Goan moment",
        highlightCaption = "Post a kitchen aroma, village walk, or craft clip.",
        drawableRes = R.drawable.img_onboard_discover_1795513749413,
      ),
      StoryItem(
        id = "story_lorna",
        userName = "Chef Lorna",
        village = "Mapusa",
        avatarInitials = "CL",
        hasUnseen = true,
        highlightTitle = "7-Layer Bebinca Out of the Oven",
        highlightCaption = "Baked slow over coconut husk embers for Sunday tea.",
        drawableRes = R.drawable.img_onboard_local_1795513750878,
      ),
      StoryItem(
        id = "story_carlos",
        userName = "Carlos Dias",
        village = "Siolim",
        avatarInitials = "CD",
        hasUnseen = true,
        highlightTitle = "Ghumot Rehearsal at Dusk",
        highlightCaption = "Warming up traditional percussion for the parish feast.",
        drawableRes = R.drawable.img_onboard_culture_1795513749376,
      ),
      StoryItem(
        id = "story_anita",
        userName = "Anita",
        village = "Margao",
        avatarInitials = "AN",
        hasUnseen = true,
        highlightTitle = "Kunbi Loom Morning",
        highlightCaption = "Fresh crimson & ivory threads stretched before sunrise.",
        drawableRes = R.drawable.img_onboard_discover_1795513749413,
      ),
      StoryItem(
        id = "story_maria",
        userName = "Maria",
        village = "Panaji",
        avatarInitials = "MF",
        hasUnseen = false,
        highlightTitle = "Mandovi Sunset Ferry",
        highlightCaption = "Golden hour breeze crossing from Betim to Panaji.",
        drawableRes = R.drawable.img_splash_sunset_1795513749378,
      ),
    )

  private val initialPosts =
    listOf(
      FeedPost(
        id = "feed_1",
        authorName = "Chef Lorna",
        authorHandle = "@chef.lorna",
        isVerified = true,
        location = "Mapusa Market, North Goa",
        postType = PostType.RECIPE,
        feedTabs = setOf(FeedTab.FOR_YOU, FeedTab.FOLLOWING, FeedTab.TRENDING),
        mediaList =
          listOf(
            PostMedia(
              id = "m_1a",
              drawableRes = R.drawable.img_onboard_local_1795513750878,
              label = "Clay-pot curry & spices",
            ),
            PostMedia(
              id = "m_1b",
              drawableRes = R.drawable.img_onboard_discover_1795513749413,
              label = "Morning spice bazaar",
            ),
            PostMedia(
              id = "m_1c",
              drawableRes = R.drawable.img_onboard_culture_1795513749376,
              label = "Serving in brass & clay",
            ),
          ),
        caption =
          "Sunday Goan Fish Curry Rice tastes brightest when you roast coriander seeds lightly and grind fresh grated coconut with tangy kokum petals.",
        hashtags = listOf("#GoanFishCurry", "#XittKodi", "#GoanKitchen", "#Mapusa"),
        timeAgo = "45m ago",
        likesCount = 248,
        isLiked = false,
        isSaved = true,
        isFollowingAuthor = true,
        comments =
          listOf(
            CommentItem(
              id = "c_1",
              authorName = "Maria Fernandes",
              authorHandle = "@maria.panaji",
              text = "The aroma of roasted coriander and kokum is unbeatable!",
              timeAgo = "20m ago",
              likesCount = 9,
            ),
            CommentItem(
              id = "c_2",
              authorName = "Carlos Dias",
              authorHandle = "@carlos.siolim",
              text = "Saving this for our family lunch this weekend.",
              timeAgo = "12m ago",
              likesCount = 4,
            ),
          ),
      ),
      FeedPost(
        id = "feed_2",
        authorName = "Carlos Dias",
        authorHandle = "@carlos.siolim",
        isVerified = true,
        location = "Fontainhas, Panaji",
        postType = PostType.PHOTO,
        feedTabs = setOf(FeedTab.FOR_YOU, FeedTab.TRENDING),
        mediaList =
          listOf(
            PostMedia(
              id = "m_2a",
              drawableRes = R.drawable.img_onboard_discover_1795513749413,
              label = "Fontainhas terracotta lanes",
            ),
            PostMedia(
              id = "m_2b",
              drawableRes = R.drawable.img_splash_sunset_1795513749378,
              label = "Balcao sunset glow",
            ),
          ),
        caption =
          "Early morning quiet along Fontainhas before the scooters wake up — ochre facades, teal wooden shutters, and fresh poee from the corner baker.",
        hashtags = listOf("#Fontainhas", "#GoanHeritage", "#Susegad", "#Panaji"),
        timeAgo = "3h ago",
        likesCount = 319,
        isLiked = true,
        isSaved = false,
        isFollowingAuthor = false,
        comments =
          listOf(
            CommentItem(
              id = "c_3",
              authorName = "Anita",
              authorHandle = "@anita.margao",
              text = "Nothing beats hot poee straight from the wood-fired oven!",
              timeAgo = "1h ago",
              likesCount = 14,
            )
          ),
      ),
      FeedPost(
        id = "feed_3",
        authorName = "Anita",
        authorHandle = "@anita.margao",
        isVerified = true,
        location = "Margao, South Goa",
        postType = PostType.VIDEO,
        feedTabs = setOf(FeedTab.FOR_YOU, FeedTab.FOLLOWING, FeedTab.TRENDING),
        mediaList =
          listOf(
            PostMedia(
              id = "m_3a",
              drawableRes = R.drawable.img_onboard_culture_1795513749376,
              label = "Shigmo percussion & lamps",
            ),
            PostMedia(
              id = "m_3b",
              drawableRes = R.drawable.img_onboard_local_1795513750878,
              label = "Kunbi handloom weaving",
            ),
            PostMedia(
              id = "m_3c",
              drawableRes = R.drawable.img_onboard_discover_1795513749413,
              label = "Village square gathering",
            ),
          ),
        caption =
          "Behind the scenes with our Margao women's weaving & Fugdi folk group preparing marigold garlands and handwoven Kunbi sarees for the cultural showcase.",
        hashtags = listOf("#KunbiSaree", "#SupportLocalGoa", "#Fugdi", "#SouthGoa"),
        timeAgo = "6h ago",
        likesCount = 186,
        isLiked = false,
        isSaved = false,
        isFollowingAuthor = true,
        comments = emptyList(),
      ),
    )

  private val initialReels =
    listOf(
      ReelItem(
        id = "reel_1",
        authorName = "Carlos Dias",
        authorHandle = "@carlos.siolim",
        location = "Siolim, Bardez",
        caption =
          "Evening ghumot beats & kopel garlands getting ready for Sao Joao along the Chapora riverfront.",
        hashtags = listOf("#SaoJoao", "#Ghumot", "#GoanMusic", "#VivaGoa"),
        audioTitle = "Konkani Mando · Traditional Ghumot & Guitar",
        drawableRes = R.drawable.img_onboard_culture_1795513749376,
        likesCount = 842,
        isLiked = false,
        isSaved = true,
        isFollowing = false,
        comments =
          listOf(
            CommentItem(
              id = "rc_1",
              authorName = "Maria Fernandes",
              authorHandle = "@maria.panaji",
              text = "The rhythm gives instant monsoon chills! Viva Sao Joao!",
              timeAgo = "35m ago",
              likesCount = 18,
            )
          ),
      ),
      ReelItem(
        id = "reel_2",
        authorName = "Chef Lorna",
        authorHandle = "@chef.lorna",
        location = "Panaji Kitchen",
        caption =
          "Caramelizing coconut jaggery and layering 7 golden sheets of traditional Goan Bebinca.",
        hashtags = listOf("#Bebinca", "#GoanSweets", "#HeritageRecipe"),
        audioTitle = "Susegad Afternoon · Acoustic Konkani Strings",
        drawableRes = R.drawable.img_onboard_local_1795513750878,
        likesCount = 1120,
        isLiked = true,
        isSaved = false,
        isFollowing = true,
        comments =
          listOf(
            CommentItem(
              id = "rc_2",
              authorName = "Anita",
              authorHandle = "@anita.margao",
              text = "That glossy ghee finish on every layer is pure art.",
              timeAgo = "2h ago",
              likesCount = 21,
            )
          ),
      ),
      ReelItem(
        id = "reel_3",
        authorName = "Maria Fernandes",
        authorHandle = "@maria.panaji",
        location = "Miramar & Fontainhas",
        caption =
          "Golden hour sunset reflections from the heritage balcao as fishing boats return home.",
        hashtags = listOf("#GoaSunset", "#Fontainhas", "#BalcaoStories"),
        audioTitle = "Mandovi Breeze · Folk Violin Solo",
        drawableRes = R.drawable.img_splash_sunset_1795513749378,
        likesCount = 675,
        isLiked = false,
        isSaved = false,
        isFollowing = true,
        comments = emptyList(),
      ),
    )

  private val _stories = MutableStateFlow(initialStories)
  override val stories: StateFlow<List<StoryItem>> = _stories.asStateFlow()

  private val _posts = MutableStateFlow(initialPosts)
  override val posts: StateFlow<List<FeedPost>> = _posts.asStateFlow()

  private val _reels = MutableStateFlow(initialReels)
  override val reels: StateFlow<List<ReelItem>> = _reels.asStateFlow()

  override fun markStorySeen(storyId: String) {
    _stories.update { list ->
      list.map { if (it.id == storyId) it.copy(hasUnseen = false) else it }
    }
  }

  override fun togglePostLike(postId: String) {
    _posts.update { list ->
      list.map { post ->
        if (post.id == postId) {
          val liked = !post.isLiked
          post.copy(
            isLiked = liked,
            likesCount = (post.likesCount + if (liked) 1 else -1).coerceAtLeast(0),
          )
        } else {
          post
        }
      }
    }
  }

  override fun togglePostSave(postId: String) {
    _posts.update { list ->
      list.map { post -> if (post.id == postId) post.copy(isSaved = !post.isSaved) else post }
    }
  }

  override fun toggleFollowAuthor(authorHandle: String) {
    _posts.update { list ->
      list.map { post ->
        if (post.authorHandle == authorHandle) {
          post.copy(isFollowingAuthor = !post.isFollowingAuthor)
        } else {
          post
        }
      }
    }
  }

  override fun addCommentToPost(
    postId: String,
    authorName: String,
    authorHandle: String,
    text: String,
  ) {
    val clean = text.trim()
    if (clean.isEmpty()) return
    val newComment =
      CommentItem(
        id = "c_${UUID.randomUUID()}",
        authorName = authorName,
        authorHandle = authorHandle,
        text = clean,
        timeAgo = "Just now",
        likesCount = 0,
      )
    _posts.update { list ->
      list.map { post ->
        if (post.id == postId) post.copy(comments = post.comments + newComment) else post
      }
    }
  }

  override fun togglePostCommentLike(postId: String, commentId: String) {
    _posts.update { list ->
      list.map { post ->
        if (post.id == postId) {
          post.copy(
            comments =
              post.comments.map { comment ->
                if (comment.id == commentId) {
                  val liked = !comment.isLiked
                  comment.copy(
                    isLiked = liked,
                    likesCount = (comment.likesCount + if (liked) 1 else -1).coerceAtLeast(0),
                  )
                } else {
                  comment
                }
              }
          )
        } else {
          post
        }
      }
    }
  }

  override fun createPost(
    authorName: String,
    authorHandle: String,
    postType: PostType,
    caption: String,
    location: String,
    hashtags: List<String>,
    media: PostMedia,
  ): FeedPost {
    val newPost =
      FeedPost(
        id = "feed_${UUID.randomUUID()}",
        authorName = authorName,
        authorHandle = authorHandle,
        isVerified = true,
        location = location.ifBlank { "Panaji, Goa" },
        postType = postType,
        feedTabs = setOf(FeedTab.FOR_YOU, FeedTab.FOLLOWING, FeedTab.TRENDING),
        mediaList = listOf(media),
        caption = caption.trim(),
        hashtags = hashtags,
        timeAgo = "Just now",
        likesCount = 1,
        isLiked = true,
        isSaved = false,
        isFollowingAuthor = true,
        comments = emptyList(),
      )
    _posts.update { current -> listOf(newPost) + current }
    return newPost
  }

  override fun toggleReelLike(reelId: String) {
    _reels.update { list ->
      list.map { reel ->
        if (reel.id == reelId) {
          val liked = !reel.isLiked
          reel.copy(
            isLiked = liked,
            likesCount = (reel.likesCount + if (liked) 1 else -1).coerceAtLeast(0),
          )
        } else {
          reel
        }
      }
    }
  }

  override fun toggleReelSave(reelId: String) {
    _reels.update { list ->
      list.map { reel -> if (reel.id == reelId) reel.copy(isSaved = !reel.isSaved) else reel }
    }
  }

  override fun toggleReelFollow(reelId: String) {
    _reels.update { list ->
      list.map { reel ->
        if (reel.id == reelId) reel.copy(isFollowing = !reel.isFollowing) else reel
      }
    }
  }

  override fun addCommentToReel(
    reelId: String,
    authorName: String,
    authorHandle: String,
    text: String,
  ) {
    val clean = text.trim()
    if (clean.isEmpty()) return
    val newComment =
      CommentItem(
        id = "rc_${UUID.randomUUID()}",
        authorName = authorName,
        authorHandle = authorHandle,
        text = clean,
        timeAgo = "Just now",
        likesCount = 0,
      )
    _reels.update { list ->
      list.map { reel ->
        if (reel.id == reelId) reel.copy(comments = reel.comments + newComment) else reel
      }
    }
  }

  override fun toggleReelCommentLike(reelId: String, commentId: String) {
    _reels.update { list ->
      list.map { reel ->
        if (reel.id == reelId) {
          reel.copy(
            comments =
              reel.comments.map { comment ->
                if (comment.id == commentId) {
                  val liked = !comment.isLiked
                  comment.copy(
                    isLiked = liked,
                    likesCount = (comment.likesCount + if (liked) 1 else -1).coerceAtLeast(0),
                  )
                } else {
                  comment
                }
              }
          )
        } else {
          reel
        }
      }
    }
  }
}
