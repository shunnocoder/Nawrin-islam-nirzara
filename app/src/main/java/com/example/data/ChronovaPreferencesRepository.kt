package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.chronovaDataStore by preferencesDataStore(name = "chronova_store")

data class PersistedStoreState(
  val wishlistIds: Set<Int>,
  val cartItems: List<CartItem>,
  val newsletterSubscribed: Boolean,
  val newsletterEmail: String,
  val orders: List<OrderRecord>,
)

class ChronovaPreferencesRepository(private val context: Context) {

  private object Keys {
    val INITIALIZED = booleanPreferencesKey("initialized_v1")
    val WISHLIST_IDS = stringSetPreferencesKey("wishlist_ids")
    val CART_ENTRIES = stringSetPreferencesKey("cart_entries")
    val NEWSLETTER_SUBSCRIBED = booleanPreferencesKey("newsletter_subscribed")
    val NEWSLETTER_EMAIL = stringPreferencesKey("newsletter_email")
    val ORDER_HISTORY = stringSetPreferencesKey("order_history")
  }

  val storeState: Flow<PersistedStoreState> =
    context.chronovaDataStore.data.map { prefs ->
      val initialized = prefs[Keys.INITIALIZED] ?: false
      val wishlistIds =
        prefs[Keys.WISHLIST_IDS]?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet()

      val cartItems =
        if (!initialized) {
          // Match Stitch design initial state: 1x Sovereign Noir in the shopping bag
          val firstWatch = ChronovaCatalog.watches.first()
          listOf(
            CartItem(
              watch = firstWatch,
              selectedSwatch = firstWatch.swatches.first(),
              quantity = 1,
            )
          )
        } else {
          decodeCartEntries(prefs[Keys.CART_ENTRIES].orEmpty())
        }

      val orders = decodeOrders(prefs[Keys.ORDER_HISTORY].orEmpty())

      PersistedStoreState(
        wishlistIds = wishlistIds,
        cartItems = cartItems,
        newsletterSubscribed = prefs[Keys.NEWSLETTER_SUBSCRIBED] ?: false,
        newsletterEmail = prefs[Keys.NEWSLETTER_EMAIL] ?: "",
        orders = orders,
      )
    }

  suspend fun saveWishlist(ids: Set<Int>) {
    context.chronovaDataStore.edit { prefs ->
      prefs[Keys.INITIALIZED] = true
      prefs[Keys.WISHLIST_IDS] = ids.map { it.toString() }.toSet()
    }
  }

  suspend fun toggleWishlist(watchId: Int): Boolean {
    var added = false
    context.chronovaDataStore.edit { prefs ->
      prefs[Keys.INITIALIZED] = true
      val current = prefs[Keys.WISHLIST_IDS].orEmpty().toMutableSet()
      val key = watchId.toString()
      added = if (current.contains(key)) {
        current.remove(key)
        false
      } else {
        current.add(key)
        true
      }
      prefs[Keys.WISHLIST_IDS] = current
    }
    return added
  }

  suspend fun clearWishlist() {
    context.chronovaDataStore.edit { prefs ->
      prefs[Keys.INITIALIZED] = true
      prefs[Keys.WISHLIST_IDS] = emptySet()
    }
  }

  suspend fun saveCart(items: List<CartItem>) {
    context.chronovaDataStore.edit { prefs ->
      prefs[Keys.INITIALIZED] = true
      prefs[Keys.CART_ENTRIES] =
        items.map { "${it.watch.id}|${it.selectedSwatch.name}|${it.quantity}" }.toSet()
    }
  }

  suspend fun saveNewsletter(email: String) {
    context.chronovaDataStore.edit { prefs ->
      prefs[Keys.INITIALIZED] = true
      prefs[Keys.NEWSLETTER_SUBSCRIBED] = true
      prefs[Keys.NEWSLETTER_EMAIL] = email
    }
  }

  suspend fun addOrder(order: OrderRecord) {
    context.chronovaDataStore.edit { prefs ->
      prefs[Keys.INITIALIZED] = true
      val existing = prefs[Keys.ORDER_HISTORY].orEmpty().toMutableSet()
      existing.add(encodeOrder(order))
      prefs[Keys.ORDER_HISTORY] = existing
    }
  }

  private fun decodeCartEntries(raw: Set<String>): List<CartItem> {
    return raw.mapNotNull { entry ->
      val parts = entry.split("|")
      if (parts.size != 3) return@mapNotNull null
      val id = parts[0].toIntOrNull() ?: return@mapNotNull null
      val watch = ChronovaCatalog.findById(id) ?: return@mapNotNull null
      val swatch =
        WatchSwatch.entries.firstOrNull { it.name == parts[1] } ?: watch.swatches.first()
      val qty = parts[2].toIntOrNull()?.coerceAtLeast(1) ?: 1
      CartItem(watch = watch, selectedSwatch = swatch, quantity = qty)
    }.sortedBy { it.watch.id }
  }

  private fun encodeOrder(order: OrderRecord): String {
    fun clean(value: String): String = value.replace("|", " ").replace("\n", " ")
    return listOf(
      clean(order.orderId),
      clean(order.customerName),
      clean(order.phone),
      clean(order.deliveryZone),
      clean(order.address),
      order.paymentMethod.name,
      clean(order.itemsSummary),
      order.totalBdt.toString(),
      clean(order.status),
    ).joinToString("|")
  }

  private fun decodeOrders(raw: Set<String>): List<OrderRecord> {
    return raw.mapNotNull { entry ->
      val parts = entry.split("|")
      if (parts.size < 9) return@mapNotNull null
      val payment =
        PaymentMethod.entries.firstOrNull { it.name == parts[5] } ?: PaymentMethod.COD
      val total = parts[7].toIntOrNull() ?: 0
      OrderRecord(
        orderId = parts[0],
        customerName = parts[1],
        phone = parts[2],
        deliveryZone = parts[3],
        address = parts[4],
        paymentMethod = payment,
        itemsSummary = parts[6],
        totalBdt = total,
        status = parts[8],
      )
    }.sortedByDescending { it.orderId }
  }
}
