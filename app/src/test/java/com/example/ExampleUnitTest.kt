package com.example

import com.example.data.SortOption
import com.example.ui.ChronovaUiState
import org.junit.Assert.*
import org.junit.Test

/**
 * Local unit tests for CHRONOVA catalog sorting and core logic.
 */
class ExampleUnitTest {
  @Test
  fun sortByPriceLowToHigh_ordersWatchesAscending() {
    val sorted = ChronovaUiState(sortOption = SortOption.PRICE_ASC).filteredWatches
    val prices = sorted.map { it.priceBdt }
    assertEquals(prices.sorted(), prices)
  }

  @Test
  fun sortByPriceHighToLow_ordersWatchesDescending() {
    val sorted = ChronovaUiState(sortOption = SortOption.PRICE_DESC).filteredWatches
    val prices = sorted.map { it.priceBdt }
    assertEquals(prices.sortedDescending(), prices)
  }

  @Test
  fun sortByNewestRelease_ordersWatchesByReleaseOrderDescending() {
    val sorted = ChronovaUiState(sortOption = SortOption.NEWEST).filteredWatches
    val orders = sorted.map { it.releaseOrder }
    assertEquals(orders.sortedDescending(), orders)
    assertTrue(sorted.first().releaseYear >= sorted.last().releaseYear)
  }

  @Test
  fun filterByName_returnsMatchingWatchesCaseInsensitive() {
    val results = ChronovaUiState(searchQuery = "  sovereign ").filteredWatches
    assertEquals(1, results.size)
    assertEquals("Sovereign Noir", results.first().name)
  }

  @Test
  fun filterByBrand_returnsMatchingWatchesCaseInsensitive() {
    val geneveResults = ChronovaUiState(searchQuery = "genève").filteredWatches
    assertEquals(1, geneveResults.size)
    assertEquals("CHRONOVA Genève", geneveResults.first().brand)

    val allBrandResults = ChronovaUiState(searchQuery = "chronova").filteredWatches
    assertEquals(6, allBrandResults.size)
  }

  @Test
  fun filterByPriceRange_returnsOnlyWatchesWithinBounds() {
    val state = ChronovaUiState(priceRangeMinBdt = 28000, priceRangeMaxBdt = 35000)
    assertTrue(state.isPriceRangeFiltered)
    val prices = state.filteredWatches.map { it.priceBdt }
    assertEquals(3, prices.size)
    assertTrue(prices.all { it in 28000..35000 })
  }

  @Test
  fun defaultPriceRange_isNotMarkedFilteredAndIncludesAllWatches() {
    val state = ChronovaUiState()
    assertFalse(state.isPriceRangeFiltered)
    assertEquals(6, state.filteredWatches.size)
  }

  @Test
  fun catalogWatches_allHaveLocalImageOrFallbackDrawable() {
    val watches = com.example.data.ChronovaCatalog.watches
    assertTrue(watches.all { it.imageResId != null || it.fallbackResId != null })
  }
}
