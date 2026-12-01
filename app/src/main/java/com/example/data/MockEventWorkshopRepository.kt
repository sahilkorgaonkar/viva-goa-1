package com.example.data

import com.example.R
import com.example.models.EventCategory
import com.example.models.EventReview
import com.example.models.EventScheduleItem
import com.example.models.GoaEvent
import com.example.models.GoaWorkshop
import com.example.models.WorkshopBooking
import com.example.models.WorkshopCategory
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object MockEventWorkshopRepository : EventWorkshopRepository {

  private val _events =
    MutableStateFlow(
      listOf(
        GoaEvent(
          id = "evt_shigmo",
          title = "Shigmo Festival Parade",
          category = EventCategory.CULTURAL,
          dateLabel = "14 Mar 2027",
          dayOfMonth = 14,
          monthLabel = "March 2027",
          timeLabel = "4:30 PM – 9:30 PM",
          venue = "DB Bandodkar Marg & Azad Maidan",
          village = "Panaji",
          distanceLabel = "1.8 km away",
          isUpcomingHighlight = true,
          description =
            "Goa's grand spring cultural celebration featuring traditional Ghode Modni horse-dancers, Romtamel drum troupes, folk tableaux crafted by village committees, and vibrant street processions.",
          schedule =
            listOf(
              EventScheduleItem("4:30 PM", "Romtamel & Dhol Procession", "Starting near Santa Inez"),
              EventScheduleItem("6:00 PM", "Ghode Modni & Goff Folk Dances", "Main Reviewing Stand"),
              EventScheduleItem("7:30 PM", "Village Mythological Floats", "DB Bandodkar Waterfront"),
              EventScheduleItem("9:00 PM", "Community Folk Finale", "Azad Maidan"),
            ),
          organizerName = "Panaji Shigmo Utsav Samiti",
          organizerCommunity = "Central Goa Heritage Committee",
          ticketInfo = "Free Public Cultural Event • Open Street Viewing",
          mediaTitle = "Dhol Tasha & Romtamel Live Reel",
          mediaDuration = "01:12",
          posterDrawable = R.drawable.img_onboard_culture_1795513749376,
          rating = 4.9,
          reviewCount = 312,
          isReminded = true,
          isSaved = true,
          reviews =
            listOf(
              EventReview(
                id = "er_1",
                authorName = "Rohan Naik",
                dateLabel = "Last season",
                rating = 5.0,
                comment = "The energy of the Ponda and Panaji Romtamel troupes gives goosebumps every year!",
              ),
              EventReview(
                id = "er_2",
                authorName = "Sneha Dessai",
                dateLabel = "Last season",
                rating = 4.8,
                comment = "Arrive by 4:15 PM near Azad Maidan to get a clear view of the traditional floats.",
              ),
            ),
        ),
        GoaEvent(
          id = "evt_sao_joao",
          title = "Sao Joao Boat Feast",
          category = EventCategory.RELIGIOUS,
          dateLabel = "24 Jun 2027",
          dayOfMonth = 24,
          monthLabel = "June 2027",
          timeLabel = "10:30 AM – 5:30 PM",
          venue = "Siolim Chapora Creek & Church Square",
          village = "Siolim",
          distanceLabel = "14.2 km away",
          isUpcomingHighlight = true,
          description =
            "Monsoon thanksgiving celebrating St. John the Baptist. Locals wear woven Kopel flower crowns, float decorated sangodd river boats, sing Konkani verses, and share seasonal jackfruit and patoleo.",
          schedule =
            listOf(
              EventScheduleItem("10:30 AM", "Kopel Crown Weaving & Blessing", "Siolim Church Grounds"),
              EventScheduleItem("12:30 PM", "Sangodd Boat Parade", "Chapora Backwaters"),
              EventScheduleItem("2:30 PM", "Konkani Ghumot & Folk Songs", "Riverside Pavilion"),
              EventScheduleItem("4:15 PM", "Community Jackfruit & Patoleo Feast", "Village Courtyard"),
            ),
          organizerName = "Siolim Ward Cultural Guild",
          organizerCommunity = "Bardez Village Collectives",
          ticketInfo = "Free Entry • Bring Eco-friendly Floral Kopels",
          mediaTitle = "Siolim Sangodd River Songs",
          mediaDuration = "00:54",
          posterDrawable = R.drawable.img_splash_sunset_1795513749378,
          rating = 4.9,
          reviewCount = 245,
          isReminded = false,
          reviews =
            listOf(
              EventReview(
                id = "er_3",
                authorName = "Clara Fernandes",
                dateLabel = "Monsoon Fest",
                rating = 5.0,
                comment = "Truly magical during the first heavy rains—the decorated wooden sangodds are breathtaking.",
              )
            ),
        ),
        GoaEvent(
          id = "evt_carnival",
          title = "Goa Carnival Float Parade",
          category = EventCategory.CULTURAL,
          dateLabel = "06 Feb 2027",
          dayOfMonth = 6,
          monthLabel = "February 2027",
          timeLabel = "3:30 PM – 8:30 PM",
          venue = "Mandovi Promenade",
          village = "Panaji",
          distanceLabel = "1.2 km away",
          isUpcomingHighlight = true,
          description =
            "Three-day pre-Lenten celebration led by King Momo proclaiming 'Kha, Piye ani Majja Kar'. Features Konkani brass bands, Khell tiatr street plays, and satirical village floats.",
          schedule =
            listOf(
              EventScheduleItem("3:30 PM", "King Momo Decree Reading", "Old Secretariat Gate"),
              EventScheduleItem("4:15 PM", "Traditional Brass Band March", "Mandovi Waterfront"),
              EventScheduleItem("6:00 PM", "Red & Black Folk Dance", "Kala Academy Lawns"),
            ),
          organizerName = "Viva Panaji Citizens Forum",
          organizerCommunity = "Goan Cultural Collective",
          ticketInfo = "Free Public Parade • Family Friendly",
          mediaTitle = "King Momo Brass Band Highlights",
          mediaDuration = "01:05",
          posterDrawable = R.drawable.img_onboard_discover_1795513749413,
          rating = 4.7,
          reviewCount = 418,
          reviews =
            listOf(
              EventReview(
                id = "er_4",
                authorName = "Melvin D'Silva",
                dateLabel = "February",
                rating = 4.7,
                comment = "Loved seeing local village troupes revive traditional Konkani Khell folk theatre.",
              )
            ),
        ),
        GoaEvent(
          id = "evt_sfx_feast",
          title = "Feast of St. Francis Xavier",
          category = EventCategory.RELIGIOUS,
          dateLabel = "03 Dec 2027",
          dayOfMonth = 3,
          monthLabel = "December 2027",
          timeLabel = "6:00 AM – 7:00 PM",
          venue = "Basilica of Bom Jesus Grounds",
          village = "Old Goa",
          distanceLabel = "9.5 km away",
          isUpcomingHighlight = false,
          description =
            "Goa's deeply revered Goencho Saib feast bringing families from across every taluka together for morning Konkani masses, traditional sweet fairs (kadio bodio), and brass band music.",
          schedule =
            listOf(
              EventScheduleItem("6:30 AM", "Konkani Solemn Feast Mass", "Basilica Courtyard"),
              EventScheduleItem("10:30 AM", "Feast Fair: Kadio Bodio & Gram", "Old Goa Heritage Plaza"),
              EventScheduleItem("5:00 PM", "Evening Hymn Recital", "Se Cathedral Square"),
            ),
          organizerName = "Old Goa Parish Committee",
          organizerCommunity = "Tiswadi Heritage Trust",
          ticketInfo = "Free Entry • Shuttle Buses from Panaji KTC",
          mediaTitle = "Old Goa Feast Bells & Choir",
          mediaDuration = "01:28",
          posterDrawable = R.drawable.img_onboard_local_1795513750878,
          rating = 4.9,
          reviewCount = 520,
          isSaved = true,
          reviews =
            listOf(
              EventReview(
                id = "er_5",
                authorName = "Valerie Lobo",
                dateLabel = "December",
                rating = 5.0,
                comment = "No Goan December feels complete without walking the feast fair and buying fresh khaje!",
              )
            ),
        ),
        GoaEvent(
          id = "evt_mando_fest",
          title = "Konkani Mando & Dulpod Evening",
          category = EventCategory.MUSIC,
          dateLabel = "18 Mar 2027",
          dayOfMonth = 18,
          monthLabel = "March 2027",
          timeLabel = "6:30 PM – 9:15 PM",
          venue = "Ravindra Bhavan Courtyard",
          village = "Margao",
          distanceLabel = "31.4 km away",
          isUpcomingHighlight = true,
          description =
            "An intimate evening celebrating 19th-century Konkani Mando ballads accompanied by ghumot clay drums, violin, and traditional bazu-toropho dance attire.",
          schedule =
            listOf(
              EventScheduleItem("6:30 PM", "Ghumot & Violin Prelude", "Open Amphitheatre"),
              EventScheduleItem("7:15 PM", "Salcete Choir Mando Showcase", "Main Stage"),
              EventScheduleItem("8:30 PM", "Audience Dulpod Singalong", "Courtyard"),
            ),
          organizerName = "Salcete Konkani Kala Kendra",
          organizerCommunity = "Margao Folk Musicians",
          ticketInfo = "₹100 Community Pass (Pay at Gate)",
          mediaTitle = "Ghumot Rhythm & Mando Verse",
          mediaDuration = "00:48",
          posterDrawable = R.drawable.img_onboard_culture_1795513749376,
          rating = 4.8,
          reviewCount = 134,
          reviews =
            listOf(
              EventReview(
                id = "er_6",
                authorName = "Aldrin Coutinho",
                dateLabel = "Last week",
                rating = 4.9,
                comment = "Rare chance to hear authentic Salcete family Mando harmonies live.",
              )
            ),
        ),
        GoaEvent(
          id = "evt_cashew_food_fest",
          title = "Goan Cashew & Kitchen Heritage Fair",
          category = EventCategory.FOOD,
          dateLabel = "21 Mar 2027",
          dayOfMonth = 21,
          monthLabel = "March 2027",
          timeLabel = "11:00 AM – 8:00 PM",
          venue = "Mapusa Municipal Garden",
          village = "Mapusa",
          distanceLabel = "11.6 km away",
          isUpcomingHighlight = false,
          description =
            "Celebrate Goa's spring cashew harvest with home cooks serving Sorpotel, Ross Omelette, freshly squeezed Neero, Urak tastings, and clay-pot Bebinca.",
          schedule =
            listOf(
              EventScheduleItem("11:00 AM", "Village Kitchen Stalls Open", "Garden Pavilion"),
              EventScheduleItem("2:00 PM", "Traditional Cashew Crushing Demo", "Bhatti Corner"),
              EventScheduleItem("5:30 PM", "Live Konkani Acoustic Set", "Central Gazebo"),
            ),
          organizerName = "Bardez Home Chefs Collective",
          organizerCommunity = "North Goa Culinary Guild",
          ticketInfo = "Free Entry • Pay Per Dish at Stalls",
          mediaTitle = "Mapusa Market Food Walk",
          mediaDuration = "00:59",
          posterDrawable = R.drawable.img_onboard_local_1795513750878,
          rating = 4.8,
          reviewCount = 198,
        ),
        GoaEvent(
          id = "evt_chapora_regatta",
          title = "Chapora Traditional Canoe & Vallam Race",
          category = EventCategory.SPORTS,
          dateLabel = "27 Mar 2027",
          dayOfMonth = 27,
          monthLabel = "March 2027",
          timeLabel = "8:00 AM – 12:30 PM",
          venue = "Chapora River Jetty",
          village = "Chapora",
          distanceLabel = "18.4 km away",
          isUpcomingHighlight = false,
          description =
            "Friendly inter-village wooden canoe rowing competition organized by local Ramponkar fisherfolk communities with traditional coastal cheering.",
          schedule =
            listOf(
              EventScheduleItem("8:00 AM", "Canoe Blessing & Team Lineup", "Chapora Jetty"),
              EventScheduleItem("9:15 AM", "Men's & Mixed 500m Heats", "River Channel"),
              EventScheduleItem("11:30 AM", "Final Cup & Fish Curry Lunch", "Jetty Shed"),
            ),
          organizerName = "Chapora Ramponkar Sangh",
          organizerCommunity = "Coastal Fisherfolk Union",
          ticketInfo = "Free Spectators • Community Supported",
          mediaTitle = "Chapora Dawn Canoe Sprints",
          mediaDuration = "00:41",
          posterDrawable = R.drawable.img_splash_sunset_1795513749378,
          rating = 4.7,
          reviewCount = 87,
        ),
        GoaEvent(
          id = "evt_kaavi_art_walk",
          title = "Fontainhas & Kaavi Mural Art Walk",
          category = EventCategory.ART,
          dateLabel = "29 Mar 2027",
          dayOfMonth = 29,
          monthLabel = "March 2027",
          timeLabel = "4:00 PM – 6:30 PM",
          venue = "Sao Tome Chapel Steps",
          village = "Panaji",
          distanceLabel = "0.9 km away",
          isUpcomingHighlight = false,
          description =
            "Guided afternoon walk exploring Indo-Portuguese lime-plaster facades, laterite red Kaavi wall etchings, and hand-painted azulejos tiles in Fontainhas.",
          schedule =
            listOf(
              EventScheduleItem("4:00 PM", "Meet at Sao Tome Chapel", "Fontainhas"),
              EventScheduleItem("4:45 PM", "Kaavi Etching Demonstration", "Heritage Courtyard"),
              EventScheduleItem("6:00 PM", "Serradura & Tea Stop", "Rua 31 de Janeiro"),
            ),
          organizerName = "Fontainhas Heritage Walkers",
          organizerCommunity = "Local Art Historians",
          ticketInfo = "₹250 Registration at Venue",
          mediaTitle = "Sketching Fontainhas Lanes",
          mediaDuration = "00:52",
          posterDrawable = R.drawable.img_onboard_discover_1795513749413,
          rating = 4.9,
          reviewCount = 149,
        ),
        GoaEvent(
          id = "evt_bebinca_live",
          title = "Weekend Clay-Oven Bebinca Workshop",
          category = EventCategory.WORKSHOP,
          dateLabel = "20 Mar 2027",
          dayOfMonth = 20,
          monthLabel = "March 2027",
          timeLabel = "10:00 AM – 1:00 PM",
          venue = "Rua de Natal Heritage Kitchen",
          village = "Panaji",
          distanceLabel = "1.4 km away",
          isUpcomingHighlight = false,
          description =
            "Hands-on culinary morning baking seven-layer traditional Goan Bebinca over coconut husk embers with Dona Maria.",
          schedule =
            listOf(
              EventScheduleItem("10:00 AM", "Coconut Milk & Nutmeg Prep", "Heritage Kitchen"),
              EventScheduleItem("10:45 AM", "Layer-by-Layer Ember Baking", "Clay Oven Courtyard"),
              EventScheduleItem("12:30 PM", "Warm Bebinca Tasting & Box", "Verandah"),
            ),
          organizerName = "Dona Maria's Heritage Kitchen",
          organizerCommunity = "Panaji Culinary Guild",
          ticketInfo = "₹499 Workshop Seat (Reserve in Workshops)",
          mediaTitle = "Baking Bebinca Over Embers",
          mediaDuration = "01:02",
          posterDrawable = R.drawable.img_onboard_local_1795513750878,
          rating = 4.9,
          reviewCount = 96,
        ),
      )
    )

  private val _workshops =
    MutableStateFlow(
      listOf(
        GoaWorkshop(
          id = "ws_bebinca",
          title = "Learn Bebinca Making",
          category = WorkshopCategory.COOKING,
          host = "Dona Maria Coutinho",
          dateTimeLabel = "Sat, 20 Mar • 10:00 AM",
          place = "Panaji",
          priceInr = 499,
          seatsAvailable = 8,
          description =
            "Master Goa's queen of desserts using fresh coconut milk, caramelized palm jaggery, nutmeg, and slow layer-by-layer baking over coconut-husk coals.",
          includesNote = "Includes all ingredients, recipe card & a 4-slice Bebinca box to take home.",
          imageDrawable = R.drawable.img_onboard_local_1795513750878,
          isSaved = true,
        ),
        GoaWorkshop(
          id = "ws_coconut_leaf",
          title = "Coconut Leaf Art Workshop",
          category = WorkshopCategory.ART_CRAFT,
          host = "Damodar Parab",
          dateTimeLabel = "Sun, 21 Mar • 3:30 PM",
          place = "Margao",
          priceInr = 399,
          seatsAvailable = 12,
          description =
            "Learn traditional Mollam weaving, festive Toran garlands, woven fish ornaments, and green palm-frond whistles passed down across Goan villages.",
          includesNote = "Fresh tender coconut fronds and natural weaving tools provided.",
          imageDrawable = R.drawable.img_onboard_culture_1795513749376,
        ),
        GoaWorkshop(
          id = "ws_fugdi_dance",
          title = "Fugdi & Dhalo Folk Dance Circle",
          category = WorkshopCategory.DANCE,
          host = "Sunanda Gaonkar & Troupe",
          dateTimeLabel = "Sat, 27 Mar • 5:00 PM",
          place = "Ponda",
          priceInr = 299,
          seatsAvailable = 15,
          description =
            "Experience the rhythmic clapping, spinning formations, and Konkani call-and-response songs of traditional Goan Fugdi and Dhalo circles.",
          includesNote = "Open to all ages; includes kokum sherbet refreshment.",
          imageDrawable = R.drawable.img_onboard_discover_1795513749413,
        ),
        GoaWorkshop(
          id = "ws_terracotta_pottery",
          title = "Goan Red Clay Pottery Lab",
          category = WorkshopCategory.ART_CRAFT,
          host = "Prabhakar Kumbhar",
          dateTimeLabel = "Sun, 28 Mar • 9:30 AM",
          place = "Bicholim",
          priceInr = 549,
          seatsAvailable = 6,
          description =
            "Shape a traditional Goan kunn'nhem curry pot and terracotta oil lamp on the kick-wheel using mineral-rich Bicholim river clay.",
          includesNote = "Clay, apron, wheel session & kiln firing of 1 piece included.",
          imageDrawable = R.drawable.img_onboard_local_1795513750878,
        ),
        GoaWorkshop(
          id = "ws_xacuti_masala",
          title = "Stone-Ground Xacuti & Balchão Class",
          category = WorkshopCategory.COOKING,
          host = "Chef Sharmila Kamat",
          dateTimeLabel = "Sat, 03 Apr • 11:00 AM",
          place = "Mapusa",
          priceInr = 449,
          seatsAvailable = 9,
          description =
            "Roast 14 whole spices with grated coconut and grind them on a traditional stone Rogddo to craft authentic Goan Xacuti and tangy Balchão.",
          includesNote = "Lunch tasting with poi bread + 150g spice jar included.",
          imageDrawable = R.drawable.img_splash_sunset_1795513749378,
        ),
      )
    )

  private val _bookings = MutableStateFlow<List<WorkshopBooking>>(emptyList())

  override val events: StateFlow<List<GoaEvent>> = _events.asStateFlow()
  override val workshops: StateFlow<List<GoaWorkshop>> = _workshops.asStateFlow()
  override val bookings: StateFlow<List<WorkshopBooking>> = _bookings.asStateFlow()

  override fun toggleEventReminder(eventId: String): Boolean {
    var nowReminded = false
    _events.update { list ->
      list.map { item ->
        if (item.id == eventId) {
          nowReminded = !item.isReminded
          item.copy(isReminded = nowReminded)
        } else {
          item
        }
      }
    }
    return nowReminded
  }

  override fun toggleEventSaved(eventId: String) {
    _events.update { list ->
      list.map { item -> if (item.id == eventId) item.copy(isSaved = !item.isSaved) else item }
    }
  }

  override fun addEventReview(eventId: String, authorName: String, rating: Double, comment: String) {
    val trimmed = comment.trim()
    if (trimmed.isEmpty()) return
    _events.update { list ->
      list.map { item ->
        if (item.id == eventId) {
          val newReview =
            EventReview(
              id = "er_${System.currentTimeMillis()}",
              authorName = authorName,
              dateLabel = "Just now",
              rating = rating,
              comment = trimmed,
            )
          val updatedReviews = listOf(newReview) + item.reviews
          val newCount = item.reviewCount + 1
          val newRating = ((item.rating * item.reviewCount) + rating) / newCount
          val roundedRating = String.format(Locale.US, "%.1f", newRating).toDouble()
          item.copy(rating = roundedRating, reviewCount = newCount, reviews = updatedReviews)
        } else {
          item
        }
      }
    }
  }

  override fun toggleWorkshopSaved(workshopId: String) {
    _workshops.update { list ->
      list.map { ws -> if (ws.id == workshopId) ws.copy(isSaved = !ws.isSaved) else ws }
    }
  }

  override fun bookWorkshop(
    workshopId: String,
    attendeeName: String,
    phone: String,
    seats: Int,
  ): WorkshopBooking? {
    val workshop = _workshops.value.firstOrNull { it.id == workshopId } ?: return null
    val safeSeats = seats.coerceIn(1, workshop.seatsAvailable.coerceAtLeast(1))
    val refNum = 4100 + _bookings.value.size * 17 + (workshopId.hashCode() and 0xFF)
    val booking =
      WorkshopBooking(
        referenceCode = "VG-WS-$refNum",
        workshopId = workshop.id,
        workshopTitle = workshop.title,
        host = workshop.host,
        dateTimeLabel = workshop.dateTimeLabel,
        place = workshop.place,
        attendeeName = attendeeName.trim(),
        phone = phone.trim(),
        seats = safeSeats,
        totalInr = workshop.priceInr * safeSeats,
      )
    _bookings.update { list -> listOf(booking) + list }
    _workshops.update { list ->
      list.map { ws ->
        if (ws.id == workshopId) {
          ws.copy(seatsAvailable = (ws.seatsAvailable - safeSeats).coerceAtLeast(0))
        } else {
          ws
        }
      }
    }
    return booking
  }
}
