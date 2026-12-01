package com.example.data

import com.example.R
import com.example.models.ArtisanInfo
import com.example.models.CommunityStory
import com.example.models.CraftAvailability
import com.example.models.CultureCategory
import com.example.models.CultureItem
import com.example.models.CultureRelatedEvent
import com.example.models.CultureReview
import com.example.models.HandicraftCategory
import com.example.models.HandicraftItem
import com.example.models.HandicraftReview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

object MockCultureHandicraftRepository : CultureHandicraftRepository {

  private val initialCultureItems =
    listOf(
      CultureItem(
        id = "cul_fugdi",
        title = "Fugdi Circle Folk Dance",
        category = CultureCategory.DANCE,
        subtitle = "Joyous women's circle dance celebrating harvest, rain, and sisterhood.",
        location = "Ponda & Bardez, Goa",
        isFeatured = true,
        historySignificance =
          "Rooted in agrarian Konkan villages, Fugdi brings women together in courtyards during Ganesh Chaturthi, Vrata, and Shigmo. Dancers begin slowly in a circle invoking village deities and accelerate into rhythmic clapping and breathless spinning.",
        interestingFacts =
          listOf(
            "No melodic instruments are required—rhythm is driven purely by synchronized hand claps and vocal chants.",
            "Special variations include Zimma Fugdi, Kombda Fugdi, and Kalashi Fugdi using brass pots.",
            "Traditional dancers often wear the red-and-white Kunbi saree draped above the ankle.",
          ),
        mediaTitle = "Ponda Courtyard Fugdi & Zimma Chant",
        mediaDuration = "02:18",
        relatedEvent =
          CultureRelatedEvent("Shigmo Folk Parade", "March 18 · 5:00 PM", "Ponda & Panaji"),
        relatedItemIds = listOf("cul_dhalo", "cul_shigmo"),
        drawableList =
          listOf(
            R.drawable.img_onboard_culture_1795513749376,
            R.drawable.img_onboard_discover_1795513749413,
          ),
        rating = 4.9,
        reviewCount = 94,
        isSaved = true,
        reviews =
          listOf(
            CultureReview(
              id = "cr_1",
              authorName = "Anita",
              dateLabel = "3 days ago",
              rating = 5.0,
              comment = "Watching our village elders lead the Fugdi circle still gives goosebumps.",
            )
          ),
      ),
      CultureItem(
        id = "cul_dhalo",
        title = "Dhalo Monsoon & Winter Circle",
        category = CultureCategory.TRADITIONS,
        subtitle = "Moonlit courtyard songs honouring Mother Earth and ancestral stories.",
        location = "Pernem & Canacona, Goa",
        isFeatured = false,
        historySignificance =
          "Performed over five to seven consecutive evenings in the Hindu month of Pausha, Dhalo gathers women around a sacred tulsi vrindavan in two facing rows, swaying in unison while singing Konkani and Marathi folk ballads.",
        interestingFacts =
          listOf(
            "Songs weave everyday village humor, ecological wisdom, and prayers for family wellbeing.",
            "On the concluding night, participants dress in playful skits called 'Rath' before morning blessings.",
          ),
        mediaTitle = "Canacona Dhalo Evening Chorus",
        mediaDuration = "03:04",
        relatedEvent =
          CultureRelatedEvent("Pausha Dhalo Gathering", "January 14 · 7:30 PM", "Canacona"),
        relatedItemIds = listOf("cul_fugdi", "cul_konkani_music"),
        drawableList =
          listOf(
            R.drawable.img_onboard_culture_1795513749376,
            R.drawable.img_splash_sunset_1795513749378,
          ),
        rating = 4.8,
        reviewCount = 62,
        isSaved = false,
        reviews =
          listOf(
            CultureReview(
              id = "cr_2",
              authorName = "Maria Fernandes",
              dateLabel = "1 week ago",
              rating = 5.0,
              comment = "So peaceful under the lanterns around the tulsi courtyard.",
            )
          ),
      ),
      CultureItem(
        id = "cul_shigmo",
        title = "Shigmo Spring Festival",
        category = CultureCategory.FESTIVALS,
        subtitle = "Goa's vibrant spring celebration of ghumot drums, romtamel, and folk floats.",
        location = "Panaji, Mapusa & Ponda",
        isFeatured = true,
        historySignificance =
          "Celebrated by Goa's rural communities to welcome spring and honour homecoming warriors, Shigmo blends village rituals (Dhakto Shigmo) with grand town parades (Vhadlo Shigmo) featuring towering mythological floats and Ghumot-Tashe ensembles.",
        interestingFacts =
          listOf(
            "Ghumot, an earthen drum covered with monitor-lizard or goat parchment, is Goa's official heritage instrument.",
            "Romtamel troupes carry colourful ceremonial umbrellas (abdagiri) and bamboo flags (tarangas).",
          ),
        mediaTitle = "Panaji Romtamel & Ghumot Procession",
        mediaDuration = "02:45",
        relatedEvent =
          CultureRelatedEvent("Shigmo Festival Parade", "March 20 · 4:30 PM", "DB Bandodkar Road, Panaji"),
        relatedItemIds = listOf("cul_fugdi", "cul_carnival"),
        drawableList =
          listOf(
            R.drawable.img_onboard_culture_1795513749376,
            R.drawable.img_onboard_discover_1795513749413,
            R.drawable.img_splash_sunset_1795513749378,
          ),
        rating = 4.9,
        reviewCount = 182,
        isSaved = false,
        reviews =
          listOf(
            CultureReview(
              id = "cr_3",
              authorName = "Carlos Dias",
              dateLabel = "4 days ago",
              rating = 5.0,
              comment = "The energy of 40 ghumot drummers echoing down Panaji is unmatched.",
            )
          ),
      ),
      CultureItem(
        id = "cul_sao_joao",
        title = "Sao Joao Monsoon Feast",
        category = CultureCategory.FESTIVALS,
        subtitle = "Flower crowns (kopel), folk music, and joyous well-leaping in the rains.",
        location = "Siolim & Saligao, North Goa",
        isFeatured = true,
        historySignificance =
          "Held every June 24th for the Feast of St. John the Baptist, Sao Joao celebrates the arrival of the monsoon rains. Villagers weave fresh wildflower and palm-leaf kopels and gather around parish wells and rivers in fellowship.",
        interestingFacts =
          listOf(
            "The leap into wells symbolizes St. John's leap of joy and celebrates fresh monsoon groundwater.",
            "In Siolim, brightly decorated sangodd (twin-canoe floats) glide down the Chapora river.",
          ),
        mediaTitle = "Siolim Sangodd River Celebration",
        mediaDuration = "01:56",
        relatedEvent =
          CultureRelatedEvent("Sao Joao Boat Parade", "June 24 · 11:00 AM", "Siolim Waterfront"),
        relatedItemIds = listOf("cul_shigmo", "cul_konkani_music"),
        drawableList =
          listOf(
            R.drawable.img_splash_sunset_1795513749378,
            R.drawable.img_onboard_discover_1795513749413,
          ),
        rating = 4.9,
        reviewCount = 156,
        isSaved = true,
        reviews = emptyList(),
      ),
      CultureItem(
        id = "cul_carnival",
        title = "Goa Carnival & King Momo",
        category = CultureCategory.FESTIVALS,
        subtitle = "Four days of brass bands, khell tiatr skits, and neighbourhood revelry.",
        location = "Panaji, Margao & Vasco",
        isFeatured = false,
        historySignificance =
          "Marked before Lent since the 18th century, Goa Carnival brings neighbours together with playful khell folk theatre, brass fanfares, and King Momo's lighthearted decree of 'Kha, Piye ani Majja Kar'.",
        interestingFacts =
          listOf(
            "Traditional village 'Intruz' street plays still flourish in Chandor and Margao.",
            "Local clubs spend months crafting eco-friendly papier-mâché floats.",
          ),
        mediaTitle = "Margao Khell Tiatr & Brass Fanfare",
        mediaDuration = "02:32",
        relatedEvent =
          CultureRelatedEvent("Goa Carnival Grand Parade", "February 22 · 4:00 PM", "Panaji Promenade"),
        relatedItemIds = listOf("cul_shigmo", "cul_konkani_music"),
        drawableList =
          listOf(
            R.drawable.img_onboard_discover_1795513749413,
            R.drawable.img_onboard_culture_1795513749376,
          ),
        rating = 4.8,
        reviewCount = 138,
        isSaved = false,
        reviews = emptyList(),
      ),
      CultureItem(
        id = "cul_konkani_music",
        title = "Konkani Mando & Dulpod Music",
        category = CultureCategory.MUSIC,
        subtitle = "Soulful Goan ballads blending Konkani poetry, ghumot, and acoustic guitar.",
        location = "Curtorim & Margao, Salcete",
        isFeatured = false,
        historySignificance =
          "Born in 19th-century Salcete drawing rooms, Mando pairs slow 6/8 lyrical Konkani storytelling with graceful fan movements, transitioning briskly into lively Dulpod folk verses accompanied by guitar, violin, and ghumot.",
        interestingFacts =
          listOf(
            "Annual Mando Festivals in Panaji and Margao preserve hundreds of classic compositions.",
            "Dulpod verses playfully capture Goan markets, fisherfolk, and village weddings.",
          ),
        mediaTitle = "Curtorim Acoustic Mando & Ghumot",
        mediaDuration = "03:20",
        relatedEvent =
          CultureRelatedEvent("Goa Mando Festival", "December 12 · 6:00 PM", "Kala Academy, Panaji"),
        relatedItemIds = listOf("cul_dhalo", "cul_carnival"),
        drawableList =
          listOf(
            R.drawable.img_onboard_culture_1795513749376,
            R.drawable.img_splash_sunset_1795513749378,
          ),
        rating = 4.9,
        reviewCount = 89,
        isSaved = false,
        reviews = emptyList(),
      ),
      CultureItem(
        id = "cul_kaavi_art",
        title = "Kaavi Red-Laterite Mural Art",
        category = CultureCategory.ARTS,
        subtitle = "Ancient etched terracotta-and-lime temple & home wall artwork.",
        location = "Pernem & Canacona, Goa",
        isFeatured = false,
        historySignificance =
          "Kaavi is an intricate monochrome sgraffito art unique to coastal Konkan and Goa. Artisans mix burnt seashell lime with red laterite pigment and etch geometric borders and lotus motifs onto damp plaster.",
        interestingFacts =
          listOf(
            "The word 'Kaavi' comes from 'kaav', the reddish-brown laterite pigment found across Goa.",
            "Only natural seashell lime (chuna) and jaggery water bind the plaster for centuries.",
          ),
        mediaTitle = "Sgraffito Carving on Lime Plaster",
        mediaDuration = "02:10",
        relatedEvent =
          CultureRelatedEvent("Kaavi Heritage Workshop", "November 30 · 10:30 AM", "Fontainhas Studio"),
        relatedItemIds = listOf("cul_fontainhas"),
        drawableList =
          listOf(
            R.drawable.img_onboard_local_1795513750878,
            R.drawable.img_onboard_discover_1795513749413,
          ),
        rating = 4.8,
        reviewCount = 47,
        isSaved = false,
        reviews = emptyList(),
      ),
      CultureItem(
        id = "cul_food_heritage",
        title = "Susegad Clay-Pot Kitchen Heritage",
        category = CultureCategory.FOOD_HERITAGE,
        subtitle = "Stone grinding (ragdo), wood-fired chulhas, and seasonal monsoon foraging.",
        location = "All Across Goa",
        isFeatured = false,
        historySignificance =
          "Goan culinary wisdom relies on slow stone grinding on a basalt danto/ragdo, wild monsoon greens like taikilo and kudduk, and seasoning earthen pots with rice starch before the first fish curry simmers.",
        interestingFacts =
          listOf(
            "Baking traditional poee still uses toddy yeast and wood-fired laterite ovens.",
            "Every household dries salted kokum rinds and tamarind on summer rooftops before June rains.",
          ),
        mediaTitle = "Grinding Masala on a Basalt Ragdo",
        mediaDuration = "01:48",
        relatedEvent =
          CultureRelatedEvent("Monsoon Wild Greens Walk", "July 12 · 8:00 AM", "Aldona"),
        relatedItemIds = listOf("cul_fontainhas"),
        drawableList =
          listOf(
            R.drawable.img_onboard_local_1795513750878,
            R.drawable.img_onboard_culture_1795513749376,
          ),
        rating = 4.9,
        reviewCount = 74,
        isSaved = false,
        reviews = emptyList(),
      ),
      CultureItem(
        id = "cul_fontainhas",
        title = "Fontainhas Latin Heritage Quarter",
        category = CultureCategory.PLACES,
        subtitle = "Ochre & teal balcão houses, hand-painted azulejos tiles, and quiet bakeries.",
        location = "Mala & Fontainhas, Panaji",
        isFeatured = false,
        historySignificance =
          "Nestled against Altinho hill and Ourem creek, Fontainhas is Asia's oldest Latin Quarter—where families still gather on shaded front balcãos every evening to greet neighbours and trade village news.",
        interestingFacts =
          listOf(
            "Houses are repainted annually after the monsoon in natural ochre, terracotta, and sea-teal hues.",
            "Look for hand-painted ceramic house plaques crafted by local azulejos studios.",
          ),
        mediaTitle = "Dawn Stroll Through Fontainhas Lanes",
        mediaDuration = "02:05",
        relatedEvent =
          CultureRelatedEvent("Fontainhas Art & Music Evening", "December 8 · 5:30 PM", "Panaji"),
        relatedItemIds = listOf("cul_kaavi_art", "cul_food_heritage"),
        drawableList =
          listOf(
            R.drawable.img_onboard_discover_1795513749413,
            R.drawable.img_splash_sunset_1795513749378,
          ),
        rating = 4.9,
        reviewCount = 210,
        isSaved = false,
        reviews = emptyList(),
      ),
    )

