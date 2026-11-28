package com.example.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.ChronovaCatalog
import com.example.data.GenderFilter
import com.example.ui.components.BrandStorySection
import com.example.ui.components.CatalogHeaderAndFilters
import com.example.ui.components.CheckoutSheet
import com.example.ui.components.ChronovaDrawerContent
import com.example.ui.components.ChronovaFooter
import com.example.ui.components.ChronovaTopBar
import com.example.ui.components.ConciergeAndNewsletterSection
import com.example.ui.components.ConciergeTopicSheet
import com.example.ui.components.HeroSection
import com.example.ui.components.MaisonCollectionsSection
import com.example.ui.components.NewArrivalsSection
import com.example.ui.components.QuickViewModalSheet
import com.example.ui.components.ShoppingBagSheet
import com.example.ui.components.StorefrontSearchBar
import com.example.ui.components.TestimonialsSection
import com.example.ui.components.WatchProductCard
import com.example.ui.components.WishlistSheet
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.IvoryWhite
import com.example.ui.theme.MatteBlack
import kotlinx.coroutines.launch

@Composable
fun ChronovaScreen(
  viewModel: ChronovaViewModel = viewModel(),
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
  val listState = rememberLazyListState()
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()
  val context = LocalContext.current

  LaunchedEffect(uiState.snackbarMessage) {
    val msg = uiState.snackbarMessage
    if (msg != null) {
      snackbarHostState.showSnackbar(msg)
      viewModel.consumeSnackbar()
    }
  }

  BackHandler(enabled = drawerState.isOpen) {
    scope.launch { drawerState.close() }
  }

  BackHandler(enabled = uiState.isSearchVisible && !drawerState.isOpen && uiState.selectedWatch == null) {
    viewModel.closeSearch()
  }

  AnimatedContent(
    targetState = uiState.selectedWatch,
    transitionSpec = {
      if (targetState != null) {
        (slideInHorizontally { it / 4 } + fadeIn()) togetherWith fadeOut()
      } else {
        fadeIn() togetherWith (slideOutHorizontally { it / 4 } + fadeOut())
      }
    },
    label = "store_detail_transition",
  ) { activeWatch ->
    if (activeWatch != null) {
      WatchDetailScreen(
        watch = activeWatch,
        viewModel = viewModel,
      )
    } else {
      ModalNavigationDrawer(
        drawerState = drawerState,
    drawerContent = {
      ChronovaDrawerContent(
        activeGender = uiState.activeGender,
        onNavigateSection = { section ->
          scope.launch {
            val catalogHeaderIdx = if (uiState.searchQuery.isBlank()) 3 else 1
            val targetIndex = when (section) {
              StoreSection.TOP -> 0
              StoreSection.COLLECTIONS -> catalogHeaderIdx
              StoreSection.NEW_ARRIVALS ->
                listState.layoutInfo.totalItemsCount.let { total ->
                  (total - 5).coerceAtLeast(catalogHeaderIdx + 1)
                }
              StoreSection.ABOUT ->
                listState.layoutInfo.totalItemsCount.let { total ->
                  (total - 4).coerceAtLeast(catalogHeaderIdx + 2)
                }
              StoreSection.CONTACT ->
                listState.layoutInfo.totalItemsCount.let { total ->
                  (total - 1).coerceAtLeast(0)
                }
            }
            listState.animateScrollToItem(targetIndex)
          }
        },
        onSelectGender = viewModel::selectGender,
        onOpenConciergeTopic = viewModel::openConciergeTopic,
        onCloseDrawer = { scope.launch { drawerState.close() } },
      )
    },
  ) {
    Scaffold(
      containerColor = MaterialTheme.colorScheme.surface,
      contentWindowInsets = WindowInsets(0, 0, 0, 0),
      snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
      topBar = {
        ChronovaTopBar(
          wishlistCount = uiState.wishlistIds.size,
          cartCount = uiState.cartCount,
          isSearchVisible = uiState.isSearchVisible,
          searchQuery = uiState.searchQuery,
          activeTopFilter = uiState.activeTopFilter,
          sortOption = uiState.sortOption,
          onSelectTopFilter = { filter ->
            viewModel.selectTopFilter(filter)
            if (filter != com.example.data.TopCollectionFilter.ALL) {
              val catalogHeaderIdx = if (uiState.searchQuery.isBlank()) 3 else 1
              scope.launch {
                listState.animateScrollToItem(catalogHeaderIdx)
              }
            }
          },
          onSelectSort = { option ->
            viewModel.selectSort(option)
            val catalogHeaderIdx = if (uiState.searchQuery.isBlank()) 3 else 1
            scope.launch {
              listState.animateScrollToItem(catalogHeaderIdx)
            }
          },
          onMenuClick = { scope.launch { drawerState.open() } },
          onLogoClick = { scope.launch { listState.animateScrollToItem(0) } },
          onSearchToggle = viewModel::toggleSearch,
          onSearchQueryChange = viewModel::updateSearchQuery,
          onSearchClose = viewModel::closeSearch,
          onWishlistClick = viewModel::openWishlist,
          onCartClick = viewModel::openCart,
          onOrdersClick = { viewModel.openConciergeTopic(ConciergeTopic.TRACK_ORDER) },
        )
      },
      floatingActionButton = {
        Surface(
          onClick = {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(ChronovaCatalog.WHATSAPP_CONCIERGE_URL))
            try {
              context.startActivity(intent)
            } catch (_: ActivityNotFoundException) {
              viewModel.showMessage(
                "WhatsApp Concierge: ${ChronovaCatalog.CONCIERGE_PHONE}"
              )
            }
          },
          shape = CircleShape,
          color = MatteBlack,
          contentColor = IvoryWhite,
          border = BorderStroke(1.dp, ChampagneGold),
          shadowElevation = FloatingActionButtonDefaults.elevation().let { 6.dp },
          modifier = Modifier
            .minimumInteractiveComponentSize()
            .testTag("whatsapp_concierge_fab"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Outlined.ChatBubbleOutline,
              contentDescription = "Chat with CHRONOVA on WhatsApp",
              tint = ChampagneGold,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = stringResource(R.string.whatsapp_concierge),
              style = MaterialTheme.typography.labelLarge,
              color = IvoryWhite,
            )
          }
        }
      },
    ) { innerPadding ->
      BoxWithConstraints(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding)
      ) {
        val columns = when {
          maxWidth >= 960.dp -> 3
          maxWidth >= 600.dp -> 2
          else -> 1
        }
        val watchRows = remember(uiState.filteredWatches, columns) {
          uiState.filteredWatches.chunked(columns)
        }

        val hasEditorialAboveCatalog = uiState.searchQuery.isBlank()
        val catalogHeaderIdx = if (hasEditorialAboveCatalog) 3 else 1
        val rowsItemCount = watchRows.size.coerceAtLeast(1)

        val navigateToSection: (StoreSection) -> Unit = { section ->
          scope.launch {
            val idx = when (section) {
              StoreSection.TOP -> 0
              StoreSection.COLLECTIONS -> catalogHeaderIdx
              StoreSection.NEW_ARRIVALS -> catalogHeaderIdx + 2 + rowsItemCount
              StoreSection.ABOUT -> catalogHeaderIdx + 3 + rowsItemCount
              StoreSection.CONTACT -> catalogHeaderIdx + 6 + rowsItemCount
            }
            listState.animateScrollToItem(idx)
          }
        }

        LazyColumn(
          state = listState,
          modifier = Modifier
            .fillMaxSize()
            .testTag("chronova_store_list"),
        ) {
          item(key = "storefront_search") {
            Column {
              StorefrontSearchBar(
                searchQuery = uiState.searchQuery,
                resultCount = uiState.filteredWatches.size,
                onSearchQueryChange = viewModel::updateSearchQuery,
                onClearSearch = { viewModel.updateSearchQuery("") },
              )
              HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            }
          }

          if (hasEditorialAboveCatalog) {
            item(key = "hero") {
              HeroSection(
                onShopMen = {
                  viewModel.selectGender(GenderFilter.MEN)
                  navigateToSection(StoreSection.COLLECTIONS)
                },
                onShopWomen = {
                  viewModel.selectGender(GenderFilter.WOMEN)
                  navigateToSection(StoreSection.COLLECTIONS)
                },
              )
            }

            item(key = "maison") {
              MaisonCollectionsSection(
                onExploreMen = {
                  viewModel.selectGender(GenderFilter.MEN)
                  navigateToSection(StoreSection.COLLECTIONS)
                },
                onExploreWomen = {
                  viewModel.selectGender(GenderFilter.WOMEN)
                  navigateToSection(StoreSection.COLLECTIONS)
                },
              )
            }
          }

          item(key = "catalog_header") {
            Column {
              HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
              CatalogHeaderAndFilters(
                activeGender = uiState.activeGender,
                activeCategory = uiState.activeCategory,
                sortOption = uiState.sortOption,
                priceRangeMinBdt = uiState.priceRangeMinBdt,
                priceRangeMaxBdt = uiState.priceRangeMaxBdt,
                isPriceRangeFiltered = uiState.isPriceRangeFiltered,
                resultCount = uiState.filteredWatches.size,
                searchQuery = uiState.searchQuery,
                onSelectGender = viewModel::selectGender,
                onSelectCategory = viewModel::selectCategory,
                onSelectSort = viewModel::selectSort,
                onPriceRangeChange = viewModel::updatePriceRange,
                onResetPriceRange = viewModel::resetPriceRange,
                onClearSearch = { viewModel.updateSearchQuery("") },
              )
            }
          }

          if (watchRows.isEmpty()) {
            item(key = "catalog_empty") {
              Column(
                modifier = Modifier
                  .fillMaxWidth()
                  .background(MaterialTheme.colorScheme.surfaceContainerLow)
                  .padding(horizontal = 24.dp, vertical = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp),
              ) {
                Text(
                  text = "No timepieces match your current filter.",
                  style = MaterialTheme.typography.bodyLarge,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  textAlign = TextAlign.Center,
                )
                OutlinedButton(
                  onClick = viewModel::resetFilters,
                  shape = RoundedCornerShape(2.dp),
                  border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                  modifier = Modifier.minimumInteractiveComponentSize(),
                ) {
                  Text(
                    text = "RESET TO ALL STYLES",
                    style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.2.sp),
                  )
                }
              }
            }
          } else {
            items(
              items = watchRows,
              key = { row -> "row_" + row.joinToString("_") { it.id.toString() } },
            ) { rowWatches ->
              Box(
                modifier = Modifier
                  .fillMaxWidth()
                  .background(MaterialTheme.colorScheme.surfaceContainerLow)
                  .padding(horizontal = 16.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center,
              ) {
                Row(
                  modifier = Modifier
                    .widthIn(max = 1200.dp)
                    .fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                  rowWatches.forEach { watch ->
                    val swatch =
                      uiState.selectedSwatches[watch.id] ?: watch.swatches.first()
                    WatchProductCard(
                      watch = watch,
                      selectedSwatch = swatch,
                      isWishlisted = uiState.wishlistIds.contains(watch.id),
                      onSelectSwatch = { viewModel.selectSwatch(watch.id, it) },
                      onToggleWishlist = { viewModel.toggleWishlist(watch.id) },
                      onOpenDetail = { viewModel.selectWatch(watch) },
                      onQuickView = { viewModel.openQuickView(watch) },
                      onAddToBag = { viewModel.addToBag(watch, openBagAfter = true) },
                      modifier = Modifier.weight(1f),
                    )
                  }
                  repeat(columns - rowWatches.size) {
                    Spacer(modifier = Modifier.weight(1f))
                  }
                }
              }
            }
          }

          item(key = "catalog_bottom_divider") {
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceContainerLow)
            ) {
              Spacer(modifier = Modifier.padding(top = 24.dp))
              HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            }
          }

          item(key = "new_arrivals") {
            NewArrivalsSection(
              onInspectSovereignNoir = {
                viewModel.selectWatch(ChronovaCatalog.watches.first())
              }
            )
          }

          item(key = "about") {
            BrandStorySection()
          }

          item(key = "testimonials") {
            TestimonialsSection()
          }

          item(key = "newsletter") {
            ConciergeAndNewsletterSection(
              newsletterEmail = uiState.newsletterInput,
              newsletterError = uiState.newsletterError,
              newsletterSubscribed = uiState.newsletterSubscribed,
              onEmailChange = viewModel::updateNewsletterInput,
              onSubmitNewsletter = viewModel::submitNewsletter,
            )
          }

          item(key = "footer") {
            ChronovaFooter(
              onFilterGender = { gender ->
                viewModel.selectGender(gender)
              },
              onFilterCategory = { category ->
                viewModel.selectCategory(category)
              },
              onNavigateSection = navigateToSection,
              onOpenConciergeTopic = viewModel::openConciergeTopic,
            )
          }
        }
      }
    }
      }
    }
  }

  // Quick View Modal Sheet
  uiState.quickViewWatch?.let { watch ->
    val swatch = uiState.selectedSwatches[watch.id] ?: watch.swatches.first()
    QuickViewModalSheet(
      watch = watch,
      selectedSwatch = swatch,
      onSelectSwatch = { viewModel.selectSwatch(watch.id, it) },
      onViewFullDetails = { viewModel.selectWatch(watch) },
      onBuyNow = { viewModel.buyNow(watch) },
      onAddToBag = { viewModel.addToBag(watch, openBagAfter = true) },
      onDismiss = viewModel::closeQuickView,
    )
  }

  // Shopping Bag Sheet
  if (uiState.isCartOpen) {
    ShoppingBagSheet(
      cartItems = uiState.cartItems,
      subtotalBdt = uiState.cartSubtotalBdt,
      onUpdateQuantity = viewModel::updateCartQuantity,
      onRemoveItem = viewModel::removeFromBag,
      onProceedToCheckout = viewModel::openCheckout,
      onDismiss = viewModel::closeCart,
    )
  }

  // Checkout & Order Confirmation Sheet
  if (uiState.isCheckoutOpen) {
    CheckoutSheet(
      cartItems = uiState.cartItems,
      subtotalBdt = uiState.cartSubtotalBdt,
      confirmation = uiState.latestOrderConfirmation,
      onConfirmOrder = viewModel::placeOrder,
      onDismiss = viewModel::closeCheckout,
    )
  }

  // Wishlist Sheet
  if (uiState.isWishlistOpen) {
    WishlistSheet(
      wishlistWatches = uiState.wishlistWatches,
      onInspectWatch = viewModel::selectWatch,
      onAddToBag = { viewModel.addToBag(it, openBagAfter = true) },
      onRemoveFromWishlist = viewModel::toggleWishlist,
      onClearAll = viewModel::clearWishlist,
      onDismiss = viewModel::closeWishlist,
    )
  }

  // Client Care / Order Tracker Sheet
  uiState.activeConciergeTopic?.let { topic ->
    ConciergeTopicSheet(
      topic = topic,
      orders = uiState.orders,
      onDismiss = viewModel::closeConciergeTopic,
    )
  }
}
