package com.example.ui

import android.app.Application
import android.util.Patterns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CartItem
import com.example.data.ChronovaCatalog
import com.example.data.ChronovaPreferencesRepository
import com.example.data.GenderFilter
import com.example.data.OrderRecord
import com.example.data.PaymentMethod
import com.example.data.SortOption
import com.example.data.TopCollectionFilter
import com.example.data.WatchCategory
import com.example.data.WatchProduct
import com.example.data.WatchSwatch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class StoreSection {
  TOP,
  COLLECTIONS,
  NEW_ARRIVALS,
  ABOUT,
  CONTACT,
}

enum class ConciergeTopic(val title: String) {
  TRACK_ORDER("Track Your Order"),
  WARRANTY("2-Year Official Warranty"),
  RETURNS("7-Day Return & Refund Policy"),
  DELIVERY("Dhaka & Nationwide Delivery"),
}

data class ChronovaUiState(
  val allWatches: List<WatchProduct> = ChronovaCatalog.watches,
  val activeTopFilter: TopCollectionFilter = TopCollectionFilter.ALL,
  val activeGender: GenderFilter = GenderFilter.ALL,
  val activeCategory: WatchCategory = WatchCategory.ALL,
  val sortOption: SortOption = SortOption.FEATURED,
  val priceRangeMinBdt: Int = ChronovaCatalog.MIN_PRICE_BDT,
  val priceRangeMaxBdt: Int = ChronovaCatalog.MAX_PRICE_BDT,
  val searchQuery: String = "",
  val isSearchVisible: Boolean = false,
  val selectedSwatches: Map<Int, WatchSwatch> =
    ChronovaCatalog.watches.associate { it.id to it.swatches.first() },
  val wishlistIds: Set<Int> = emptySet(),
  val cartItems: List<CartItem> = listOf(
    CartItem(
      watch = ChronovaCatalog.watches.first(),
      selectedSwatch = ChronovaCatalog.watches.first().swatches.first(),
      quantity = 1,
    )
  ),
  val selectedWatch: WatchProduct? = null,
  val quickViewWatch: WatchProduct? = null,
  val isCartOpen: Boolean = false,
  val isWishlistOpen: Boolean = false,
  val isCheckoutOpen: Boolean = false,
  val activeConciergeTopic: ConciergeTopic? = null,
  val newsletterInput: String = "",
  val newsletterError: String? = null,
  val newsletterSubscribed: Boolean = false,
  val orders: List<OrderRecord> = emptyList(),
  val latestOrderConfirmation: OrderRecord? = null,
  val snackbarMessage: String? = null,
) {
  val filteredWatches: List<WatchProduct>
    get() {
      val q = searchQuery.trim().lowercase()
      val base = allWatches.filter { watch ->
        val matchGender =
          activeGender == GenderFilter.ALL || watch.gender == activeGender
        val matchCategory =
          activeCategory == WatchCategory.ALL || watch.category == activeCategory
        val matchLimited =
          activeTopFilter != TopCollectionFilter.LIMITED_EDITION || watch.isLimitedEdition
        val matchSearch =
          q.isEmpty() ||
            watch.name.lowercase().contains(q) ||
            watch.brand.lowercase().contains(q) ||
            watch.category.label.lowercase().contains(q) ||
            watch.strap.lowercase().contains(q) ||
            watch.description.lowercase().contains(q)
        val matchPrice = watch.priceBdt in priceRangeMinBdt..priceRangeMaxBdt
        matchGender && matchCategory && matchLimited && matchSearch && matchPrice
      }
      return when (sortOption) {
        SortOption.FEATURED -> base
        SortOption.NEWEST -> base.sortedByDescending { it.releaseOrder }
        SortOption.PRICE_ASC -> base.sortedBy { it.priceBdt }
        SortOption.PRICE_DESC -> base.sortedByDescending { it.priceBdt }
      }
    }

  val isPriceRangeFiltered: Boolean
    get() = priceRangeMinBdt > ChronovaCatalog.MIN_PRICE_BDT ||
      priceRangeMaxBdt < ChronovaCatalog.MAX_PRICE_BDT

  val wishlistWatches: List<WatchProduct>
    get() = allWatches.filter { wishlistIds.contains(it.id) }

  val cartCount: Int
    get() = cartItems.sumOf { it.quantity }

  val cartSubtotalBdt: Int
    get() = cartItems.sumOf { it.lineTotalBdt }
}

class ChronovaViewModel(application: Application) : AndroidViewModel(application) {

