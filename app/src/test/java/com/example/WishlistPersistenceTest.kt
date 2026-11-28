package com.example

import android.content.Context
import androidx.compose.ui.test.assertContentDescriptionContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.example.data.ChronovaCatalog
import com.example.data.ChronovaPreferencesRepository
import com.example.ui.components.WatchProductCard
import com.example.ui.theme.ChronovaTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class WishlistPersistenceTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun `preferences datastore saves and toggles favorite watches`() = runTest {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val repository = ChronovaPreferencesRepository(context)
    repository.clearWishlist()

    val added = repository.toggleWishlist(1)
    assertTrue(added)
    assertEquals(setOf(1), repository.storeState.first().wishlistIds)

    val addedSecond = repository.toggleWishlist(4)
    assertTrue(addedSecond)
    assertEquals(setOf(1, 4), repository.storeState.first().wishlistIds)

    val removedFirst = repository.toggleWishlist(1)
    assertFalse(removedFirst)
    assertEquals(setOf(4), repository.storeState.first().wishlistIds)

    repository.clearWishlist()
    assertEquals(emptySet<Int>(), repository.storeState.first().wishlistIds)
  }

  @Test
  fun `watch product card heart icon toggles wishlist state`() {
    val watch = ChronovaCatalog.watches.first()
    var saved = false

    composeTestRule.setContent {
      ChronovaTheme {
        WatchProductCard(
          watch = watch,
          selectedSwatch = watch.swatches.first(),
          isWishlisted = saved,
          onSelectSwatch = {},
          onToggleWishlist = { saved = !saved },
          onOpenDetail = {},
          onQuickView = {},
          onAddToBag = {},
        )
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule
      .onNodeWithTag("wishlist_toggle_${watch.id}")
      .assertContentDescriptionContains("Save ${watch.name} to wishlist")
      .performClick()
    composeTestRule.waitForIdle()
    assertTrue(saved)
  }
}