  private val initialStories =
    listOf(
      CommunityStory(
        id = "cs_1",
        title = "Grandma's Monsoon Kokum Rooftop",
        authorName = "Maria Fernandes",
        village = "Fontainhas, Panaji",
        timeAgo = "2d ago",
        body =
          "Every May, our courtyard smelled of sun-warmed kokum rinds brushed with salt and juice so we had tangy amsol ready all through the heavy July rains.",
        tag = "Food Heritage",
      ),
      CommunityStory(
        id = "cs_2",
        title = "My First Sao Joao Kopel Crown",
        authorName = "Carlos Dias",
        village = "Siolim, Bardez",
        timeAgo = "5d ago",
        body =
          "When I was nine, my grandfather taught me to braid jasmine, marigold, and tender coconut fronds into a kopel before singing at every neighbour's well.",
        tag = "Traditions",
      ),
      CommunityStory(
        id = "cs_3",
        title = "The Rhythm of Margao's Kunbi Looms",
        authorName = "Anita",
        village = "Margao, South Goa",
        timeAgo = "1w ago",
        body =
          "Listening to the wooden shuttle clack in sync with Konkani folk hums reminds me why keeping handloom weaving alive matters for our daughters.",
        tag = "Arts",
      ),
    )

  private val initialHandicrafts =
    listOf(
      HandicraftItem(
        id = "craft_coconut_leaf",
        name = "Coconut-Leaf Woven Basket (Molla)",
        category = HandicraftCategory.COCONUT_LEAF,
        priceInr = 450,
        priceRangeText = "₹350 – ₹750",
        availability = CraftAvailability.IN_STOCK,
        location = "Margao, South Goa",
        landmark = "Old Market Artisan Lane",
        shortDescription =
          "Hand-plaited sun-cured coconut palm basket used for spice storage, harvest, and festive kopels.",
        origin = "Traditional rural households across Salcete and Ponda",
        materials = "Sun-dried mature coconut palm fronds (chudttam) & natural coir twine",
        makingProcess =
          "Fresh palm fronds are stripped of midribs, sun-cured for 3 days for flexibility, then tightly plaited by hand using zero glue or metal.",
        videoTitle = "Plaiting a Traditional Molla Basket",
        videoDuration = "01:42",
        artisan =
          ArtisanInfo(
            name = "Shanta Naik",
            village = "Benaulim, Salcete",
            yearsActive = "32 years weaving",
            workshopHours = "Tue–Sun · 9:30 AM – 5:30 PM",
            story =
              "Shanta learned coconut-leaf weaving from her mother at age twelve and now trains young women across South Goa through seasonal workshops.",
          ),
        drawableList =
          listOf(
            R.drawable.img_onboard_local_1795513750878,
            R.drawable.img_onboard_discover_1795513749413,
          ),
        rating = 4.8,
        reviewCount = 54,
        isSaved = false,
        reviews =
          listOf(
            HandicraftReview(
              id = "hr_1",
              authorName = "Maria Fernandes",
              dateLabel = "3 days ago",
              rating = 5.0,
              comment = "Sturdy weave and smells faintly of warm palm leaves. Zero plastic!",
            )
          ),
      ),
      HandicraftItem(
        id = "craft_pottery",
        name = "Goan Red-Clay Curry Handi",
        category = HandicraftCategory.POTTERY,
        priceInr = 680,
        priceRangeText = "₹450 – ₹1,200",
        availability = CraftAvailability.IN_STOCK,
        location = "Bicholim, North Goa",
        landmark = "Kumbharwada Potter Colony",
        shortDescription =
          "Wheel-thrown porous terracotta cooking pot seasoned for Goan fish curry and sorpotel.",
        origin = "Historic Kumbharwada potter guilds of Bicholim and Dicholi",
        materials = "Iron-rich Goan riverbed terracotta clay & paddy-husk kiln firing",
        makingProcess =
          "Clay is wedged by foot, shaped on a manual flywheel, burnished with river pebbles, and slow-fired in a wood-and-husk kiln.",
        videoTitle = "Throwing a Curry Handi on the Wheel",
        videoDuration = "02:15",
        artisan =
          ArtisanInfo(
            name = "Raghoba Kumbhar",
            village = "Bicholim, North Goa",
            yearsActive = "4th-generation potter",
            workshopHours = "Daily · 8:30 AM – 6:00 PM",
            story =
              "Raghoba's family has crafted earthen ghumot drums and cooking handis for Goan kitchens for over a century.",
          ),
        drawableList =
          listOf(
            R.drawable.img_onboard_local_1795513750878,
            R.drawable.img_onboard_culture_1795513749376,
          ),
        rating = 4.9,
        reviewCount = 87,
        isSaved = true,
        reviews =
          listOf(
            HandicraftReview(
              id = "hr_2",
              authorName = "Chef Lorna",
              dateLabel = "5 days ago",
              rating = 5.0,
              comment = "Every fish curry in my kitchen simmers in Raghoba's terracotta pots.",
            )
          ),
      ),
      HandicraftItem(
        id = "craft_shell",
        name = "Capiz & Cowrie Shell Lamp",
        category = HandicraftCategory.SHELL_CRAFT,
        priceInr = 1150,
        priceRangeText = "₹850 – ₹1,800",
        availability = CraftAvailability.LIMITED_BATCH,
        location = "Chinchinim, South Goa",
        landmark = "Coastal Artisan Cooperative",
        shortDescription =
          "Translucent window-pane oyster shells framed in warm brass and teak for soft coastal light.",
        origin = "Coastal shell artisans of Chinchinim, Colva & Dona Paula",
        materials = "Sustainably collected windowpane oyster (karepa) shells & recycled brass",
        makingProcess =
          "Shells are soaked in natural lime water, trimmed into geometric petals, sanded silky smooth, and soldered into brass frames.",
        videoTitle = "Polishing & Soldering Karepa Shells",
        videoDuration = "01:58",
        artisan =
          ArtisanInfo(
            name = "filomena D'Souza",
            village = "Chinchinim, South Goa",
            yearsActive = "19 years crafting",
            workshopHours = "Mon–Sat · 10:00 AM – 5:00 PM",
            story =
              "Filomena revives historic Goan karepa windowpanes as warm bedside lamps and wind chimes.",
          ),
        drawableList =
          listOf(
            R.drawable.img_splash_sunset_1795513749378,
            R.drawable.img_onboard_discover_1795513749413,
          ),
        rating = 4.8,
        reviewCount = 41,
        isSaved = false,
        reviews = emptyList(),
      ),
      HandicraftItem(
        id = "craft_kunbi_saree",
        name = "Handwoven Kunbi Heritage Saree",
        category = HandicraftCategory.TEXTILES,
        priceInr = 2450,
        priceRangeText = "₹2,200 – ₹3,400",
        availability = CraftAvailability.MADE_TO_ORDER,
        location = "Margao, South Goa",
        landmark = "Goa Women's Loom Studio",
        shortDescription =
          "Iconic crimson-and-ivory checkered cotton weave originally worn by Goa's earliest tribal communities.",
        origin = "Indigenous Kunbi & Gawda weaving traditions of Goa",
        materials = "100% combed organic cotton dyed with natural madder & lac tones",
        makingProcess =
          "Yarn is natural-dyed in small vats, starched with rice water, and woven on pit looms in classic dobby-border checks.",
        videoTitle = "Weaving the Kunbi Check on a Pit Loom",
        videoDuration = "02:38",
        artisan =
          ArtisanInfo(
            name = "Anita Gaonkar",
            village = "Margao, South Goa",
            yearsActive = "15 years reviving looms",
            workshopHours = "Mon–Sat · 10:00 AM – 6:30 PM",
            story =
              "Anita leads a collective of twelve Goan women weavers bringing the Kunbi drape back into everyday festivals and weddings.",
          ),
        drawableList =
          listOf(
            R.drawable.img_onboard_local_1795513750878,
            R.drawable.img_onboard_culture_1795513749376,
          ),
        rating = 4.9,
        reviewCount = 112,
        isSaved = true,
        reviews =
          listOf(
            HandicraftReview(
              id = "hr_3",
              authorName = "Maria Fernandes",
              dateLabel = "1 week ago",
              rating = 5.0,
              comment = "Breathable, crisp cotton and the crimson checks look radiant!",
            )
          ),
      ),
      HandicraftItem(
        id = "craft_woodwork",
        name = "Carved Teak Balcao Fretwork",
        category = HandicraftCategory.WOODWORK,
        priceInr = 3200,
        priceRangeText = "₹1,800 – ₹5,500",
        availability = CraftAvailability.MADE_TO_ORDER,
        location = "Cuncolim, South Goa",
        landmark = "Veroda Carpenter Guild",
        shortDescription =
          "Hand-chiseled floral arch brackets and verandah latticework in seasoned Goan teak.",
        origin = "Cuncolim & Mapusa heritage carpentry guilds",
        materials = "Reclaimed seasoned teakwood & cold-pressed linseed oil finish",
        makingProcess =
          "Motifs are stenciled onto seasoned teak planks, scroll-sawn, hand-carved with gouges, and rubbed with beeswax.",
        videoTitle = "Chiseling Heritage Floral Motifs",
        videoDuration = "02:09",
        artisan =
          ArtisanInfo(
            name = "Vithal Chari",
            village = "Cuncolim, South Goa",
            yearsActive = "28 years carving",
            workshopHours = "Mon–Sat · 9:00 AM – 5:30 PM",
            story =
              "Vithal restores antique Goan verandah arches and creates custom decorative panels for modern homes.",
          ),
        drawableList =
          listOf(
            R.drawable.img_onboard_discover_1795513749413,
            R.drawable.img_splash_sunset_1795513749378,
          ),
        rating = 4.7,
        reviewCount = 33,
        isSaved = false,
        reviews = emptyList(),
      ),
      HandicraftItem(
        id = "craft_jewellery",
        name = "Konkani Coral & Gold-Tone Jhumkas",
        category = HandicraftCategory.JEWELLERY,
        priceInr = 1450,
        priceRangeText = "₹950 – ₹2,400",
        availability = CraftAvailability.IN_STOCK,
        location = "Mapusa, North Goa",
        landmark = "Mapusa Sonar Galli",
        shortDescription =
          "Filigree coastal earrings inspired by traditional Goan bridal 'fator' and coral beads.",
        origin = "Mapusa & Panaji goldsmith workshops",
        materials = "Gold-plated sterling silver filigree & natural resin coral",
        makingProcess =
          "Fine silver wires are twisted, coiled into lotus petals, soldered over charcoal, and accented with warm coral drops.",
        videoTitle = "Twisting Fine Silver Filigree Wire",
        videoDuration = "01:51",
        artisan =
          ArtisanInfo(
            name = "Prakash Vernekar",
            village = "Mapusa, Bardez",
            yearsActive = "24 years goldsmithing",
            workshopHours = "Tue–Sun · 10:30 AM – 7:00 PM",
            story =
              "Prakash crafts heirloom Konkani designs light enough for daily wear yet rich with temple-art heritage.",
          ),
        drawableList =
          listOf(
            R.drawable.img_onboard_culture_1795513749376,
            R.drawable.img_onboard_local_1795513750878,
          ),
        rating = 4.8,
        reviewCount = 48,
        isSaved = false,
        reviews = emptyList(),
      ),
      HandicraftItem(
        id = "craft_metalwork",
        name = "Hammered Brass Samai Oil Lamp",
        category = HandicraftCategory.METALWORK,
        priceInr = 1850,
        priceRangeText = "₹1,200 – ₹3,600",
        availability = CraftAvailability.IN_STOCK,
        location = "Sanquelim, North Goa",
        landmark = "Tambat Metal Craft Lane",
        shortDescription =
          "Tall ceremonial standing brass lamp with five wicks for festivals and warm evening courtyards.",
        origin = "Goan Tambat coppersmith & brass guilds",
        materials = "Solid sand-cast bell metal brass",
        makingProcess =
          "Molten brass is poured into traditional clay-and-sand moulds, turned on a hand lathe, and buffed with tamarind paste.",
        videoTitle = "Sand-Casting & Buffing a Brass Samai",
        videoDuration = "02:24",
        artisan =
          ArtisanInfo(
            name = "Dattaram Tambat",
            village = "Sanquelim, Goa",
            yearsActive = "35 years metalcraft",
            workshopHours = "Mon–Sat · 9:00 AM – 6:00 PM",
            story =
              "Dattaram keeps Goa's traditional copper water vessels (kalash) and ceremonial brass lamps alive.",
          ),
        drawableList =
          listOf(
            R.drawable.img_onboard_culture_1795513749376,
            R.drawable.img_splash_sunset_1795513749378,
          ),
        rating = 4.9,
        reviewCount = 67,
        isSaved = false,
        reviews = emptyList(),
      ),
    )

