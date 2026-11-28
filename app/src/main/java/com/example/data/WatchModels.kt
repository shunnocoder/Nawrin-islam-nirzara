package com.example.data

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.IvoryWhite
import com.example.ui.theme.MatteBlack
import com.example.ui.theme.SilverAccent
import java.text.NumberFormat
import java.util.Locale

enum class GenderFilter(val label: String) {
  ALL("All"),
  MEN("Men"),
  WOMEN("Women"),
}

enum class TopCollectionFilter(val label: String) {
  ALL("All"),
  MENS("Men's"),
  WOMENS("Women's"),
  LIMITED_EDITION("Limited Edition"),
  CHRONOGRAPH("Chronograph"),
  ROSE_GOLD("Rose Gold"),
}

enum class WatchCategory(val label: String) {
  ALL("All Styles"),
  CHRONOGRAPH("Chronograph"),
  LUXURY_CLASSIC("Luxury Classic"),
  SPORT("Sport"),
  ROSE_GOLD("Rose Gold"),
  MINIMALIST("Minimalist"),
  DIAMOND_STYLE("Diamond-Style"),
}

enum class SortOption(val label: String, val shortLabel: String) {
  FEATURED("Sort: Featured", "Featured"),
  NEWEST("Newest Release", "Newest"),
  PRICE_ASC("Price: Low to High", "Low–High"),
  PRICE_DESC("Price: High to Low", "High–Low"),
}

enum class PaymentMethod(val label: String, val subtitle: String) {
  BKASH("bKash", "Instant Mobile Payment"),
  NAGAD("Nagad", "Instant Mobile Payment"),
  COD("Cash on Delivery", "Pay at your doorstep"),
  CARD("Visa / Mastercard", "Secured 3D-Secure Gateway"),
}

enum class WatchSwatch(val label: String, val color: Color) {
  MATTE_BLACK("Matte Black", MatteBlack),
  CHAMPAGNE_GOLD("Champagne Gold", ChampagneGold),
  SILVER("Brushed Silver", SilverAccent),
  IVORY_WHITE("Ivory White", IvoryWhite),
}

data class WatchProduct(
  val id: Int,
  val name: String,
  val brand: String,
  val gender: GenderFilter,
  val category: WatchCategory,
  val priceBdt: Int,
  val oldPriceBdt: Int,
  val rating: String,
  val reviewsCount: Int,
  val imageUrl: String,
  @DrawableRes val imageResId: Int? = null,
  @DrawableRes val fallbackResId: Int? = null,
  val swatches: List<WatchSwatch>,
  val movement: String,
  val caseSpec: String,
  val strap: String,
  val waterResistance: String,
  val description: String,
  val isLimitedEdition: Boolean = false,
  val releaseYear: Int = 2025,
  val releaseOrder: Int = 0,
)

data class CartItem(
  val watch: WatchProduct,
  val selectedSwatch: WatchSwatch,
  val quantity: Int,
) {
  val lineTotalBdt: Int
    get() = watch.priceBdt * quantity
}

data class Testimonial(
  val id: Int,
  val author: String,
  val location: String,
  val quote: String,
  val stars: Int = 5,
)

data class OrderRecord(
  val orderId: String,
  val customerName: String,
  val phone: String,
  val deliveryZone: String,
  val address: String,
  val paymentMethod: PaymentMethod,
  val itemsSummary: String,
  val totalBdt: Int,
  val status: String,
)

object ChronovaCatalog {
  const val HERO_IMAGE_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAaEmdjgdqYgDS8uPeSbFPSx6mWeda5Jn1TMa4V-0JQ7Ir5FYBzO2zi08BbakDzTZeajQ2u2m3409E8ik2WbuIdV-OH2wNBZJ1KqmBc9NwhRUxwPMhCJHr0mWt_6KvgPsSFlJDvw_z5jtrhD9Julgy_v0_JniAqichRSlRD4CTV3pvmVEvlK1kg6UETXLAretGznY9fps1hGY0kEe4if6MHCMUGm6iJ6cK205JUqgWSeqoe"

