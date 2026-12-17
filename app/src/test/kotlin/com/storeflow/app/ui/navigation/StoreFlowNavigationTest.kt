package com.storeflow.app.ui.navigation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.storeflow.app.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * End-to-end Compose navigation checks running on the JVM through Robolectric.
 *
 * These tests launch MainActivity, click real rows, and confirm that the
 * selected store and product IDs resolve to the correct screens.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], qualifiers = "w411dp-h891dp-xxhdpi")
class StoreFlowNavigationTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun storeToProductsToDetails_andBackAgain() {
        // 1. The app opens on the Store List screen.
        composeRule.onNodeWithText("My Stores").assertIsDisplayed()
        composeRule.onNodeWithText("Arena Center Store").assertIsDisplayed()

        // 2. Selecting a store opens its Product List.
        composeRule.onNodeWithText("Arena Center Store").performClick()
        composeRule.onNodeWithText("Arena Center Store").assertIsDisplayed()
        composeRule.onNodeWithText("HydraGlow Face Serum 30 ml").assertIsDisplayed()
        composeRule.onNodeWithText("PureCare Micellar Water 400 ml").assertIsDisplayed()
        composeRule.onNodeWithText("Out of stock").assertIsDisplayed()
        composeRule.onNodeWithText("€24.99").assertIsDisplayed()

        // 3. Selecting a product opens its Product Details.
        composeRule.onNodeWithText("HydraGlow Face Serum 30 ml").performClick()
        composeRule.onNodeWithContentDescription("Product image placeholder").assertIsDisplayed()
        composeRule.onNodeWithText("HG-SERUM-30").assertIsDisplayed()
        composeRule.onNodeWithText("€24.99").assertIsDisplayed()
        composeRule.onNodeWithText("Active").assertIsDisplayed()
        composeRule.onNodeWithText("Description").assertIsDisplayed()
        composeRule.onNodeWithText(
            "A lightweight daily serum with hyaluronic acid and vitamin B5. " +
                "It hydrates and smooths the skin without a sticky finish.",
        ).assertIsDisplayed()

        // 4. Back from Product Details returns to the Product List.
        composeRule.onNodeWithContentDescription("Navigate back").performClick()
        composeRule.onNodeWithText("HydraGlow Face Serum 30 ml").assertIsDisplayed()
        composeRule.onNodeWithContentDescription("Product image placeholder").assertDoesNotExist()

        // 5. Back from Product List returns to the Store List.
        composeRule.onNodeWithContentDescription("Navigate back").performClick()
        composeRule.onNodeWithText("My Stores").assertIsDisplayed()
        composeRule.onNodeWithText("Split City Market").assertIsDisplayed()
    }

    @Test
    fun productListShowsOnlyProductsForTheTappedStore() {
        composeRule.onNodeWithText("Split City Market").performClick()

        composeRule.onNodeWithText("Split City Market").assertIsDisplayed()
        composeRule.onNodeWithText("Citrus Burst Shower Gel 500 ml").assertIsDisplayed()
        composeRule.onNodeWithText("HydraGlow Face Serum 30 ml").assertDoesNotExist()
    }
}