  private val repository = ChronovaPreferencesRepository(application)

  private val _uiState = MutableStateFlow(ChronovaUiState())
  val uiState: StateFlow<ChronovaUiState> = _uiState.asStateFlow()

  init {
    viewModelScope.launch {
      repository.storeState.collect { persisted ->
        _uiState.update { current ->
          current.copy(
            wishlistIds = persisted.wishlistIds,
            cartItems = persisted.cartItems,
            newsletterSubscribed = persisted.newsletterSubscribed,
            orders = persisted.orders,
          )
        }
      }
    }
  }

  fun selectTopFilter(filter: TopCollectionFilter) {
    _uiState.update { state ->
      val target =
        if (filter != TopCollectionFilter.ALL && state.activeTopFilter == filter) {
          TopCollectionFilter.ALL
        } else {
          filter
        }
      when (target) {
        TopCollectionFilter.ALL ->
          state.copy(
            activeTopFilter = TopCollectionFilter.ALL,
            activeGender = GenderFilter.ALL,
            activeCategory = WatchCategory.ALL,
          )
        TopCollectionFilter.MENS ->
          state.copy(
            activeTopFilter = TopCollectionFilter.MENS,
            activeGender = GenderFilter.MEN,
            activeCategory = WatchCategory.ALL,
          )
        TopCollectionFilter.WOMENS ->
          state.copy(
            activeTopFilter = TopCollectionFilter.WOMENS,
            activeGender = GenderFilter.WOMEN,
            activeCategory = WatchCategory.ALL,
          )
        TopCollectionFilter.LIMITED_EDITION ->
          state.copy(
            activeTopFilter = TopCollectionFilter.LIMITED_EDITION,
            activeGender = GenderFilter.ALL,
            activeCategory = WatchCategory.ALL,
          )
        TopCollectionFilter.CHRONOGRAPH ->
          state.copy(
            activeTopFilter = TopCollectionFilter.CHRONOGRAPH,
            activeGender = GenderFilter.ALL,
            activeCategory = WatchCategory.CHRONOGRAPH,
          )
        TopCollectionFilter.ROSE_GOLD ->
          state.copy(
            activeTopFilter = TopCollectionFilter.ROSE_GOLD,
            activeGender = GenderFilter.ALL,
            activeCategory = WatchCategory.ROSE_GOLD,
          )
      }
    }
  }

  fun selectGender(gender: GenderFilter) {
    _uiState.update { state ->
      val syncedTop = when {
        state.activeTopFilter == TopCollectionFilter.LIMITED_EDITION && gender == GenderFilter.ALL ->
          TopCollectionFilter.LIMITED_EDITION
        gender == GenderFilter.MEN -> TopCollectionFilter.MENS
        gender == GenderFilter.WOMEN -> TopCollectionFilter.WOMENS
        state.activeCategory == WatchCategory.CHRONOGRAPH -> TopCollectionFilter.CHRONOGRAPH
        state.activeCategory == WatchCategory.ROSE_GOLD -> TopCollectionFilter.ROSE_GOLD
        else -> TopCollectionFilter.ALL
      }
      state.copy(activeGender = gender, activeTopFilter = syncedTop)
    }
  }

  fun selectCategory(category: WatchCategory) {
    _uiState.update { state ->
      val syncedTop = when {
        category == WatchCategory.CHRONOGRAPH -> TopCollectionFilter.CHRONOGRAPH
        category == WatchCategory.ROSE_GOLD -> TopCollectionFilter.ROSE_GOLD
        state.activeGender == GenderFilter.MEN -> TopCollectionFilter.MENS
        state.activeGender == GenderFilter.WOMEN -> TopCollectionFilter.WOMENS
        else -> TopCollectionFilter.ALL
      }
      state.copy(activeCategory = category, activeTopFilter = syncedTop)
    }
  }

  fun selectSort(sortOption: SortOption) {
    _uiState.update { it.copy(sortOption = sortOption) }
  }

  fun toggleSearch() {
    _uiState.update { state ->
      val nextVisible = !state.isSearchVisible
      state.copy(
        isSearchVisible = nextVisible,
        searchQuery = if (nextVisible) state.searchQuery else "",
      )
    }
  }

  fun closeSearch() {
    _uiState.update { it.copy(isSearchVisible = false, searchQuery = "") }
  }

  fun updateSearchQuery(query: String) {
    _uiState.update { it.copy(searchQuery = query) }
  }

