package com.example.data

import com.example.models.SellerAnalyticsPoint
import com.example.models.SellerCategory
import com.example.models.SellerInquiry
import com.example.models.SellerNotification
import com.example.models.SellerOffer
import com.example.models.SellerProduct
import com.example.models.SellerProfile
import kotlinx.coroutines.flow.StateFlow

interface SellerRepository {
  val sellerProfile: StateFlow<SellerProfile?>
  val products: StateFlow<List<SellerProduct>>
  val offers: StateFlow<List<SellerOffer>>
  val inquiries: StateFlow<List<SellerInquiry>>
  val analytics: StateFlow<List<SellerAnalyticsPoint>>
  val sellerNotifications: StateFlow<List<SellerNotification>>

  fun registerOrUpdateSeller(profile: SellerProfile)

  fun activateDemoStore()

  fun addOrUpdateProduct(
    id: String?,
    name: String,
    category: SellerCategory,
    priceInr: Int,
    stock: Int,
    description: String,
    imageUri: String?,
    imageDrawable: Int,
  )

  fun deleteProduct(productId: String)

  fun createOffer(title: String, code: String, discountPercent: Int, validUntil: String)

  fun toggleOfferActive(offerId: String)

  fun deleteOffer(offerId: String)

  fun markInquiryRead(inquiryId: String)

  fun sendChatReply(inquiryId: String, text: String)

  fun markSellerNotificationRead(notificationId: String)

  fun markAllSellerNotificationsRead()
}