  private val _cultureItems = MutableStateFlow(initialCultureItems)
  override val cultureItems: StateFlow<List<CultureItem>> = _cultureItems.asStateFlow()

  private val _communityStories = MutableStateFlow(initialStories)
  override val communityStories: StateFlow<List<CommunityStory>> = _communityStories.asStateFlow()

  private val _handicraftItems = MutableStateFlow(initialHandicrafts)
  override val handicraftItems: StateFlow<List<HandicraftItem>> = _handicraftItems.asStateFlow()

  override fun toggleCultureSaved(cultureId: String) {
    _cultureItems.update { list ->
      list.map { if (it.id == cultureId) it.copy(isSaved = !it.isSaved) else it }
    }
  }

  override fun addCultureReview(
    cultureId: String,
    authorName: String,
    rating: Double,
    comment: String,
  ) {
    val clean = comment.trim()
    if (clean.isEmpty()) return
    val newReview =
      CultureReview(
        id = "cr_${UUID.randomUUID()}",
        authorName = authorName,
        dateLabel = "Just now",
        rating = rating,
        comment = clean,
      )
    _cultureItems.update { list ->
      list.map { item ->
        if (item.id == cultureId) {
          val newCount = item.reviewCount + 1
          val weighted = ((item.rating * item.reviewCount) + rating) / newCount
          item.copy(
            reviews = listOf(newReview) + item.reviews,
            reviewCount = newCount,
            rating = ((weighted * 10.0).toInt() / 10.0),
          )
        } else {
          item
        }
      }
    }
  }

