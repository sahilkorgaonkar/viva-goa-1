package com.example.models

import androidx.annotation.DrawableRes
import com.example.R

enum class SellerCategory(val label: String) {
  HOME_KITCHEN("Home Kitchen"),
  HANDICRAFTS("Handicrafts & Pottery"),
  SWEETS_BAKERY("Sweets & Bakery"),
  TEXTILES("Textiles & Kunbi"),
  SPICES_FENI("Spices & Preserves"),
}

data class SellerProfile(
  val businessName: String,
  val category: SellerCategory,
  val address: String,
  val phone: String,
  val hours: String,
  val logoUri: String? = null,
  @DrawableRes val logoPresetDrawable: Int = R.drawable.img_onboard_local_1795513750878,
  val totalViews: Int = 1420,
)

data class SellerProduct(
  val id: String,
  val name: String,
  val category: SellerCategory,
  val priceInr: Int,
  val stock: Int,
  val description: String,
  val imageUri: String? = null,
  @DrawableRes val imageDrawable: Int = R.drawable.img_onboard_local_1795513750878,
)

data class SellerOffer(
  val id: String,
  val title: String,
  val code: String,
  val discountPercent: Int,
  val validUntil: String,
  val isActive: Boolean = true,
)

data class SellerChatMessage(
  val id: String,
  val text: String,
  val isFromSeller: Boolean,
  val timeLabel: String,
)

data class SellerInquiry(
  val id: String,
  val customerName: String,
  val productName: String,
  val unreadCount: Int,
  val messages: List<SellerChatMessage>,
) {
  val lastMessage: String
    get() = messages.lastOrNull()?.text.orEmpty()

  val lastTimeLabel: String
    get() = messages.lastOrNull()?.timeLabel.orEmpty()
}

data class SellerAnalyticsPoint(
  val dayLabel: String,
  val views: Int,
  val inquiries: Int,
)

data class SellerNotification(
  val id: String,
  val title: String,
  val message: String,
  val timeAgo: String,
  val isRead: Boolean,
)
