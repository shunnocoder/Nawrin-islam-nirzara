package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import com.example.ui.ChronovaScreen
import com.example.ui.theme.ChronovaTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class StorefrontSearchTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun `storefront search input at top filters watches by name and brand`() {
    composeTestRule.setContent {
      ChronovaTheme {
        ChronovaScreen()
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("storefront_search_input").assertIsDisplayed()

    // Filter by brand ("Atelier" -> Lumière Rose Gold Pavé, id = 4)
    composeTestRule.onNodeWithTag("storefront_search_input").performTextInput("Atelier")
    composeTestRule.waitForIdle()
    composeTestRule
      .onNodeWithTag("storefront_search_result_count")
      .assertTextContains("1 timepiece", substring = true)
    composeTestRule
      .onNodeWithTag("chronova_store_list")
      .performScrollToNode(hasTestTag("product_card_4"))
    composeTestRule.onNodeWithTag("product_card_4").assertIsDisplayed()
    composeTestRule.onNodeWithTag("product_card_1").assertDoesNotExist()

    // Scroll back to top, clear search, and filter by watch name ("Sovereign" -> Sovereign Noir, id = 1)
    composeTestRule
      .onNodeWithTag("chronova_store_list")
      .performScrollToNode(hasTestTag("storefront_search_clear_button"))
    composeTestRule.onNodeWithTag("storefront_search_clear_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("storefront_search_input").performTextInput("Sovereign")
    composeTestRule.waitForIdle()
    composeTestRule
      .onNodeWithTag("storefront_search_result_count")
      .assertTextContains("1 timepiece", substring = true)
    composeTestRule
      .onNodeWithTag("chronova_store_list")
      .performScrollToNode(hasTestTag("product_card_1"))
    composeTestRule.onNodeWithTag("product_card_1").assertIsDisplayed()
    composeTestRule.onNodeWithTag("product_card_4").assertDoesNotExist()
  }
}