  fun updatePriceRange(minBdt: Int, maxBdt: Int) {
    val clampedMin =
      minBdt.coerceIn(ChronovaCatalog.MIN_PRICE_BDT, ChronovaCatalog.MAX_PRICE_BDT)
    val clampedMax =
      maxBdt.coerceIn(ChronovaCatalog.MIN_PRICE_BDT, ChronovaCatalog.MAX_PRICE_BDT)
    val orderedMin = minOf(clampedMin, clampedMax)
    val orderedMax = maxOf(clampedMin, clampedMax)
    _uiState.update {
      it.copy(
        priceRangeMinBdt = orderedMin,
        priceRangeMaxBdt = orderedMax,
      )
    }
  }

  fun resetPriceRange() {
    _uiState.update {
      it.copy(
        priceRangeMinBdt = ChronovaCatalog.MIN_PRICE_BDT,
        priceRangeMaxBdt = ChronovaCatalog.MAX_PRICE_BDT,
      )
    }
  }

  fun resetFilters() {
    _uiState.update {
      it.copy(
        activeTopFilter = TopCollectionFilter.ALL,
        activeGender = GenderFilter.ALL,
        activeCategory = WatchCategory.ALL,
        sortOption = SortOption.FEATURED,
        priceRangeMinBdt = ChronovaCatalog.MIN_PRICE_BDT,
        priceRangeMaxBdt = ChronovaCatalog.MAX_PRICE_BDT,
        searchQuery = "",
      )
    }
  }

  fun selectSwatch(watchId: Int, swatch: WatchSwatch) {
    _uiState.update { state ->
      state.copy(selectedSwatches = state.selectedSwatches + (watchId to swatch))
    }
  }

  fun toggleWishlist(watchId: Int) {
    val watchName = ChronovaCatalog.findById(watchId)?.name ?: "Timepiece"
    var added = false
    _uiState.update { state ->
      val next =
        if (state.wishlistIds.contains(watchId)) {
          added = false
          state.wishlistIds - watchId
        } else {
          added = true
          state.wishlistIds + watchId
        }
      state.copy(
        wishlistIds = next,
        snackbarMessage =
          if (added) "$watchName saved to Wishlist" else "$watchName removed from Wishlist",
      )
    }
    viewModelScope.launch { repository.toggleWishlist(watchId) }
  }

  fun clearWishlist() {
    _uiState.update {
      it.copy(
        wishlistIds = emptySet(),
        snackbarMessage = "Wishlist cleared",
      )
    }
    viewModelScope.launch { repository.clearWishlist() }
  }

  fun selectWatch(watch: WatchProduct) {
    _uiState.update {
      it.copy(
        selectedWatch = watch,
        quickViewWatch = null,
        isWishlistOpen = false,
        isCartOpen = false,
      )
    }
  }

  fun clearSelectedWatch() {
    _uiState.update { it.copy(selectedWatch = null) }
  }

  fun openQuickView(watch: WatchProduct) {
    _uiState.update { it.copy(quickViewWatch = watch) }
  }

  fun closeQuickView() {
    _uiState.update { it.copy(quickViewWatch = null) }
  }

  fun buyNow(watch: WatchProduct) {
    val chosenSwatch =
      _uiState.value.selectedSwatches[watch.id] ?: watch.swatches.first()
    val current = _uiState.value.cartItems.toMutableList()
    val existingIndex =
      current.indexOfFirst {
        it.watch.id == watch.id && it.selectedSwatch == chosenSwatch
      }
    if (existingIndex < 0) {
      current.add(
        CartItem(
          watch = watch,
          selectedSwatch = chosenSwatch,
          quantity = 1,
        )
      )
    }
    _uiState.update {
      it.copy(
        cartItems = current,
        quickViewWatch = null,
        isWishlistOpen = false,
        isCartOpen = false,
        isCheckoutOpen = true,
        latestOrderConfirmation = null,
      )
    }
    viewModelScope.launch { repository.saveCart(current) }
  }