  override fun addCommunityStory(
    title: String,
    authorName: String,
    village: String,
    body: String,
    tag: String,
  ) {
    val cleanTitle = title.trim()
    val cleanBody = body.trim()
    if (cleanTitle.isEmpty() || cleanBody.isEmpty()) return
    val newStory =
      CommunityStory(
        id = "cs_${UUID.randomUUID()}",
        title = cleanTitle,
        authorName = authorName,
        village = village.ifBlank { "Goa" },
        timeAgo = "Just now",
        body = cleanBody,
        tag = tag.ifBlank { "Traditions" },
      )
    _communityStories.update { current -> listOf(newStory) + current }
  }

  override fun toggleHandicraftSaved(craftId: String) {
    _handicraftItems.update { list ->
      list.map { if (it.id == craftId) it.copy(isSaved = !it.isSaved) else it }
    }
  }

  override fun addHandicraftReview(
    craftId: String,
    authorName: String,
    rating: Double,
    comment: String,
  ) {
    val clean = comment.trim()
    if (clean.isEmpty()) return
    val newReview =
      HandicraftReview(
        id = "hr_${UUID.randomUUID()}",
        authorName = authorName,
        dateLabel = "Just now",
        rating = rating,
        comment = clean,
      )
    _handicraftItems.update { list ->
      list.map { item ->
        if (item.id == craftId) {
          val newCount = item.reviewCount + 1
          val weighted = ((item.rating * item.reviewCount) + rating) / newCount
          item.copy(
            reviews = listOf(newReview) + item.reviews,
            reviewCount = newCount,
            rating = ((weighted * 10.0).toInt() / 10.0),
          )
        } else {
          item
        }
      }
    }
  }
}
