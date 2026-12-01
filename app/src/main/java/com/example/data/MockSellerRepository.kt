package com.example.data

import com.example.R
import com.example.models.SellerAnalyticsPoint
import com.example.models.SellerCategory
import com.example.models.SellerChatMessage
import com.example.models.SellerInquiry
import com.example.models.SellerNotification
import com.example.models.SellerOffer
import com.example.models.SellerProduct
import com.example.models.SellerProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object MockSellerRepository : SellerRepository {

  private val _sellerProfile = MutableStateFlow<SellerProfile?>(null)

  private val _products =
    MutableStateFlow(
      listOf(
        SellerProduct(
          id = "sp_1",
          name = "Clay-Oven Seven-Layer Bebinca",
          category = SellerCategory.SWEETS_BAKERY,
          priceInr = 360,
          stock = 14,
          description =
            "Slow-baked over coconut husk embers with fresh coconut milk, pure ghee, nutmeg, and jaggery.",
          imageDrawable = R.drawable.img_onboard_local_1795513750878,
        ),
        SellerProduct(
          id = "sp_2",
          name = "Bicholim Red Clay Curry Pot (Kunn'nhem)",
          category = SellerCategory.HANDICRAFTS,
          priceInr = 420,
          stock = 9,
          description =
            "Hand-thrown mineral terracotta curry pot seasoned for slow-simmered Goan fish curry.",
          imageDrawable = R.drawable.img_onboard_culture_1795513749376,
        ),
        SellerProduct(
          id = "sp_3",
          name = "Roasted Goan Xacuti Spice Masala (250g)",
          category = SellerCategory.SPICES_FENI,
          priceInr = 210,
          stock = 28,
          description =
            "Stone-ground 14-spice Goan Xacuti blend with roasted coriander, star anise, and kokum.",
          imageDrawable = R.drawable.img_splash_sunset_1795513749378,
        ),
        SellerProduct(
          id = "sp_4",
          name = "Handwoven Kunbi Cotton Stole",
          category = SellerCategory.TEXTILES,
          priceInr = 950,
          stock = 6,
          description =
            "Traditional checked terracotta & ivory handloom stole crafted in Aldona.",
          imageDrawable = R.drawable.img_onboard_discover_1795513749413,
        ),
      )
    )

  private val _offers =
    MutableStateFlow(
      listOf(
        SellerOffer(
          id = "off_1",
          title = "Shigmo Community Weekend",
          code = "SHIGMO15",
          discountPercent = 15,
          validUntil = "31 Mar 2027",
          isActive = true,
        ),
        SellerOffer(
          id = "off_2",
          title = "Local Kitchen Combo Deal",
          code = "GOA10",
          discountPercent = 10,
          validUntil = "15 Apr 2027",
          isActive = true,
        ),
      )
    )

  private val _inquiries =
    MutableStateFlow(
      listOf(
        SellerInquiry(
          id = "inq_1",
          customerName = "Meera Sawant",
          productName = "Clay-Oven Seven-Layer Bebinca",
          unreadCount = 2,
          messages =
            listOf(
              SellerChatMessage(
                id = "m1",
                text = "Mog asundi! Can I pre-order two 500g Bebinca boxes for Sunday family lunch?",
                isFromSeller = false,
                timeLabel = "10:15 AM",
              ),
              SellerChatMessage(
                id = "m2",
                text = "Also, is pickup available near Fontainhas after 11 AM?",
                isFromSeller = false,
                timeLabel = "10:17 AM",
              ),
            ),
        ),
        SellerInquiry(
          id = "inq_2",
          customerName = "Rohan Naik",
          productName = "Bicholim Red Clay Curry Pot",
          unreadCount = 1,
          messages =
            listOf(
              SellerChatMessage(
                id = "m3",
                text = "Hello! Is the medium Kunn'nhem already water-cured or should I season it at home?",
                isFromSeller = false,
                timeLabel = "Yesterday",
              )
            ),
        ),
        SellerInquiry(
          id = "inq_3",
          customerName = "Clara Fernandes",
          productName = "Handwoven Kunbi Cotton Stole",
          unreadCount = 0,
          messages =
            listOf(
              SellerChatMessage(
                id = "m4",
                text = "Do you have the red-ochre weave ready for collection?",
                isFromSeller = false,
                timeLabel = "Tue",
              ),
              SellerChatMessage(
                id = "m5",
                text = "Yes Clara! We kept 2 pieces aside at our Panaji counter until Friday.",
                isFromSeller = true,
                timeLabel = "Tue",
              ),
            ),
        ),
      )
    )

  private val _analytics =
    MutableStateFlow(
      listOf(
        SellerAnalyticsPoint("Mon", views = 148, inquiries = 8),
        SellerAnalyticsPoint("Tue", views = 182, inquiries = 12),
        SellerAnalyticsPoint("Wed", views = 164, inquiries = 9),
        SellerAnalyticsPoint("Thu", views = 225, inquiries = 16),
        SellerAnalyticsPoint("Fri", views = 268, inquiries = 21),
        SellerAnalyticsPoint("Sat", views = 340, inquiries = 29),
        SellerAnalyticsPoint("Sun", views = 295, inquiries = 24),
      )
    )

  private val _sellerNotifications =
    MutableStateFlow(
      listOf(
        SellerNotification(
          id = "sn_1",
          title = "New Inquiry from Meera Sawant",
          message = "Asked about 2 pre-order Bebinca boxes for Sunday lunch pickup.",
          timeAgo = "15m ago",
          isRead = false,
        ),
        SellerNotification(
          id = "sn_2",
          title = "Low Stock Alert • Kunbi Cotton Stole",
          message = "Only 6 handwoven stoles remain in your catalog.",
          timeAgo = "3h ago",
          isRead = false,
        ),
        SellerNotification(
          id = "sn_3",
          title = "Weekly Views Up 24%",
          message = "Your local store reached 1,622 Goan community views this week.",
          timeAgo = "Yesterday",
          isRead = true,
        ),
      )
    )

  override val sellerProfile: StateFlow<SellerProfile?> = _sellerProfile.asStateFlow()
  override val products: StateFlow<List<SellerProduct>> = _products.asStateFlow()
  override val offers: StateFlow<List<SellerOffer>> = _offers.asStateFlow()
  override val inquiries: StateFlow<List<SellerInquiry>> = _inquiries.asStateFlow()
  override val analytics: StateFlow<List<SellerAnalyticsPoint>> = _analytics.asStateFlow()
  override val sellerNotifications: StateFlow<List<SellerNotification>> =
    _sellerNotifications.asStateFlow()

  override fun registerOrUpdateSeller(profile: SellerProfile) {
    _sellerProfile.value = profile
  }

  override fun activateDemoStore() {
    _sellerProfile.value =
      SellerProfile(
        businessName = "Dona Maria's Heritage Kitchen & Crafts",
        category = SellerCategory.HOME_KITCHEN,
        address = "Rua de Natal, Fontainhas, Panaji",
        phone = "+91 98234 55110",
        hours = "9:00 AM – 7:00 PM",
        logoPresetDrawable = R.drawable.img_onboard_local_1795513750878,
        totalViews = 1622,
      )
  }

  override fun addOrUpdateProduct(
    id: String?,
    name: String,
    category: SellerCategory,
    priceInr: Int,
    stock: Int,
    description: String,
    imageUri: String?,
    imageDrawable: Int,
  ) {
    val trimmedName = name.trim()
    if (trimmedName.isEmpty()) return
    _products.update { list ->
      if (id != null && list.any { it.id == id }) {
        list.map { item ->
          if (item.id == id) {
            item.copy(
              name = trimmedName,
              category = category,
              priceInr = priceInr,
              stock = stock,
              description = description.trim(),
              imageUri = imageUri,
              imageDrawable = imageDrawable,
            )
          } else {
            item
          }
        }
      } else {
        val newProduct =
          SellerProduct(
            id = "sp_${System.currentTimeMillis()}",
            name = trimmedName,
            category = category,
            priceInr = priceInr,
            stock = stock,
            description = description.trim(),
            imageUri = imageUri,
            imageDrawable = imageDrawable,
          )
        listOf(newProduct) + list
      }
    }
  }

  override fun deleteProduct(productId: String) {
    _products.update { list -> list.filterNot { it.id == productId } }
  }

  override fun createOffer(
    title: String,
    code: String,
    discountPercent: Int,
    validUntil: String,
  ) {
    val cleanTitle = title.trim()
    val cleanCode = code.trim().uppercase()
    if (cleanTitle.isEmpty() || cleanCode.isEmpty()) return
    val newOffer =
      SellerOffer(
        id = "off_${System.currentTimeMillis()}",
        title = cleanTitle,
        code = cleanCode,
        discountPercent = discountPercent.coerceIn(5, 75),
        validUntil = validUntil.trim().ifBlank { "30 Apr 2027" },
        isActive = true,
      )
    _offers.update { list -> listOf(newOffer) + list }
  }

  override fun toggleOfferActive(offerId: String) {
    _offers.update { list ->
      list.map { offer ->
        if (offer.id == offerId) offer.copy(isActive = !offer.isActive) else offer
      }
    }
  }

  override fun deleteOffer(offerId: String) {
    _offers.update { list -> list.filterNot { it.id == offerId } }
  }

  override fun markInquiryRead(inquiryId: String) {
    _inquiries.update { list ->
      list.map { inq -> if (inq.id == inquiryId) inq.copy(unreadCount = 0) else inq }
    }
  }

  override fun sendChatReply(inquiryId: String, text: String) {
    val trimmed = text.trim()
    if (trimmed.isEmpty()) return
    _inquiries.update { list ->
      list.map { inq ->
        if (inq.id == inquiryId) {
          val msg =
            SellerChatMessage(
              id = "m_${System.currentTimeMillis()}",
              text = trimmed,
              isFromSeller = true,
              timeLabel = "Now",
            )
          inq.copy(unreadCount = 0, messages = inq.messages + msg)
        } else {
          inq
        }
      }
    }
  }

  override fun markSellerNotificationRead(notificationId: String) {
    _sellerNotifications.update { list ->
      list.map { n -> if (n.id == notificationId) n.copy(isRead = true) else n }
    }
  }

  override fun markAllSellerNotificationsRead() {
    _sellerNotifications.update { list -> list.map { it.copy(isRead = true) } }
  }
}