  fun addToBag(watch: WatchProduct, openBagAfter: Boolean = true) {
    val chosenSwatch =
      _uiState.value.selectedSwatches[watch.id] ?: watch.swatches.first()
    val current = _uiState.value.cartItems.toMutableList()
    val existingIndex =
      current.indexOfFirst {
        it.watch.id == watch.id && it.selectedSwatch == chosenSwatch
      }
    if (existingIndex >= 0) {
      val existing = current[existingIndex]
      current[existingIndex] = existing.copy(quantity = existing.quantity + 1)
    } else {
      current.add(
        CartItem(
          watch = watch,
          selectedSwatch = chosenSwatch,
          quantity = 1,
        )
      )
    }
    _uiState.update {
      it.copy(
        cartItems = current,
        quickViewWatch = null,
        isWishlistOpen = false,
        isCartOpen = openBagAfter,
        snackbarMessage = if (openBagAfter) null else "${watch.name} added to Bag",
      )
    }
    viewModelScope.launch { repository.saveCart(current) }
  }

  fun updateCartQuantity(item: CartItem, delta: Int) {
    val current = _uiState.value.cartItems.toMutableList()
    val idx =
      current.indexOfFirst {
        it.watch.id == item.watch.id && it.selectedSwatch == item.selectedSwatch
      }
    if (idx < 0) return
    val updatedQty = current[idx].quantity + delta
    if (updatedQty <= 0) {
      current.removeAt(idx)
    } else {
      current[idx] = current[idx].copy(quantity = updatedQty)
    }
    _uiState.update { it.copy(cartItems = current) }
    viewModelScope.launch { repository.saveCart(current) }
  }

  fun removeFromBag(item: CartItem) {
    val next =
      _uiState.value.cartItems.filterNot {
        it.watch.id == item.watch.id && it.selectedSwatch == item.selectedSwatch
      }
    _uiState.update { it.copy(cartItems = next) }
    viewModelScope.launch { repository.saveCart(next) }
  }

  fun openCart() {
    _uiState.update { it.copy(isCartOpen = true, isWishlistOpen = false) }
  }

  fun closeCart() {
    _uiState.update { it.copy(isCartOpen = false) }
  }

  fun openWishlist() {
    _uiState.update { it.copy(isWishlistOpen = true, isCartOpen = false) }
  }

  fun closeWishlist() {
    _uiState.update { it.copy(isWishlistOpen = false) }
  }

  fun openCheckout() {
    if (_uiState.value.cartItems.isEmpty()) return
    _uiState.update {
      it.copy(isCartOpen = false, isCheckoutOpen = true, latestOrderConfirmation = null)
    }
  }

  fun closeCheckout() {
    _uiState.update { it.copy(isCheckoutOpen = false, latestOrderConfirmation = null) }
  }

  fun placeOrder(
    customerName: String,
    phone: String,
    deliveryZone: String,
    address: String,
    paymentMethod: PaymentMethod,
  ) {
    val items = _uiState.value.cartItems
    if (items.isEmpty()) return
    val total = _uiState.value.cartSubtotalBdt
    val summary =
      items.joinToString(", ") { "${it.quantity}× ${it.watch.name} (${it.selectedSwatch.label})" }
    val orderNumber = "CHV-${(100000..999999).random()}"
    val order =
      OrderRecord(
        orderId = orderNumber,
        customerName = customerName.trim(),
        phone = phone.trim(),
        deliveryZone = deliveryZone,
        address = address.trim(),
        paymentMethod = paymentMethod,
        itemsSummary = summary,
        totalBdt = total,
        status = "Confirmed • Dispatching from Dhaka Flagship",
      )
    _uiState.update {
      it.copy(
        cartItems = emptyList(),
        latestOrderConfirmation = order,
        orders = listOf(order) + it.orders,
      )
    }
    viewModelScope.launch {
      repository.saveCart(emptyList())
      repository.addOrder(order)
    }
  }

  fun openConciergeTopic(topic: ConciergeTopic) {
    _uiState.update { it.copy(activeConciergeTopic = topic) }
  }

  fun closeConciergeTopic() {
    _uiState.update { it.copy(activeConciergeTopic = null) }
  }

  fun updateNewsletterInput(value: String) {
    _uiState.update { it.copy(newsletterInput = value, newsletterError = null) }
  }

  fun submitNewsletter() {
    val email = _uiState.value.newsletterInput.trim()
    if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
      _uiState.update {
        it.copy(newsletterError = "Please enter a valid email address.")
      }
      return
    }
    _uiState.update {
      it.copy(
        newsletterInput = "",
        newsletterError = null,
        newsletterSubscribed = true,
      )
    }
    viewModelScope.launch { repository.saveNewsletter(email) }
  }

  fun showMessage(msg: String) {
    _uiState.update { it.copy(snackbarMessage = msg) }
  }

  fun consumeSnackbar() {
    _uiState.update { it.copy(snackbarMessage = null) }
  }
}
