package com.example.features.seller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.MockSellerRepository
import com.example.data.SellerRepository
import com.example.models.SellerAnalyticsPoint
import com.example.models.SellerCategory
import com.example.models.SellerInquiry
import com.example.models.SellerNotification
import com.example.models.SellerOffer
import com.example.models.SellerProduct
import com.example.models.SellerProfile
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class SellerUiState(
  val profile: SellerProfile? = null,
  val products: List<SellerProduct> = emptyList(),
  val offers: List<SellerOffer> = emptyList(),
  val inquiries: List<SellerInquiry> = emptyList(),
  val analytics: List<SellerAnalyticsPoint> = emptyList(),
  val notifications: List<SellerNotification> = emptyList(),
) {
  val totalViews: Int
    get() = profile?.totalViews ?: analytics.sumOf { it.views }

  val totalInquiriesCount: Int
    get() = analytics.sumOf { it.inquiries }

  val unreadInquiryCount: Int
    get() = inquiries.sumOf { it.unreadCount }

  val unreadNotificationCount: Int
    get() = notifications.count { !it.isRead }
}

class SellerViewModel(
  private val repository: SellerRepository = MockSellerRepository,
) : ViewModel() {

  val uiState: StateFlow<SellerUiState> =
    combine(
        repository.sellerProfile,
        repository.products,
        repository.offers,
        repository.inquiries,
        repository.analytics,
        repository.sellerNotifications,
      ) { values ->
        @Suppress("UNCHECKED_CAST")
        SellerUiState(
          profile = values[0] as SellerProfile?,
          products = values[1] as List<SellerProduct>,
          offers = values[2] as List<SellerOffer>,
          inquiries = values[3] as List<SellerInquiry>,
          analytics = values[4] as List<SellerAnalyticsPoint>,
          notifications = values[5] as List<SellerNotification>,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue =
          SellerUiState(
            profile = repository.sellerProfile.value,
            products = repository.products.value,
            offers = repository.offers.value,
            inquiries = repository.inquiries.value,
            analytics = repository.analytics.value,
            notifications = repository.sellerNotifications.value,
          ),
      )

  fun registerOrUpdateSeller(profile: SellerProfile) = repository.registerOrUpdateSeller(profile)

  fun activateDemoStore() = repository.activateDemoStore()

  fun addOrUpdateProduct(
    id: String?,
    name: String,
    category: SellerCategory,
    priceInr: Int,
    stock: Int,
    description: String,
    imageUri: String?,
    imageDrawable: Int,
  ) =
    repository.addOrUpdateProduct(
      id = id,
      name = name,
      category = category,
      priceInr = priceInr,
      stock = stock,
      description = description,
      imageUri = imageUri,
      imageDrawable = imageDrawable,
    )

  fun deleteProduct(productId: String) = repository.deleteProduct(productId)

  fun createOffer(title: String, code: String, discountPercent: Int, validUntil: String) =
    repository.createOffer(title, code, discountPercent, validUntil)

  fun toggleOfferActive(offerId: String) = repository.toggleOfferActive(offerId)

  fun deleteOffer(offerId: String) = repository.deleteOffer(offerId)

  fun markInquiryRead(inquiryId: String) = repository.markInquiryRead(inquiryId)

  fun sendChatReply(inquiryId: String, text: String) = repository.sendChatReply(inquiryId, text)

  fun markSellerNotificationRead(notificationId: String) =
    repository.markSellerNotificationRead(notificationId)

  fun markAllSellerNotificationsRead() = repository.markAllSellerNotificationsRead()
}