  const val CRAFTSMANSHIP_IMAGE_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrB0EP1GccZ_rew3wZX8-gBB6yyMlFXCAn0xWVQXNQ49098GX2cwv-Wn035DBs7bXq9uR3WR3Bs4VpfpbvTy6l3sbhoMbHvQEcHk077ZPDBsQDaX009vFe-zmw8TZdhX5bUOfDwP8-Fyyyg1CoaHSsFKIWaUKLWKk40imAO9eU9rK1yvCnyr4k5RB0_deBURnmx_bN17uEMSWsO07u1aSJ8mk7yHWFaSCQtMZISg6DjcK4cp6jm3zrmLUEP-gUY"

  const val WHATSAPP_CONCIERGE_URL = "https://wa.me/8801711000000"
  const val CONCIERGE_PHONE = "+880 1711-000000"
  const val CONCIERGE_EMAIL = "concierge@chronova.com.bd"

  const val MIN_PRICE_BDT = 20000
  const val MAX_PRICE_BDT = 40000
  const val PRICE_STEP_BDT = 500

  val watches: List<WatchProduct> = listOf(
    WatchProduct(
      id = 1,
      name = "Sovereign Noir",
      brand = "CHRONOVA Manufacture",
      gender = GenderFilter.MEN,
      category = WatchCategory.CHRONOGRAPH,
      priceBdt = 38500,
      oldPriceBdt = 44000,
      rating = "4.9",
      reviewsCount = 42,
      imageUrl =
        "https://lh3.googleusercontent.com/aida/ALJJyrB8Tm5v8GAsqsKB_1L4n3bS4W3IBwvApfzZmx08QpczohMdWsOXfXSLFcQ35QSJaAUHvaDZCnQeWZJt3EY8UhVyBJdWf1aQAaWr5y1REjOLdfaGiZkM8ibSGYIbI4i1h28gyNIR-YhjVmQ78x-Tutn4Cygp774F3CnDF_p_Xg_G0cdUugGAQmr7M-uPuZZpVDxUdYIvANrUuTUt8814W-9vwGpFXU1xgG9KnMhVG4DZx0mMtOETOGUdNka99Ib8WA",
      imageResId = R.drawable.img_watch_sovereign_noir,
      swatches = listOf(
        WatchSwatch.MATTE_BLACK,
        WatchSwatch.CHAMPAGNE_GOLD,
        WatchSwatch.SILVER,
      ),
      movement = "Automatic Cal. CH-01",
      caseSpec = "42mm 316L Steel",
      strap = "Brushed Steel",
      waterResistance = "10 ATM (100m)",
      description =
        "Precision column-wheel chronograph with matte obsidian dial and champagne-gold indices.",
      isLimitedEdition = true,
      releaseYear = 2026,
      releaseOrder = 6,
    ),
    WatchProduct(
      id = 2,
      name = "Aurelia Classic Ivory",
      brand = "CHRONOVA Heritage",
      gender = GenderFilter.MEN,
      category = WatchCategory.LUXURY_CLASSIC,
      priceBdt = 29500,
      oldPriceBdt = 34000,
      rating = "4.8",
      reviewsCount = 31,
      imageUrl =
        "https://lh3.googleusercontent.com/aida/ALJJyrBf6HydbfaTa6lXHcG-xramc1I-r_W1ocHb6-diMaBto6yis-zeVb09itVTLDDzsaqs1UphHvdj0y0CD_2ugRnjrgEYZ3jHUglfQiXOId0z5G8ZpKZAhKwsunJuQcan8tRXSAToWJbwW2IiOqxmeEYwnYcTCtIlhkKXNl22iGQ7ocbtfPMl5A_gqkR34f3IV-gD6sFWOunmJzK83zaaru4RxvJmVbELy-d86drwAMJ9qe6CZFcdPeiEDrvF8GpC9Z0B04Q",
      imageResId = R.drawable.img_watch_aurelia_ivory,
      swatches = listOf(WatchSwatch.CHAMPAGNE_GOLD, WatchSwatch.MATTE_BLACK),
      movement = "Swiss Quartz Ronda",
      caseSpec = "40mm Gold PVD",
      strap = "Alligator Leather",
      waterResistance = "5 ATM (50m)",
      description =
        "Ultra-thin dress profile paired with a hand-stitched espresso leather strap.",
      releaseYear = 2025,
      releaseOrder = 2,
    ),
    WatchProduct(
      id = 3,
      name = "Vanguard Integrated Steel",
      brand = "CHRONOVA Genève",
      gender = GenderFilter.MEN,
      category = WatchCategory.SPORT,
      priceBdt = 34000,
      oldPriceBdt = 39500,
      rating = "4.9",
      reviewsCount = 27,
      imageUrl =
        "https://lh3.googleusercontent.com/aida/ALJJyrBJ_AJHPOp2IX1US7iEb1-SgJjtYk8-MtDkhB-FmN7fejhQ9OAE0y3A1XZzhbpK5djyLRejELgw2Nhkpcq9STZp6G0Llbbiv4W0JcnD8mQShsvsjpGGk26KJkUJAg25JdYhPNlXhJ6azy1LhJE3ORsQxufHYONSUnA8br1_NPfJCM6etVsT00v5fawUVneqU42-mIzBU8DaTuxMctTGdu1Ip1YIEEzSuI6N33p_NwEPyo9sZi_u-BtCw8LUlLq4Rg",
      imageResId = R.drawable.img_watch_vanguard_steel,
      swatches = listOf(WatchSwatch.SILVER, WatchSwatch.MATTE_BLACK),
      movement = "Automatic 28,800 vph",
      caseSpec = "41mm Brushed Steel",
      strap = "Integrated Link",
      waterResistance = "10 ATM (100m)",
      description =
        "Sunburst silver-slate dial housed in a sculpted tonneau-inspired steel case.",
      isLimitedEdition = true,
      releaseYear = 2026,
      releaseOrder = 5,
    ),
    WatchProduct(
      id = 4,
      name = "Lumière Rose Gold Pavé",
      brand = "CHRONOVA Atelier",
      gender = GenderFilter.WOMEN,
      category = WatchCategory.ROSE_GOLD,
      priceBdt = 32500,
      oldPriceBdt = 37000,
      rating = "5.0",
      reviewsCount = 54,
      imageUrl =
        "https://lh3.googleusercontent.com/aida/ALJJyrDA1mRcbK2Ko2FyOzIpOCFI4b0Q5ZzYdK7OtD-TwdrJHm_xeCkx00t4NYAecfbFOEmRweftgV230to8WNXiga8VnvJLaP1DGN6No6p9c_SEybHETxSbZQaMZ3XMYGtsBdzwxmUYD6-XejRNKVLvUD7I--7obyzMSpyGNT0q7XFtSijRalEmOg9oROAvzAQyjrej8LDJd6TQY1VJB7zlviRFY6HL2U7G-MjbPHEf_D2Mgzp6lmfcfeYsB5fkDscnuw",
      imageResId = R.drawable.img_watch_lumiere_rosegold,
      swatches = listOf(WatchSwatch.CHAMPAGNE_GOLD, WatchSwatch.SILVER),
      movement = "Swiss Quartz Caliber",
      caseSpec = "32mm Rose Gold PVD",
      strap = "Sculpted Bracelet",
      waterResistance = "5 ATM (50m)",
      description =
        "Shimmering mother-of-pearl dial framed by a delicate diamond-style bezel.",
      isLimitedEdition = true,
      releaseYear = 2026,
      releaseOrder = 4,
    ),
    WatchProduct(
      id = 5,
      name = "Élan Minimalist Mesh",
      brand = "CHRONOVA Studio",
      gender = GenderFilter.WOMEN,
      category = WatchCategory.MINIMALIST,
      priceBdt = 21500,
      oldPriceBdt = 25000,
      rating = "4.8",
      reviewsCount = 39,
      imageUrl =
        "https://lh3.googleusercontent.com/aida/ALJJyrBlvgdBAu5-saQ5lCcvwj5ArjIrN1MkH1JvmG8oVg8QITTSNIqoZYeNy01lY_RVKm4GtT7ZDZnqR1wXRv47FIueEo62VHJ2HGEh_MQqSroGvPnAWCQ4X4uz4xNbSHDty4ldFNN1Qmb8ZX4zYanhWsmubJ4gr_E8ervDg15sLjxn35RFjdHbd1xBF9egI8Om-zVRk5pZvqlttv-zN0S6PX-0xBD04LZE_Zq2yLrTL9n7TQL5QiLPoFQZsQDRCDcoIY0",
      imageResId = R.drawable.img_watch_elan_mesh,
      swatches = listOf(
        WatchSwatch.CHAMPAGNE_GOLD,
        WatchSwatch.IVORY_WHITE,
        WatchSwatch.SILVER,
      ),
      movement = "Japanese Slim Quartz",
      caseSpec = "30mm Champagne Gold",
      strap = "Milanese Mesh",
      waterResistance = "3 ATM (30m)",
      description =
        "Featherlight minimalist silhouette with an adjustable woven gold mesh bracelet.",
      releaseYear = 2024,
      releaseOrder = 1,
    ),
    WatchProduct(
      id = 6,
      name = "Celeste Diamond Leather",
      brand = "CHRONOVA Haute Horlogerie",
      gender = GenderFilter.WOMEN,
      category = WatchCategory.DIAMOND_STYLE,
      priceBdt = 27500,
      oldPriceBdt = 31500,
      rating = "4.9",
      reviewsCount = 23,
      imageUrl =
        "https://lh3.googleusercontent.com/aida/ALJJyrDwbUorvE_AusPkUsbY4b_dbzjrYyJWWTHdAt7Mqf2cFImiLSFRWPFZlc-piVEVN45dGEX7FSzbvdoteetrTq6IXuVXRlIdHe0ztk7SCrwmeLWwsAb7NzlK8jjaTPX_Yv8WBaAJeM0CfMV9iDkvRl21X5FL7FnVU1W5tqbieR0kdloyhuDd0_1kfFbpwVNqEmDnXG5swq0FqPClYZrHE-hAJ4wRjSUI0eDdriceb_Rjl2AsK0ktQnKBfD5zY9S7o0VSQG1_3Q",
      fallbackResId = R.drawable.img_watch_lumiere_rosegold,
      swatches = listOf(WatchSwatch.SILVER, WatchSwatch.CHAMPAGNE_GOLD),
      movement = "Swiss Quartz Caliber",
      caseSpec = "34mm 316L Steel",
      strap = "Taupe Calfskin",
      waterResistance = "5 ATM (50m)",
      description =
        "Guilloché silver dial accented with faceted crystal hour markers and supple calfskin.",
      releaseYear = 2025,
      releaseOrder = 3,
    ),
  )

  val testimonials: List<Testimonial> = listOf(
    Testimonial(
      id = 1,
      author = "Tariq Rahman",
      location = "Dhaka • Verified Collector",
      quote =
        "\"The Sovereign Noir Chronograph feels effortlessly refined on the wrist. Delivered to Gulshan within 18 hours in a gorgeous presentation box.\"",
    ),
    Testimonial(
      id = 2,
      author = "Nadia Karim",
      location = "Banani, Dhaka • Verified Buyer",
      quote =
        "\"Bought the Lumière Rose Gold for our anniversary. The mother-of-pearl dial catches the light beautifully—paid seamlessly via bKash.\"",
    ),
    Testimonial(
      id = 3,
      author = "Farhan Chowdhury",
      location = "Chattogram • Verified Buyer",
      quote =
        "\"Cash on Delivery to Chattogram arrived in 3 days with full sealed packaging. The leather strap quality rivals Swiss boutiques.\"",
    ),
  )

  fun findById(id: Int): WatchProduct? = watches.firstOrNull { it.id == id }
}

fun formatBdt(amount: Int): String {
  val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))
  return "৳ ${formatter.format(amount)}"
}
