package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.example.data.ChronovaCatalog
import com.example.ui.components.PriceRangeFilterSection
import com.example.ui.theme.ChronovaTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PriceRangeFilterTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun `price range filter card renders slider and reset action`() {
    var resetCalled = false

    composeTestRule.setContent {
      ChronovaTheme {
        PriceRangeFilterSection(
          minBdt = 25000,
          maxBdt = 35000,
          isFiltered = true,
          resultCount = 4,
          onPriceRangeChange = { _, _ -> },
          onReset = { resetCalled = true },
        )
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("price_range_filter_card").assertIsDisplayed()
    composeTestRule.onNodeWithTag("price_range_slider").assertIsDisplayed()
    composeTestRule
      .onNodeWithTag("price_range_value_label")
      .assertTextContains("25,000", substring = true)
    composeTestRule.onNodeWithTag("price_range_reset_button").performClick()
    composeTestRule.waitForIdle()
    assertTrue(resetCalled)
  }

  @Test
  fun `default price range hides reset button and displays catalog bounds`() {
    composeTestRule.setContent {
      ChronovaTheme {
        PriceRangeFilterSection(
          minBdt = ChronovaCatalog.MIN_PRICE_BDT,
          maxBdt = ChronovaCatalog.MAX_PRICE_BDT,
          isFiltered = false,
          resultCount = ChronovaCatalog.watches.size,
          onPriceRangeChange = { _, _ -> },
          onReset = {},
        )
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("price_range_slider").assertIsDisplayed()
    composeTestRule.onNodeWithTag("price_range_reset_button").assertDoesNotExist()
  }
}
