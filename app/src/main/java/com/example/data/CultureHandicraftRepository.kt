package com.example.data

import com.example.models.CommunityStory
import com.example.models.CultureItem
import com.example.models.HandicraftItem
import kotlinx.coroutines.flow.StateFlow

interface CultureHandicraftRepository {
  val cultureItems: StateFlow<List<CultureItem>>
  val communityStories: StateFlow<List<CommunityStory>>
  val handicraftItems: StateFlow<List<HandicraftItem>>

  fun toggleCultureSaved(cultureId: String)

  fun addCultureReview(cultureId: String, authorName: String, rating: Double, comment: String)

  fun addCommunityStory(title: String, authorName: String, village: String, body: String, tag: String)

  fun toggleHandicraftSaved(craftId: String)

  fun addHandicraftReview(craftId: String, authorName: String, rating: Double, comment: String)
}
